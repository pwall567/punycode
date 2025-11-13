/*
 * @(#) Punycode.java
 *
 * punycode  Punycode encoder / decoder
 * Copyright (c) 2025 Peter Wall
 * Original algorithm copyright (c) 2003 The Internet Society
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package io.jstuff.util;

import java.util.ArrayList;
import java.util.List;

import io.jstuff.pipeline.codec.CodePoint_UTF16;
import io.jstuff.pipeline.codec.UTF16_CodePoint;

/**
 * Functions to convert to and from <a href="https://www.rfc-editor.org/rfc/rfc3492.txt">&ldquo;Punycode&rdquo;</a>.
 * <br>
 * The functions are simple transcriptions into Java of the algorithms in the specification.
 *
 * @author  Peter Wall
 */
public class Punycode {

    private static final char dash = '-';
    private static final int base = 36;
    private static final int t_min = 1;
    private static final int t_max = 26;
    private static final int skew = 38;
    private static final int damp = 700;
    private static final int initial_bias = 72;
    private static final int initial_n = 128;

    /**
     * Private constructor to prevent instantiation.
     */
    private Punycode() {}

    /**
     * Encode the given string into Punycode.  The input string may include Unicode surrogate sequences; these will be
     * expanded into 32-bit code points before encoding.
     *
     * @param   inputString the input string
     * @return              the encoded string
     */
    public static String encode(String inputString) {
        List<Integer> inputCodePoints = UTF16_CodePoint.convert(inputString);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < inputCodePoints.size(); i++) {
            int ch = inputCodePoints.get(i);
            if (ch >= 0x20 && ch <= 0x7F)
                result.append((char)ch);
        }
        int b = result.length();
        if (b > 0)
            result.append(dash);
        int n = initial_n;
        int delta = 0;
        int bias = initial_bias;
        int h = b;
        while (h < inputCodePoints.size()) {
            int m = minCodePoint(inputCodePoints, n);
            delta += (m - n) * (h + 1);
            n = m;
            for (int i = 0, j = inputCodePoints.size(); i < j; i++) {
                int c = inputCodePoints.get(i);
                if (c < n)
                    delta++;
                else if (c == n) {
                    int q = delta;
                    int k = base;
                    while (true) {
                        int t = k <= bias ? t_min : k >= bias + t_max ? t_max : k - bias;
                        if (q < t)
                            break;
                        result.append(encodedChar(t + ((q - t) % (base - t))));
                        q = (q - t) / (base - t);
                        k += base;
                    }
                    result.append(encodedChar(q));
                    bias = adaptBias(delta, h + 1, h == b);
                    delta = 0;
                    h++;
                }
            }
            delta++;
            n++;
        }
        return result.toString();
    }

    /**
     * Decode the given string from Punycode.  The result string may include Unicode code points outside the "basic
     * multilingual plane"; these will be encoded into surrogate sequences following Punycode decoding.
     *
     * @param   inputString the input string
     * @return              the decoded string
     */
    public static String decode(String inputString) {
        List<Integer> outputCodePoints = new ArrayList<>();
        int n = initial_n;
        int i = 0;
        int bias = initial_bias;
        int inputIndex = 0;
        int lastDash = inputString.lastIndexOf(dash);
        if (lastDash >= 0) {
            for (int j = 0; j < lastDash; j++)
                outputCodePoints.add((int)inputString.charAt(j));
            inputIndex = lastDash + 1;
        }
        while (inputIndex < inputString.length()) {
            int old_i = i;
            int w = 1;
            int k = base;
            while (true) {
                int digit = decodedChar(inputString.charAt(inputIndex++));
                i += digit * w;
                int t = k <= bias ? t_min : k >= bias + t_max ? t_max : k - bias;
                if (digit < t)
                    break;
                w *= base - t;
                k += base;
            }
            int outputSize = outputCodePoints.size() + 1;
            bias = adaptBias(i - old_i, outputSize, old_i == 0);
            n += i / outputSize;
            i %= outputSize;
            outputCodePoints.add(i++, n);
        }
        return CodePoint_UTF16.convert(outputCodePoints);
    }

    private static int adaptBias(int delta, int numPoints, boolean firstTime) {
        delta /= firstTime ? damp : 2;
        delta += delta / numPoints;
        int k = 0;
        while (delta > ((base - t_min) * t_max) / 2) {
            delta /= (base - t_min);
            k += base;
        }
        return k + (((base - t_min + 1) * delta) / (delta + skew));
    }

    private static int minCodePoint(List<Integer> input, int n) {
        Integer result = null;
        for (int i = 0, j = input.size(); i < j; i++) {
            int code = input.get(i);
            if (code >= n && (result == null || code < result))
                result = code;
        }
        if (result == null)
            throw new IllegalStateException("Can't find minimum code point");
        return result;
    }

    private static char encodedChar(int value) {
        if (value >= 0 && value <= 25)
            return (char)(value + 'a');
        if (value >= 26 && value <= 35)
            return (char)(value - 26 + '0');
        throw new IllegalArgumentException("Illegal value to encode " + value);
    }

    private static int decodedChar(char value) {
        if (value >= 'a' && value <= 'z')
            return (int)value - 'a';
        if (value >= '0' && value <= '9')
            return (int)value - '0' + 26;
        throw new IllegalArgumentException("Illegal value to decode " + value);
    }

}

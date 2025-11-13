/*
 * @(#) PunycodeTest.java
 *
 * punycode  Punycode encoder / decoder
 * Copyright (c) 2025 Peter Wall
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

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class PunycodeTest {

    @Test
    public void shouldEncodeDemonstrationString() {
        String input = "M\u00FCnchen";
        String output = Punycode.encode(input);
        assertEquals("Mnchen-3ya", output);
    }

    @Test
    public void shouldDecodeDemonstrationString() {
        String input = "Mnchen-3ya";
        String output = Punycode.decode(input);
        assertEquals("M\u00FCnchen", output);
    }

    @Test
    public void shouldEncodeStringsInSpecification() {
        assertEquals("egbpdaj6bu4bxfgehfvwxn",
                Punycode.encode("\u0644\u064A\u0647\u0645\u0627\u0628\u062A\u0643\u0644" +
                        "\u0645\u0648\u0634\u0639\u0631\u0628\u064A\u061F"));
        assertEquals("ihqwcrb4cv8a8dqg056pqjye",
                Punycode.encode("\u4ED6\u4EEC\u4E3A\u4EC0\u4E48\u4E0D\u8BF4\u4E2D\u6587"));
        assertEquals("ihqwctvzc91f659drss3x8bo0yb",
                Punycode.encode("\u4ED6\u5011\u7232\u4EC0\u9EBD\u4E0D\u8AAA\u4E2D\u6587"));
        assertEquals("Proprostnemluvesky-uyb24dma41a", Punycode.encode("Pro\u010Dprost\u011Bnemluv\u00ED\u010Desky"));
        assertEquals("4dbcagdahymbxekheh6e0a7fei0b",
                Punycode.encode("\u05DC\u05DE\u05D4\u05D4\u05DD\u05E4\u05E9\u05D5\u05D8" +
                        "\u05DC\u05D0\u05DE\u05D3\u05D1\u05E8\u05D9\u05DD\u05E2" +
                        "\u05D1\u05E8\u05D9\u05EA"));
        assertEquals("i1baa7eci9glrd9b2ae1bj0hfcgg6iyaf8o0a1dig0cd",
                Punycode.encode("\u092F\u0939\u0932\u094B\u0917\u0939\u093F\u0928\u094D" +
                        "\u0926\u0940\u0915\u094D\u092F\u094B\u0902\u0928\u0939" +
                        "\u0940\u0902\u092C\u094B\u0932\u0938\u0915\u0924\u0947" +
                        "\u0939\u0948\u0902"));
        assertEquals("n8jok5ay5dzabd5bym9f0cm5685rrjetr6pdxa",
                Punycode.encode("\u306A\u305C\u307F\u3093\u306A\u65E5\u672C\u8A9E\u3092" +
                        "\u8A71\u3057\u3066\u304F\u308C\u306A\u3044\u306E\u304B"));
        assertEquals("989aomsvi5e83db1d2a355cv1e0vak1dwrv93d5xbh15a0dt30a5jpsd879ccm6fea98c",
                Punycode.encode("\uC138\uACC4\uC758\uBAA8\uB4E0\uC0AC\uB78C\uB4E4\uC774" +
                        "\uD55C\uAD6D\uC5B4\uB97C\uC774\uD574\uD55C\uB2E4\uBA74" +
                        "\uC5BC\uB9C8\uB098\uC88B\uC744\uAE4C"));
        assertEquals("b1abfaaepdrnnbgefbadotcwatmq2g4l",
                Punycode.encode("\u043F\u043E\u0447\u0435\u043C\u0443\u0436\u0435\u043E" +
                        "\u043D\u0438\u043D\u0435\u0433\u043E\u0432\u043E\u0440" +
                        "\u044F\u0442\u043F\u043E\u0440\u0443\u0441\u0441\u043A" +
                        "\u0438"));
                // NOTE - the result in the specification has an error - it uses 'D' instead of 'd' in position 19
        assertEquals("PorqunopuedensimplementehablarenEspaol-fmd56a",
                Punycode.encode("Porqu\u00E9nopuedensimplementehablarenEspa\u00F1ol"));
        assertEquals("TisaohkhngthchnitingVit-kjcr8268qyxafd2f1b9g",
                Punycode.encode("T\u1EA1isaoh\u1ECDkh\u00F4ngth\u1EC3ch\u1EC9n\u00F3iti\u1EBFngVi\u1EC7t"));
    }

    @Test
    public void shouldDecodeStringsInSpecification() {
        assertEquals("\u0644\u064A\u0647\u0645\u0627\u0628\u062A\u0643\u0644" +
                "\u0645\u0648\u0634\u0639\u0631\u0628\u064A\u061F", Punycode.decode("egbpdaj6bu4bxfgehfvwxn"));
        assertEquals("\u4ED6\u4EEC\u4E3A\u4EC0\u4E48\u4E0D\u8BF4\u4E2D\u6587",
                Punycode.decode("ihqwcrb4cv8a8dqg056pqjye"));
        assertEquals("\u4ED6\u5011\u7232\u4EC0\u9EBD\u4E0D\u8AAA\u4E2D\u6587",
                Punycode.decode("ihqwctvzc91f659drss3x8bo0yb"));
        assertEquals("Pro\u010Dprost\u011Bnemluv\u00ED\u010Desky", Punycode.decode("Proprostnemluvesky-uyb24dma41a"));
        assertEquals("\u05DC\u05DE\u05D4\u05D4\u05DD\u05E4\u05E9\u05D5\u05D8" +
                "\u05DC\u05D0\u05DE\u05D3\u05D1\u05E8\u05D9\u05DD\u05E2" +
                "\u05D1\u05E8\u05D9\u05EA", Punycode.decode("4dbcagdahymbxekheh6e0a7fei0b"));
        assertEquals("\u092F\u0939\u0932\u094B\u0917\u0939\u093F\u0928\u094D" +
                "\u0926\u0940\u0915\u094D\u092F\u094B\u0902\u0928\u0939" +
                "\u0940\u0902\u092C\u094B\u0932\u0938\u0915\u0924\u0947" +
                "\u0939\u0948\u0902", Punycode.decode("i1baa7eci9glrd9b2ae1bj0hfcgg6iyaf8o0a1dig0cd"));
        assertEquals("\u306A\u305C\u307F\u3093\u306A\u65E5\u672C\u8A9E\u3092" +
                "\u8A71\u3057\u3066\u304F\u308C\u306A\u3044\u306E\u304B",
                Punycode.decode("n8jok5ay5dzabd5bym9f0cm5685rrjetr6pdxa"));
        assertEquals("\uC138\uACC4\uC758\uBAA8\uB4E0\uC0AC\uB78C\uB4E4\uC774" +
                "\uD55C\uAD6D\uC5B4\uB97C\uC774\uD574\uD55C\uB2E4\uBA74" +
                "\uC5BC\uB9C8\uB098\uC88B\uC744\uAE4C",
                Punycode.decode("989aomsvi5e83db1d2a355cv1e0vak1dwrv93d5xbh15a0dt30a5jpsd879ccm6fea98c"));
        assertEquals("\u043F\u043E\u0447\u0435\u043C\u0443\u0436\u0435\u043E" +
                "\u043D\u0438\u043D\u0435\u0433\u043E\u0432\u043E\u0440" +
                "\u044F\u0442\u043F\u043E\u0440\u0443\u0441\u0441\u043A" +
                "\u0438", Punycode.decode("b1abfaaepdrnnbgefbadotcwatmq2g4l"));
        assertEquals("Porqu\u00E9nopuedensimplementehablarenEspa\u00F1ol",
                Punycode.decode("PorqunopuedensimplementehablarenEspaol-fmd56a"));
        assertEquals("T\u1EA1isaoh\u1ECDkh\u00F4ngth\u1EC3ch\u1EC9n\u00F3iti\u1EBFngVi\u1EC7t",
                Punycode.decode("TisaohkhngthchnitingVit-kjcr8268qyxafd2f1b9g"));
    }

    @Test
    public void shouldEncodeStringsInWikipediaPage() {
        assertEquals("", Punycode.encode(""));
        assertEquals("a-", Punycode.encode("a"));
        assertEquals("A-", Punycode.encode("A"));
        assertEquals("3-", Punycode.encode("3"));
        assertEquals("--", Punycode.encode("-"));
        assertEquals("---", Punycode.encode("--"));
        assertEquals("London-", Punycode.encode("London"));
        assertEquals("Lloyd-Atkinson-", Punycode.encode("Lloyd-Atkinson"));
        assertEquals("This has spaces-", Punycode.encode("This has spaces"));
        assertEquals("-> $1.00 <--", Punycode.encode("-> $1.00 <-"));
        assertEquals("d0a", Punycode.encode("\u0411"));
        assertEquals("tda", Punycode.encode("\u00FC"));
        assertEquals("mxa", Punycode.encode("\u03B1"));
        assertEquals("fsq", Punycode.encode("\u4F8B"));
        assertEquals("n28h", Punycode.encode("\uD83D\uDE09"));
        assertEquals("mxacd", Punycode.encode("\u03B1\u03B2\u03B3"));
        assertEquals("Mnchen-3ya", Punycode.encode("M\u00FCnchen"));
        assertEquals("Mnchen-3ya-", Punycode.encode("Mnchen-3ya"));
        assertEquals("Mnchen-Ost-9db", Punycode.encode("M\u00FCnchen-Ost"));
        assertEquals("Bahnhof Mnchen-Ost-u6b", Punycode.encode("Bahnhof M\u00FCnchen-Ost"));
        assertEquals("abcdef-qua4k", Punycode.encode("ab\u00E6cd\u00F6ef"));
        assertEquals("80aafi6cg", Punycode.encode("\u043F\u0440\u0430\u0432\u0434\u0430"));
        assertEquals("22cdfh1b8fsa", Punycode.encode("\u0E22\u0E08\u0E06\u0E1F\u0E04\u0E0F\u0E02"));
        assertEquals("hq1bm8jm9l", Punycode.encode("\uB3C4\uBA54\uC778"));
        assertEquals("eckwd4c7cu47r2wf", Punycode.encode("\u30C9\u30E1\u30A4\u30F3\u540D\u4F8B"));
        assertEquals("MajiKoi5-783gue6qz075azm5e", Punycode.encode("Maji\u3067Koi\u3059\u308B5\u79D2\u524D"));
        assertEquals("bcher-kva8445foa", Punycode.encode("\u300Cb\u00FCcher\u300D"));
    }

    @Test
    public void shouldDecodeStringsInWikipediaPage() {
        assertEquals("", Punycode.decode(""));
        assertEquals("a", Punycode.decode("a-"));
        assertEquals("A", Punycode.decode("A-"));
        assertEquals("3", Punycode.decode("3-"));
        assertEquals("-", Punycode.decode("--"));
        assertEquals("--", Punycode.decode("---"));
        assertEquals("London", Punycode.decode("London-"));
        assertEquals("Lloyd-Atkinson", Punycode.decode("Lloyd-Atkinson-"));
        assertEquals("This has spaces", Punycode.decode("This has spaces-"));
        assertEquals("-> $1.00 <-", Punycode.decode("-> $1.00 <--"));
        assertEquals("\u0411", Punycode.decode("d0a"));
        assertEquals("\u00FC", Punycode.decode("tda"));
        assertEquals("\u03B1", Punycode.decode("mxa"));
        assertEquals("\u4F8B", Punycode.decode("fsq"));
        assertEquals("\uD83D\uDE09", Punycode.decode("n28h"));
        assertEquals("\u03B1\u03B2\u03B3", Punycode.decode("mxacd"));
        assertEquals("M\u00FCnchen", Punycode.decode("Mnchen-3ya"));
        assertEquals("Mnchen-3ya", Punycode.decode("Mnchen-3ya-"));
        assertEquals("M\u00FCnchen-Ost", Punycode.decode("Mnchen-Ost-9db"));
        assertEquals("Bahnhof M\u00FCnchen-Ost", Punycode.decode("Bahnhof Mnchen-Ost-u6b"));
        assertEquals("ab\u00E6cd\u00F6ef", Punycode.decode("abcdef-qua4k"));
        assertEquals("\u043F\u0440\u0430\u0432\u0434\u0430", Punycode.decode("80aafi6cg"));
        assertEquals("\u0E22\u0E08\u0E06\u0E1F\u0E04\u0E0F\u0E02", Punycode.decode("22cdfh1b8fsa"));
        assertEquals("\uB3C4\uBA54\uC778", Punycode.decode("hq1bm8jm9l"));
        assertEquals("\u30C9\u30E1\u30A4\u30F3\u540D\u4F8B", Punycode.decode("eckwd4c7cu47r2wf"));
        assertEquals("\u300Cb\u00FCcher\u300D", Punycode.decode("bcher-kva8445foa"));
    }

}

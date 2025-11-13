# punycode

[![Build Status](https://github.com/pwall567/punycode/actions/workflows/build.yml/badge.svg)](https://github.com/pwall567/punycode/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Maven Central](https://img.shields.io/maven-central/v/io.jstuff/punycode?label=Maven%20Central)](https://central.sonatype.com/artifact/io.jstuff/punycode)

Punycode encoder / decoder.

The functions are simple transcriptions into Java of the algorithms in the
[Punycode specification](https://www.rfc-editor.org/rfc/rfc3492.txt).

## Usage

To convert a string (e.g. an international domain name) into Punycode:
```java
    String encoded = Punycode.encode(domainName);
```

And to decode a Punycode string into Unicode:
```java
    String decoded = Punycode.decode(encodedName);
```

Unicode surrogate sequences will be accepted in the input string for encoding, and will be produced if required when
decoding.

## Dependency Specification

The latest version of the library is 1.0, and it may be obtained from the Maven Central repository.

### Maven
```xml
    <dependency>
      <groupId>io.jstuff</groupId>
      <artifactId>punycode</artifactId>
      <version>1.0</version>
    </dependency>
```
### Gradle
```groovy
    implementation 'io.jstuff:punycode:1.0'
```
### Gradle (kts)
```kotlin
    implementation("io.jstuff:punycode:1.0")
```

Peter Wall

2025-11-13

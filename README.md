
# XML Schema 1.1 parser for Java

A Java XML parser with XML Schema 1.1 validation.

This repository is a fork of the XML Schema 1.1 branch of [Apache Xerces-J](https://xerces.apache.org/xerces2-j/), with its full history.
It is not affiliated with the Apache Software Foundation.

See [ORIGIN.md](ORIGIN.md) for how this repository has been built.

## Usage

The parser is on Maven Central (see the [releases](https://github.com/xmlschema11/parser/releases) for the available versions):

```xml
<dependency>
  <groupId>io.github.xmlschema11</groupId>
  <artifactId>xmlschema11-parser</artifactId>
  <version>2.12.3-1</version>
</dependency>
```

With Java 8 add this dependency too, because the parser needs a class of the XML APIs that is in the JDK only since Java 9:

```xml
<dependency>
  <groupId>xml-apis</groupId>
  <artifactId>xml-apis</artifactId>
  <version>1.4.01</version>
</dependency>
```

XML Schema 1.0 is the default: to validate with XML Schema 1.1, ask for it.

```java
SchemaFactory factory = SchemaFactory.newInstance("http://www.w3.org/XML/XMLSchema/v1.1");
```

The Java packages are the ones of Apache Xerces-J, so this parser replaces it: the two can't be on the class path together.
See [CLASSPATH.md](CLASSPATH.md) if another dependency of your project brings in Xerces-J.

## Build Instructions

To build the parser you need a Java Development Kit (JDK), version 1.8 or higher: set the JAVA_HOME environment variable to its installation directory.

[Ant](https://ant.apache.org/) 1.10.2 or later is needed too.
It is in the `tools` directory, and a Windows batch file and a Linux shell script use it.

To compile the source code and make the JAR files, run the following command on Windows:

```
build.bat jars
```

or from Linux (make sure that build.sh is executable):

```
./build.sh jars
```

The results are in the `build` directory.

With Java 21 or later, add `-Djavac.source=1.8 -Djavac.target=1.8` to the command.

The classes are compiled for Java 7, but the build needs a later JDK to run: to compile them with the `javac` of a JDK 7, add `-Djavac.executable=<path of that javac>` to the command.

To build everything, including the documentation, use the `all` target instead of `jars`.

See [RELEASING.md](RELEASING.md) for how the releases are made.

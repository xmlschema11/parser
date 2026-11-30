# Using this parser where Apache Xerces-J is also present

This parser is a drop-in replacement for [Apache Xerces-J](https://xerces.apache.org/xerces2-j/): it has the same Java packages and classes, with different Maven coordinates.

Build tools tell libraries apart by their coordinates, so for them the two are unrelated.
When another dependency of your project brings in Xerces-J, both jars can end up on the class path, and Java takes every class from the jar that comes first: the result depends on the order of the dependencies.

Maven always behaves that way.
Gradle did too up to version 2.12.3-1 of this parser: since 2.12.3-2 it stops with an error instead, see [below](#gradle).

With both jars on the class path, things may work if this parser comes first.
If Xerces-J comes first, asking for XML Schema 1.1 fails with an error like this:

```
javax.xml.validation.SchemaFactoryConfigurationError: Provider for class javax.xml.validation.SchemaFactory cannot be created
Caused by: java.util.ServiceConfigurationError: javax.xml.validation.SchemaFactory: Provider org.apache.xerces.jaxp.validation.XMLSchema11Factory could not be instantiated
```

With the Java module system the order doesn't matter: two modules can't contain the same packages, so it always fails.

The solution is to keep Xerces-J out of the class path.
The libraries that need it then use this parser, which has the same classes.

With Java 8 remember that Xerces-J also brings in `xml-apis`, which is still needed: see the [README](README.md#usage).

Xerces-J is the most common case, but not the only one: see [Other copies of the same classes](#other-copies-of-the-same-classes).

## Maven

To find the dependencies that bring in Xerces-J:

```
mvn dependency:tree -Dincludes=xerces:xercesImpl
```

The output shows the path to it, for example:

```
[INFO] com.example:my-application:jar:1.0
[INFO] \- net.sourceforge.nekohtml:nekohtml:jar:1.9.22:compile
[INFO]    \- xerces:xercesImpl:jar:2.11.0:compile
```

Exclude Xerces-J from each of the dependencies listed there:

```xml
<dependency>
  <groupId>net.sourceforge.nekohtml</groupId>
  <artifactId>nekohtml</artifactId>
  <version>1.9.22</version>
  <exclusions>
    <exclusion>
      <groupId>xerces</groupId>
      <artifactId>xercesImpl</artifactId>
    </exclusion>
  </exclusions>
</dependency>
```

Maven has no way to exclude a library from the whole project, so a dependency added later can bring Xerces-J back.
The [Maven Enforcer Plugin](https://maven.apache.org/enforcer/maven-enforcer-plugin/) can make the build fail when that happens:

```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-enforcer-plugin</artifactId>
  <version>3.5.0</version>
  <executions>
    <execution>
      <goals>
        <goal>enforce</goal>
      </goals>
      <configuration>
        <rules>
          <bannedDependencies>
            <excludes>
              <exclude>xerces:xercesImpl</exclude>
            </excludes>
          </bannedDependencies>
        </rules>
      </configuration>
    </execution>
  </executions>
</plugin>
```

## Gradle

Since version 2.12.3-2 this parser tells Gradle that it provides the classes of `xerces:xercesImpl`.
Gradle then refuses to put both on the class path, and stops with an error like this:

```
Module 'io.github.xmlschema11:xmlschema11-parser' has been rejected:
   Cannot select module with conflict on capability 'xerces:xercesImpl:2.12.3' also provided by ['xerces:xercesImpl:2.11.0' (runtime)]
```

One of the two solutions below is needed, and they work with the previous versions too.

To find the dependencies that bring in Xerces-J:

```
gradle dependencyInsight --dependency xercesImpl --configuration runtimeClasspath
```

Gradle can be told that this parser replaces Xerces-J: it then uses this parser wherever Xerces-J is requested.

In `build.gradle`:

```groovy
dependencies {
    modules {
        module('xerces:xercesImpl') {
            replacedBy('io.github.xmlschema11:xmlschema11-parser', 'it contains the same classes')
        }
    }
}
```

In `build.gradle.kts`:

```kotlin
dependencies {
    modules {
        module("xerces:xercesImpl") {
            replacedBy("io.github.xmlschema11:xmlschema11-parser", "it contains the same classes")
        }
    }
}
```

As an alternative, Xerces-J can be excluded from the whole project.

In `build.gradle`:

```groovy
configurations.all {
    exclude group: 'xerces', module: 'xercesImpl'
}
```

In `build.gradle.kts`:

```kotlin
configurations.all {
    exclude(group = "xerces", module = "xercesImpl")
}
```

## Other copies of the same classes

Xerces-J with XML Schema 1.1 was never published on Maven Central by Apache, so over the years others published their own copies of it, and of the XPath 2.0 processor it needs.
These are the ones known at the time of writing.

With the classes of this parser:

- `org.exist-db.thirdparty.xerces:xercesImpl`
- `com.evolvedbinary.thirdparty.xerces:xercesImpl`
- `org.ibissource:ibis-xerces`
- `com.rackspace.apache:xerces2-xsd11`
- `org.opengis.cite.xerces:xercesImpl-xsd11`

With the classes of [its XPath 2.0 processor](https://github.com/xmlschema11/xpath20):

- `org.exist-db.thirdparty.org.eclipse.wst.xml:xpath2`
- `com.evolvedbinary.thirdparty.org.eclipse.wst.xml:xpath2`
- `org.opengis.cite.eclipse.webtools.sse:org.eclipse.wst.xml.xpath2.processor`
- `com.rackspace.eclipse.webtools.sourceediting:org.eclipse.wst.xml.xpath2.processor`

What is described above applies to them too: keep them out of the class path, using their coordinates instead of `xerces:xercesImpl` in the exclusions for [Maven](#maven) or [Gradle](#gradle).
Gradle doesn't detect these conflicts by itself, because this parser only declares that it provides the classes of `xerces:xercesImpl`.

## Libraries

A library should not depend on this parser.
The applications using that library would get this parser without having chosen it, and would have to deal with what is described above.

If a library needs XML Schema 1.1, it can ask for it through the standard `javax.xml.validation` API and let the applications choose the parser.

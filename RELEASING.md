# Releasing on Maven Central

The [Release workflow](.github/workflows/release.yml) publishes `io.github.xmlschema11:xmlschema11-parser`: see the [instructions shared by the xmlschema11 repositories](https://github.com/xmlschema11/.github/blob/main/RELEASING.md).

## Versions

A version is like `2.12.3-1`: the version of Apache Xerces-J the code is based on, which is the one in `build.xml`, followed by a counter.
The counter starts again from 1 when the first part changes.

## Checking a release

To build the same jars of a release, check out its tag and run this with Java 8 and with the Ant version used for the release (see the `Ant-Version` line in the manifest of the released jar):
```
ANT_OPTS=-Duser.timezone=UTC ant -Dparser.Version=<version> -Dparser.version=<version> jar sources-jar javadoc-jar
```
Then compare the SHA-512 of the three jars in `build` with the `.sha512` files of the GitHub release.

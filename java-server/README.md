# Ditto Java Server Quickstart App 🚀

## Prerequisites

For more information, see - [Java Install Guide](https://docs.ditto.live/sdk/latest/install-guides/java/server)

## Getting Started

1. Create an application at <https://portal.ditto.live/>.  Make note of the Database ID and development token.
2. Copy the `.env.sample` file at the top level of the `quickstart` repo to `.env` and add your Database ID and development token.
3. Synchronize your project with the Gradle file by clicking Build > Sync Project with Gradle Files.
4. Open a terminal and run the following command to launch the app:
   - `./gradlew bootRun`
5. Open http://localhost:8080 in a browser to interact with the app.

## Maven build

The Maven variant reuses this directory's application sources. From
`quickstart/java-server`, load the values from the quickstart root `.env` and
build with:

```sh
set -a
. ../.env
set +a
./java-spring-maven/mvnw -f java-spring-maven/pom.xml package -DskipTests
```

The Maven build embeds the three Ditto values in its generated configuration
class. If the environment variables are unset, empty values allow compilation.

When you bump the Ditto SDK version, check the published Ditto runtime metadata
for its Kotlin, Kotlin serialization, and Kotlin coroutines dependency versions,
then update the matching `kotlin.version`, `kotlin-serialization.version`, and
`kotlin-coroutines.version` properties in `java-spring-maven/pom.xml`. For example,
inspect the resolved versions with `dependency:tree` and run the Maven tests:

```sh
./java-spring-maven/mvnw -f java-spring-maven/pom.xml dependency:tree -Dincludes=org.jetbrains.kotlin,org.jetbrains.kotlinx
./java-spring-maven/mvnw -f java-spring-maven/pom.xml -Dtest=PresenceDeserializationTest test
```

## Additional Resources

- [Java Roadmap and Support Policy](https://docs.ditto.live/sdk/latest/install-guides/java/roadmap)
- [API Reference](https://docs.ditto.live/sdk/latest/api-reference/java)


## Offline-only mode (optional)

Set `DITTO_DATABASE_ID` and `DITTO_OFFLINE_LICENSE_TOKEN` in the repo-root
`.env` to run this app in offline-only mode (peer-to-peer only, no cloud sync).
When the offline token is non-empty, `DITTO_DEVELOPMENT_TOKEN` and
`DITTO_SERVER_URL` are not used. Request a token from <support@ditto.com>. See
the top-level [README](../README.md#offline-only-mode-optional) for full
details.

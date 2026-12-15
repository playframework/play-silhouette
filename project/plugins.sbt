resolvers += Resolver.sonatypeCentralSnapshots

addSbtPlugin(dependency = "ch.epfl.scala" % "sbt-version-policy" % "3.4.0")
addSbtPlugin(dependency = "com.github.sbt" % "sbt-unidoc" % "0.6.1")
addSbtPlugin(dependency = "org.playframework" % "sbt-plugin" % "3.1.0-M10-8e58e0a9-SNAPSHOT")
addSbtPlugin(dependency = "com.github.sbt" % "sbt-ci-release" % "1.12.1")

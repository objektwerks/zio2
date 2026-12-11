name := "zio2"
organization := "objektwerks"
version := "0.1-SNAPSHOT"
scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  val zioVersion = "2.1.26"
  val zioConfigVersion = "4.0.7"
  Seq(
    "dev.zio" %% "zio" % zioVersion,
    "dev.zio" %% "zio-http" % "3.11.2",
    "dev.zio" %% "zio-streams" % zioVersion,
    "dev.zio" %% "zio-json" % "0.9.2",
    "dev.zio" %% "zio-config" % zioConfigVersion,
    "dev.zio" %% "zio-config-typesafe" % zioConfigVersion,
    "dev.zio" %% "zio-config-magnolia" % zioConfigVersion,
    "dev.zio" %% "zio-logging" % "2.5.3",
    "dev.zio" %% "zio-cache" % "0.2.8",
    "dev.zio" %% "zio-direct" % "1.0.0-RC7",
    "io.getquill" %% "quill-jdbc-zio" % "4.8.6",
    "com.h2database" % "h2" % "2.4.240",
    "org.postgresql" % "postgresql" % "42.7.11",
    "org.scalafx" %% "scalafx" % "27.0.0-R39",
    "org.slf4j" % "slf4j-nop" % "2.0.17",
    "dev.zio" %% "zio-test" % zioVersion % Test,
    "dev.zio" %% "zio-test-sbt" % zioVersion % Test
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)

import sbt._

object Dependencies {
  private val circeVersion = "0.14.17"

  private val testContainersVersion = "0.44.1"
  private val awsVersion = "2.61.1"
  private val doobieVersion = "1.0.0-RC11"
  private val commonUtilsVersion = "0.2.0"

  lazy val awsApacheClient = "software.amazon.awssdk" % "apache-client" % awsVersion
  lazy val awsS3 = "software.amazon.awssdk" % "s3" % awsVersion
  lazy val awsSsm = "software.amazon.awssdk" % "ssm" % awsVersion
  lazy val snsUtils = "uk.gov.nationalarchives" %% "sns-utils" % "0.1.345"
  lazy val s3Utils = "uk.gov.nationalarchives" %% "s3-utils" % "0.1.345"
  lazy val backendCheckUtils = "uk.gov.nationalarchives" %% "tdr-backend-checks-utils" % commonUtilsVersion
  lazy val circeCore = "io.circe" %% "circe-core" % circeVersion
  lazy val circeParser = "io.circe" %% "circe-parser" % circeVersion
  lazy val circeGeneric = "io.circe" %% "circe-generic" % circeVersion
  lazy val scalaTest = "org.scalatest" %% "scalatest" % "3.2.20"
  lazy val testContainersScala = "com.dimafeng" %% "testcontainers-scala-scalatest" % testContainersVersion
  lazy val testContainersPostgres = "com.dimafeng" %% "testcontainers-scala-postgresql" % testContainersVersion
  lazy val mockito = "org.mockito" %% "mockito-scala" % "2.2.4"
  lazy val wiremock = "com.github.tomakehurst" % "wiremock" % "3.0.1"
  lazy val metadataSchema =  "uk.gov.nationalarchives" %% "da-metadata-schema" % "0.0.158"
  lazy val catsEffect = "org.typelevel" %% "cats-effect" % "3.7.1"
  lazy val graphqlClient = "uk.gov.nationalarchives" %% "tdr-graphql-client" % "0.0.309"
  lazy val generatedGraphql = "uk.gov.nationalarchives" %% "tdr-generated-graphql" % "0.0.502"
  lazy val authUtils = "uk.gov.nationalarchives" %% "tdr-auth-utils" % "0.0.312"
  lazy val typesafeConfig = "com.typesafe" % "config" % "1.4.10"
  lazy val tdrStatuses = "uk.gov.nationalarchives" %% "tdr-statuses" % commonUtilsVersion
  lazy val objectKeyContext = "uk.gov.nationalarchives" %% "tdr-object-key-context" % commonUtilsVersion
  lazy val catsEffectTesting = "org.typelevel" %% "cats-effect-testing-scalatest" % "1.8.0"
  lazy val log4cats = "org.typelevel" %% "log4cats-slf4j" % "2.8.0"
  lazy val slf4jSimple = "org.slf4j" % "slf4j-simple" % "2.0.20"
}

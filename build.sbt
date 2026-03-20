lazy val scala2 = project
  .in(file("scala2"))
  .settings(
    name := "scala2",
    scalaVersion := "2.13.18",
  )

lazy val scala3 = project
  .in(file("scala3"))
  .dependsOn(scala2)
  .settings(
    name := "scala3",
    scalaVersion := "3.8.2",
  )

lazy val root = project
  .in(file("."))
  .aggregate(scala2, scala3)
  .settings(
    name := "scala3-nosuchmethoderror-bug-reproduction"
  )

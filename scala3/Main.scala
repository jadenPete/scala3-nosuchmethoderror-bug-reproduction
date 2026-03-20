object ConcreteSelfType extends SelfType[Int]

class ExtendedInner extends ConcreteSelfType.InnerClass

object Main {
  def main(arguments: Array[String]): Unit = println(new ExtendedInner)
}

open class Mzazi{
    val dad="Like watching football"
    val mum="Like going shopping"
}
class Boy:Mzazi(){
    fun boys(){
        println("The boy:$dad")
    }

}
class Girl:Mzazi(){
    fun girls(){
        println("The girl:$mum")
    }


}

fun main() {
    val mvulana=Boy()
    mvulana.boys()
    val msichana=Girl()
    msichana.girls()
}
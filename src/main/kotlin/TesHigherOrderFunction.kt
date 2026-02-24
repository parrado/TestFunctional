import kotlin.random.Random

fun main() {

    //n=2^20
    val n: Int = 1.shl(20)

    val myList = List<Double>(n,{ item ->
        Random.nextDouble()
    })

    println(myList[0])

    val myf={ item: Double ->
        item+0.5
    }


    var squaredList= myList.map(myf)

    println(squaredList[0])
}


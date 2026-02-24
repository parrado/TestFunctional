


fun main() {
    val value1 = 0.37;
    //Función anónima
    val myFun1= fun(x: Double): Double { return x * x }

    //Expresión Lambda
    val myFun2 = { x: Double-> x*x }

    var f1:(Double)->Double = myFun1
    var f2 = myFun2

    println(f1(value1)+f2(value1))
}


//Package to handle coroutines
import kotlinx.coroutines.*


//Async function to compute factorial of n
fun delayedFactorialAsync(n: Int): Deferred<Long> {
    //Launches coroutine
    return GlobalScope.async {

        //Co-routine computes factorial
        var fact:Long=1
        for(i in 1..n){
            delay(1000)
            fact*=i
        }
        //Lambda expression return
        fact
    }
}

//main function has to be declared as suspend function as long as it calls an asynchronous function
suspend  fun main() {

    //Calls asynchronous function
   val  deferred1 = delayedFactorialAsync(10)
    val  deferred2 = delayedFactorialAsync(15)

    //Main function sleeps meanwhile factorial is being computed
     Thread.sleep(1000)

    //Prints hello after sleeping
     println("Hello")

    //Waits for asynchronous function to complete
     println(deferred1.await())
    println(deferred2.await())
}






fun main(){

    httpGet("https://postman-echo.com/get?foo1=bar1&foo2=bar2"
    ) { response ->

        println("This is the server response: $response")

    }

    println("Waiting for Server ...");
    Thread.sleep(10000)
}
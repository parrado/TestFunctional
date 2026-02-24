


import kotlinx.coroutines.Deferred
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import java.io.*
import java.net.HttpURLConnection
import java.net.URL


fun httpPostAsync(url: String, data: String): Deferred<String> {

    return  GlobalScope.async {
        //Builds URL object
        val url = URL(url)

        //String to return response
        val response: String
        //Creates HTTP connection
        var conn= url.openConnection() as HttpURLConnection

        conn.readTimeout = 10000
        conn.connectTimeout = 15000
        conn.requestMethod = "POST"
        conn.doInput = true
        conn.doOutput = true

        //Objects to manage data to server
        val outputStream : OutputStream = conn.getOutputStream()
        val outputStreamWriter = OutputStreamWriter(outputStream)
        val bufferedWriter = BufferedWriter(outputStreamWriter)

        bufferedWriter.write(data)
        bufferedWriter.flush()

        //Objects to manage response from server
        val inputStream : InputStream = conn.getInputStream()
        val inputStreamReader = InputStreamReader(inputStream)
        val bufferedReader = BufferedReader(inputStreamReader)

        bufferedReader.readLine()
    }



}


suspend fun main() {

    val  deferred = httpPostAsync("https://postman-echo.com/post","user=alex&password=18399636")

    println(deferred.await())
}




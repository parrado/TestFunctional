import com.beust.klaxon.JsonArray
import com.beust.klaxon.JsonObject
import com.beust.klaxon.Klaxon
import java.io.StringReader

//Data class for sketches
data class Sketch(var fileName:String,var _id:String)


//Main function is suspend type
suspend fun main() {

    //Creates REST client object, argument is API URL
    val restClient = RESTClient("http://localhost:8080/")

    //User API key (use a valid key)
    val auth= "5f0e12e705672e2012cde560"

    //Creates new user
    restClient.httpPostAsync("/create/user","user=john&password=doe")
    println("You registered a new user and server said: ${restClient.wait()}")

    //Creates new file
    restClient.httpPostAsync("/create/file?auth=$auth","fileName=hello.ino")
    println("You created a new file and server said: ${restClient.wait()}")

    //Gets list of files
    restClient.httpGetAsync("/files?auth=$auth")
    var response = restClient.wait()


    //Parses JSON array
    try {
        val aux = Klaxon().parseJsonObject(StringReader(response))

        val sketches = aux["files"] as JsonArray<JsonObject>
        val sketch =  Klaxon().parseFromJsonObject<Sketch>(sketches[0])



        println("You own ${sketches.size} files")

        //Deletes the file
        //restClient.httpDeleteAsync("/file/${file!!._id}?auth=$auth");
       // println(restClient.wait())

        //Sends sketch contents
        restClient.httpPutAsync("/file/${sketch!!._id}?auth=$auth", "fileContents=void setup(){"  +
                "}" +
                "\n" +
                "void loop(){\n" +
                "}")

        println("You sent sketch contents and server said: ${restClient.wait()}")


        restClient.httpGetAsync("/file/${sketch._id}?auth=$auth")
        println("Contents of file ${sketch.fileName} is ${restClient.wait()}")


        restClient.httpGetAsync("/flash/file/${sketch._id}?auth=$auth")
        println(restClient.wait())

    }catch (e: com.beust.klaxon.KlaxonException){
        println("Invalid server response")
    }

}
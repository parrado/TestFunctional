import com.beust.klaxon.JsonArray
import kotlin.random.Random
import com.beust.klaxon.Klaxon
import java.io.StringReader




suspend fun main() {

    //Creates REST client object, argument is API URL
    val restClient = RESTClient("http://[2800:484:6881:f080:187d:d756:ec76:1767]:8080/")

    //User API key
    val auth= "5e592d52351ecc549689d882"

    //Registers new user
    //restClient.httpPostAsync("/register/user","user=john&password=doe")
    //println("You registered a new user ${restClient.wait()}")
    //Registers new device
     restClient.httpPostAsync("/register/device?auth=$auth")
     println("You registered a new device ${restClient.wait()}")


    //Gets list of devices
    restClient.httpGetAsync("/devices?auth=$auth")

    //Parses JSON array
    var response = restClient.wait()

    try {
        val aux = Klaxon().parseJsonObject(StringReader(response))

        val devices = aux["devices"] as JsonArray<String>
        val device = devices[0]

        println("You have registered ${devices.size} devices")



        restClient.httpPutAsync("/device/${device}?auth=$auth", "value=${Random.nextDouble()}")
        println(restClient.wait())


        restClient.httpGetAsync("/device/${device}/value?auth=$auth")
        println("Value of device $device is ${restClient.wait()}")
    }catch (e: com.beust.klaxon.KlaxonException){
        println("Invalid server response")
    }

}
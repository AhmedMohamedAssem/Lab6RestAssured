import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
    @BeforeMethod
    public void SetUp()
    {
        RestAssured.baseURI="https://restful-booker.herokuapp.com";
    }
}

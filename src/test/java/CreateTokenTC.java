import Builders.RequestBuilder;
import EndPoints.ProjectEndPoints;
import Pojo.RequestClasses.CreateTokenRequest;
import Pojo.ResponseClasses.CreateTokenResponse;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateTokenTC extends BaseClass{

    @Test
    public void Check_Login_With_Valid_Credentials_P()
    {
        CreateTokenRequest request = new CreateTokenRequest();
        request.setusername("admin");
        request.setpassword("password123");

        CreateTokenResponse MyToken =
                given().header("Content-Type","application/json")
                .body(request)
                .when().post(ProjectEndPoints.Auth)
                .then().log().all().statusCode(200).extract().as(CreateTokenResponse.class);

        Assert.assertFalse(MyToken.gettoken().isEmpty());
    }


    @Test
    public void Check_Another_HTTPMethod_N()
    {
        CreateTokenRequest request = new CreateTokenRequest();
        request.setusername("admin123");
        request.setpassword("password123");

      Response MyResponse =  given().spec(RequestBuilder.SetRequest())
                .body(request)
                .when().post(ProjectEndPoints.Auth)
                .then().log().all().statusCode(200).extract().response();

        JsonPath Js = MyResponse.jsonPath();
        Assert.assertEquals(Js.getString("reason"),"Bad credentials");
    }

    @Test
    public void Check_Login_With_Invalid_Credentials()
    {

    }
}

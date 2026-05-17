import EndPoints.ProjectEndPoints;
import Pojo.CommonClasses.BookingDates;
import Pojo.CommonClasses.RequestBodyOfMultiRequest;
import Pojo.RequestClasses.CreateTokenRequest;
import Pojo.ResponseClasses.CreateTokenResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateBookingTC extends BaseClass{
    CreateTokenResponse Mytoken;
    @BeforeMethod
    public void SetUp_BeforeUpdateRequests()
    {
        CreateTokenRequest request = new CreateTokenRequest();
        request.setusername("admin");
        request.setpassword("password123");

        Mytoken=
                given().header("Content-Type","application/json")
                        .body(request)
                        .when().post(ProjectEndPoints.Auth)
                        .then().log().all().statusCode(200).extract().as(CreateTokenResponse.class);
    }
    @Test
    public void CheckUpdateBookingWithValidData()
    {
        BookingDates bookingDates = new BookingDates();
        bookingDates.setcheckin("05/05/2005");
        bookingDates.setcheckout("09/09/2005");
        RequestBodyOfMultiRequest updateData = new RequestBodyOfMultiRequest();
        updateData.setfirstname("hany");
        updateData.setlastname("mohamed");
        updateData.settotalprice(500);
        updateData.setdepositpaid(false);
        updateData.setbookingdates(bookingDates);
        updateData.setadditionalneeds("lunch");

        given().header("Content-Type","application/json")
                .header("Accept","application/json")
                .header("Cookie","token="+Mytoken.gettoken())
                .body(updateData)
                .when().put(ProjectEndPoints.Booking+"/5")
                .then().log().all().statusCode(200);


    }
}

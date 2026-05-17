import Builders.RequestBuilder;
import EndPoints.ProjectEndPoints;
import Pojo.CommonClasses.BookingDates;
import Pojo.CommonClasses.RequestBodyOfMultiRequest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingTC extends BaseClass{
    @Test
    public void CreateBookingWithValidData()
    {
        RequestBodyOfMultiRequest bookingdata = new RequestBodyOfMultiRequest();
        BookingDates bookingDates = new BookingDates();
        bookingDates.setcheckin("2005-05-05");
        bookingDates.setcheckout("2009-09-09");


        bookingdata.setfirstname("Ahmed");
        bookingdata.setlastname("Assem");
        bookingdata.setbookingdates(bookingDates);
        bookingdata.setadditionalneeds("Breakfast");
        bookingdata.settotalprice(5000);
        bookingdata.setdepositpaid(true);

        given().log().all().spec(RequestBuilder.SetRequest())
                .header("Accept","application/json")
                .body(bookingdata)
                .when().post(ProjectEndPoints.Booking)
                .then().log().all().statusCode(200).extract().response();
    }

}

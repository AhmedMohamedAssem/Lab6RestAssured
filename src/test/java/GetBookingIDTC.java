import EndPoints.ProjectEndPoints;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetBookingIDTC extends BaseClass{
    @Test
    public void VerifyBookingIdIsReturned()
    {
        given().
                when().get(ProjectEndPoints.Booking)
                .then().log().all().statusCode(200);
    }
}

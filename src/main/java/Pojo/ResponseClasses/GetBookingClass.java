package Pojo.ResponseClasses;

import Pojo.CommonClasses.BookingIDClass;

import java.util.List;

public class GetBookingClass {
    private List<BookingIDClass>bookingid;

    public List<BookingIDClass> getbookingid() {
        return bookingid;
    }

    public void setbookingid(List<BookingIDClass> bookingid) {
        this.bookingid = bookingid;
    }
}

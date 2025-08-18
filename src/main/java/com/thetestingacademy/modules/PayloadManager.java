package com.thetestingacademy.modules;

import com.github.javafaker.Faker;
import com.google.gson.Gson;
import com.thetestingacademy.pojos.RequestPojo.RestfulBooker.Booking;
import com.thetestingacademy.pojos.RequestPojo.RestfulBooker.BookingDates;
import com.thetestingacademy.pojos.ResponsePojo.RestfulBooker.BookingResponse;

public class PayloadManager {

    // the responsibility of POJO is to serialisation and deserialisatiin

    Gson gson;
    Faker faker;

    //Serialisation
    // convert the java object to JSON string to use as Playload

    //  valid booking dates

    public String createPlayloadBookingAsString(){
        Booking booking = new Booking();
        booking.setFirstname("Pallavi");
        booking.setLastname("M S");
        booking.setTotalprice(123);
        booking.setDepositpaid(true);

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("2024-02-01");
        bookingdates.setCheckout("2024-02-05");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        System.out.println(booking);
        return gson.toJson(booking);

 //       {
//            "firstname" : "LUCKY",
//                "lastname" : "Dutta",
//                "totalprice" : 3000,
//                "depositpaid" : true,
//                "bookingdates" : {
//            "checkin" : "2025-07-22",
//                    "checkout" : "2025-07-27"
//        },
//            "additionalneeds" : "Breakfast"
//        }
    }


    // Invalid booking dates
    public String createPlayloadBookingAsStringWrongBody(){
        Booking booking = new Booking();
        booking.setFirstname("123sddf");
        booking.setLastname("@@");
        booking.setTotalprice(123);
        booking.setDepositpaid(false);

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("5024-02-01");
        bookingdates.setCheckout("5024-02-05");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("####");

        System.out.println(booking);

        //Java Object to JSON

        gson = new Gson();
        String jsonStringBooking = gson.toJson(booking);
        return jsonStringBooking;


    }

    //Dyanamic booking dates
    //  This option is you dynamically generate the first name, last name and other variables.

    public String createPlayloadBookingFakerJS(){
         faker = new Faker();
         Booking booking = new Booking();
         booking.setFirstname(faker.name().firstName());
         booking.setLastname(faker.name().lastName());
         booking.setTotalprice(faker.random().nextInt(1, 1000));
         booking.setDepositpaid(faker.random().nextBoolean());

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("2024-02-01");
        bookingdates.setCheckout("2024-02-05");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        System.out.println(booking);

        // Java Object -> JSON
        gson = new Gson();
        String jsonStringBooking = gson.toJson(booking);
        return jsonStringBooking;

        // method with the dynamic data we use,
        // we will fetch the data from excel file.
        // Apache POI
        // String the value, firstName, lastName, and everything, and then we will verify from the response.


    }

    //Deserialisation
    // Covert JSON String to Java Object so that we can verify response body

    public BookingResponse bookingresponseJava(String responseString){
        gson = new Gson();
        BookingResponse bookingResponse = gson.fromJson(responseString, BookingResponse.class);
        return bookingResponse;

    }



}

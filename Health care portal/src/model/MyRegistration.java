package model;

import java.sql.Date;

public class MyRegistration {

    private int registrationId;
    private String campName;
    private Date campDate;
    private String location;
    private String doctorName;
    private Date registrationDate;

    public MyRegistration(int registrationId, String campName,
                          Date campDate, String location,
                          String doctorName, Date registrationDate) {

        this.registrationId = registrationId;
        this.campName = campName;
        this.campDate = campDate;
        this.location = location;
        this.doctorName = doctorName;
        this.registrationDate = registrationDate;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public String getCampName() {
        return campName;
    }

    public Date getCampDate() {
        return campDate;
    }

    public String getLocation() {
        return location;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }
}
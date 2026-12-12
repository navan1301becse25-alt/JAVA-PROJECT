package model;

import java.sql.Date;

public class Camp {

    private int campId;
    private String campName;
    private Date campDate;
    private String location;
    private String doctorName;
    private String description;

    public Camp(int campId, String campName, Date campDate,
                String location, String doctorName, String description) {

        this.campId = campId;
        this.campName = campName;
        this.campDate = campDate;
        this.location = location;
        this.doctorName = doctorName;
        this.description = description;
    }

    public int getCampId() {
        return campId;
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

    public String getDescription() {
        return description;
    }
}
package com.example.modul7;

public class Activity extends Base {
    private String activity;
    private String location;
    private String date;
    private String longTime;

    public Activity(int id, String activity, String location, String date, String longTime) {
        super(id);
        this.activity = activity;
        this.location = location;
        this.date = date;
        this.longTime = longTime;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLongTime() {
        return longTime;
    }

    public void setLongTime(String longTime) {
        this.longTime = longTime;
    }
}
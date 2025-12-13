package com.example.modul7;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ActivityService implements CRUD<Activity> {
    private ObservableList<Activity> records = FXCollections.observableArrayList();
    private int autoId = 1;

    @Override
    public void create(Activity a) {
        records.add(a);
    }

    @Override
    public void update(Activity prevData, Activity newData) {
        prevData.setActivity(newData.getActivity());
        prevData.setLocation(newData.getLocation());
        prevData.setDate(newData.getDate());
        prevData.setLongTime(newData.getLongTime());
    }

    @Override
    public void delete(Activity a) {
        records.remove(a);
    }

    @Override
    public ObservableList<Activity> getAll() {
        return records;
    }
}
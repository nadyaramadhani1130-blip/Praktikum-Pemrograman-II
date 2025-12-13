package com.example.modul7;

import javafx.collections.ObservableList;

public interface CRUD<T> {
    void create(T data);
    void update(T prevData, T newData);
    void delete(T data);
    ObservableList<T> getAll();
}
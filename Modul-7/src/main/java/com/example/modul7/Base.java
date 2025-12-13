package com.example.modul7;

public abstract class Base {
    protected int id;

    public Base(int id) {
        this.id = id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
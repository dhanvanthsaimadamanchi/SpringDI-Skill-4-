package com.example.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("102")
    private int studentId;

    @Value("Dhanvanth")
    private String name;

    @Value("BTech")
    private String course;

    @Value("3")
    private int year;

    public void display() {
        System.out.println(studentId+" "+name+" "+course+" "+year);
    }
}
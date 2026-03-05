package com.example.javadoclistycitylab6;


import java.util.Collections;
import java.util.List;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<Object> {
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

}

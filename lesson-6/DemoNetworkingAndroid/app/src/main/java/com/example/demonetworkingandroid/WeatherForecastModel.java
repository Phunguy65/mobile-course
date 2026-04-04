package com.example.demonetworkingandroid;

public class WeatherForecastModel {
    private String time;
    private String temperature;
    private String windSpeed;

    public WeatherForecastModel(String time, String temperature, String windSpeed, String icon) {
        this.time = time;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.icon = icon;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(String windSpeed) {
        this.windSpeed = windSpeed;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    private String icon;

}

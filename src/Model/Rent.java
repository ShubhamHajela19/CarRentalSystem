package Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Rent {
    private int ID;
    private user user;
    private car car;
    private LocalDateTime dateTime;
    private int hours;
    private double total;
    private String status;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Rent(){
        dateTime = LocalDateTime.now();
    }
    public Rent(int ID){
        this.ID = ID;
        dateTime = LocalDateTime.now();
    }
    public void setID(int ID){
        this.ID = ID;
    }
    public void setUser(user user){
        this.user = user;
    }
    public void setCar(car car){
        this.car = car;
    }
    public String getDateTime(){
        return formatter.format(dateTime);
    }
    public void setDateTime(String dateTimeString){
        this.dateTime = LocalDateTime.parse(dateTimeString, formatter);
    }
    public int getHours(){
        return hours;
    }
    public void setHours(int hours){
        this.hours = hours;
    }
    public double getTotal(){
        return total;
    }
    public void setTotal(double total){
        this.total = total;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
}

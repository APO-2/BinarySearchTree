package model;

import java.util.Date;

public class Achievement implements Comparable<Achievement> {

    private String name;
    private boolean status;
    private Date dateUnlocked;

    public Achievement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isStatus() {
        return status;
    }

    public Date getDateUnlocked() {
        return dateUnlocked;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setDateUnlocked(Date dateUnlocked) {
        this.dateUnlocked = dateUnlocked;
    }

    @Override
    public int compareTo(Achievement o) {
        //Es mayor
        if(this.getName().compareTo(o.getName()) > 0){
            return 1;
        }
        //Es menor
        else if(this.getName().compareTo(o.getName()) < 0){
            return -1;
        }
        //Son iguales
        else {
            return 0;
        }
    }
}

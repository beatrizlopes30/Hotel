package packageb;

import model.exceptions.*;

import java.text.*;
import java.util.*;
import java.util.concurrent.*;

public class Reservation {
    private int number;
    private Date checkIn;
    private Date checkOut;

    public Reservation(Date checkIn, Date checkOut, int number) {
        if (!checkOut.after(checkIn)){
            throw new DomainException("Check-out date must be after check-in date");
        }
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.number = number;
    }

    public Date getCheckIn() {
        return checkIn;
    }


    public Date getCheckOut() {
        return checkOut;
    }


    public int getNumber() {
        return number;
    }

    public  long duration(){
        long diff = checkOut.getTime() - checkIn.getTime();
        return  TimeUnit.DAYS.convert(diff,TimeUnit.MILLISECONDS);
    }

    public void updateDates(Date checkIn, Date checkOut) {
        Date now = new Date();
        if (checkIn.before(now) || checkOut.before(now)) {
            throw new DomainException("Error in reservation: Check-out date must be after check-in date");
        }
        if (!checkOut.after(checkIn)) {
            throw new DomainException("Error in reservation: Check-out date must be after check-in date");
        }
            this.checkIn = checkIn;
            this.checkOut = checkOut;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return
        "Reservation: " +
                "checkIn=" + sdf.format(checkIn) +
                ", number=" + number +
                ", checkOut=" + sdf.format(checkOut) + ", "
                + duration() + " nigths";
    }
}
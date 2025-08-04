package packageb;

import model.exceptions.*;

import java.text.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
                System.out.println("Room number: ");
                int number = sc.nextInt();
                System.out.println("Check-in date (dd/MM/yyyy): ");
                Date checkIn = sdf.parse(sc.next());
                System.out.println("Check-out date (dd/MM/yyyy): ");
                Date checkOut = sdf.parse(sc.next());
                Reservation reservation = new Reservation(checkIn, checkOut, number);
                System.out.println(reservation);
                System.out.println();
                System.out.println("Update check-in date (dd/MM/yyyy): ");
                checkIn = sdf.parse(sc.next());
                System.out.println("Update check-out date (dd/MM/yyyy): ");
                checkOut = sdf.parse(sc.next());
                reservation.updateDates(checkIn,checkOut);
    }
        catch (ParseException e){
            System.out.println("Invalid date format");
        }
        catch (DomainException e){
            System.out.println("Error in reservation: " + e.getMessage());
        }
        catch (RuntimeException e){
            System.out.println("Unexpected error");
        }
    }
}
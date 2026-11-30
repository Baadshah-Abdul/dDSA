import javax.swing.*;
import java.util.ArrayList;

class InvalidNightException extends Exception {
    public InvalidNightException(String msg) {
        super(msg);
    }
}


interface Payable {
    double SERVICE_CHARGE = 0.12;   
    double totalAmount();           
}

abstract class Room implements Payable {

    private static int idCounter = 0;      

    private final String bookingId;        
    private final String guestName;
    private final int nights;

    public Room(String guestName, int nights) {
        this.bookingId = "B" + (++idCounter);
        this.guestName = guestName;
        this.nights    = nights;
    }

    // Encapsulation – getters only
    public String getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public int    getNights()    { return nights; }

    // Abstract – each room type supplies its own rate
    public abstract double ratePerNight();

    // Base billing (rate × nights + 12% service charge)
    @Override
    public double totalAmount() {
        return nights * ratePerNight() * (1 + SERVICE_CHARGE);
    }

    // OVERLOADED billing – extra beds at ₹500 each (also taxed)
    public double totalAmount(int extraBeds) {
        return (nights * ratePerNight() + extraBeds * 500.0) * (1 + SERVICE_CHARGE);
    }
}


class StandardRoom extends Room {

    public StandardRoom(String guestName, int nights) {
        super(guestName, nights);
    }

    @Override
    public double ratePerNight() {
        return 2000;
    }
}


class DeluxeRoom extends Room {

    private static final double CLEANING = 1500.0;   // fixed cleaning charge

    public DeluxeRoom(String guestName, int nights) {
        super(guestName, nights);
    }

    @Override
    public double ratePerNight() {
        return 3500;
    }

    @Override
    public double totalAmount() {
        double base = getNights() * ratePerNight() + CLEANING;
        return base * (1 + SERVICE_CHARGE);
    }

    @Override
    public double totalAmount(int extraBeds) {
        double base = getNights() * ratePerNight()
                    + CLEANING
                    + extraBeds * 500.0;
        return base * (1 + SERVICE_CHARGE);
    }
}


public class RoomBookingSystem {

    public static void main(String[] args) {

        ArrayList<Room> bookings = new ArrayList<>();
        StringBuilder   report   = new StringBuilder();
        double          grandTotal = 0.0;

        for (int i = 0; i < 3; i++) {
            try {
                // ---- Guest name ----
                String name = JOptionPane.showInputDialog(
                        "Booking #" + (i + 1) + "\nEnter guest name:");
                if (name == null || name.trim().isEmpty())
                    throw new IllegalArgumentException("Guest name required");

                String nightStr = JOptionPane.showInputDialog(
                        "Enter number of nights (1–30):");
                if (nightStr == null)
                    throw new IllegalArgumentException("Nights required");
                int nights = Integer.parseInt(nightStr.trim());

                if (nights < 1 || nights > 30)
                    throw new InvalidNightException(
                            "Nights must be between 1 and 30. Got: " + nights);

                String[] opts = {"Standard (₹2000/night)",
                                 "Deluxe (₹3500/night + ₹1500 cleaning)"};
                int choice = JOptionPane.showOptionDialog(null,
                        "Choose room type for " + name,
                        "Room Type",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null, opts, opts[0]);

                Room room = (choice == 0)
                        ? new StandardRoom(name.trim(), nights)
                        : new DeluxeRoom(name.trim(), nights);

                bookings.add(room);      // store VALID record only

            } catch (InvalidNightException ex) {
                JOptionPane.showMessageDialog(null,
                        "Booking skipped: " + ex.getMessage(),
                        "Invalid Night", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Booking skipped: nights must be a number.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null,
                        "Booking skipped: " + ex.getMessage(),
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ---------- Build report ----------
        report.append("========== HOTEL BOOKING REPORT ==========\n");
        for (Room r : bookings) {
            double amt = r.totalAmount();          // polymorphic call
            grandTotal += amt;

            report.append("Booking ID : ").append(r.getBookingId()).append("\n")
                  .append("Guest      : ")
                  .append(r.getGuestName().toUpperCase()).append("\n")
                  .append("Room Type  : ")
                  .append(r.getClass().getSimpleName()).append("\n")
                  .append("Nights     : ").append(r.getNights()).append("\n")
                  .append("Amount (₹) : ")
                  .append(String.format("%.2f", amt)).append("\n")
                  .append("------------------------------------------\n");
        }
        report.append("TOTAL EARNINGS (₹): ")
              .append(String.format("%.2f", grandTotal));

        // ---------- Single message dialog ----------
        JOptionPane.showMessageDialog(null,
                report.toString(),
                "Report",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
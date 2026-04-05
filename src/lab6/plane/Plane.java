package lab6.plane;

public class Plane {
    private final PlaneSeat[] seat;
    private int numEmptySeat;

    public Plane() {
        seat = new PlaneSeat[12];
        for (int i = 0; i < seat.length; i++) {
            seat[i] = new PlaneSeat(i + 1);
        }
        numEmptySeat = 12;
    }

    private PlaneSeat[] sortSeats() {
        PlaneSeat[] copy = new PlaneSeat[seat.length];
        int count = 0;
        for (PlaneSeat s : seat) {
            if (s.isOccupied()) {
                copy[count++] = s;
            }
        }

        for (int i = 0; i < count - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < count; j++) {
                if (copy[j].getCustomerID() < copy[minIndex].getCustomerID()) {
                    minIndex = j;
                }
            }
            PlaneSeat temp = copy[i];
            copy[i] = copy[minIndex];
            copy[minIndex] = temp;
        }
        return copy;
    }

    public void showNumEmptySeats() {
        System.out.println("There are " + numEmptySeat + " empty seats");
    }

    public void showEmptySeats() {
        System.out.println("The following seats are empty:");
        for (PlaneSeat s : seat) {
            if (!s.isOccupied()) {
                System.out.println("SeatID " + s.getSeatID());
            }
        }
    }

    public void showAssignedSeats(boolean bySeatId) {
        System.out.println("The seat assignments are as follow:");
        if (bySeatId) {
            for (PlaneSeat s : seat) {
                if (s.isOccupied()) {
                    System.out.println("SeatID " + s.getSeatID() + " assigned to CustomerID " + s.getCustomerID() + ".");
                }
            }
            return;
        }

        PlaneSeat[] sorted = sortSeats();
        for (PlaneSeat s : sorted) {
            if (s != null) {
                System.out.println("SeatID " + s.getSeatID() + " assigned to CustomerID " + s.getCustomerID() + ".");
            }
        }
    }

    public void assignSeat(int seatId, int cust_id) {
        if (seatId < 1 || seatId > seat.length) {
            System.out.println("Invalid SeatID.");
            return;
        }

        for (PlaneSeat s : seat) {
            if (s.isOccupied() && s.getCustomerID() == cust_id) {
                System.out.println("Customer already assigned a seat.");
                return;
            }
        }

        PlaneSeat target = seat[seatId - 1];
        if (target.isOccupied()) {
            System.out.println("Seat already assigned to a customer.");
            return;
        }

        target.assign(cust_id);
        numEmptySeat--;
        System.out.println("Seat Assigned!");
    }

    public void unAssignSeat(int seatId) {
        if (seatId < 1 || seatId > seat.length) {
            System.out.println("Invalid SeatID.");
            return;
        }

        PlaneSeat target = seat[seatId - 1];
        if (!target.isOccupied()) {
            System.out.println("Seat is already empty.");
            return;
        }

        target.unAssign();
        numEmptySeat++;
        System.out.println("Seat Unassigned!");
    }
}

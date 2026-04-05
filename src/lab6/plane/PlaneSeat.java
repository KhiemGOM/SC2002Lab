package lab6.plane;

public class PlaneSeat {
    private final int seatId;
    private boolean assigned;
    private int customerId;

    public PlaneSeat(int seat_id) {
        this.seatId = seat_id;
        this.assigned = false;
        this.customerId = -1;
    }

    public int getSeatID() {
        return seatId;
    }

    public int getCustomerID() {
        return customerId;
    }

    public boolean isOccupied() {
        return assigned;
    }

    public void assign(int cust_id) {
        assigned = true;
        customerId = cust_id;
    }

    public void unAssign() {
        assigned = false;
        customerId = -1;
    }
}

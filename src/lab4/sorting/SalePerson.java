package lab4.sorting;

public class SalePerson implements Comparable<SalePerson> {
    private final String firstName;
    private final String lastName;
    private final int totalSales;

    public SalePerson(String firstName, String lastName, int totalSales) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.totalSales = totalSales;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getTotalSales() {
        return totalSales;
    }

    @Override
    public String toString() {
        return lastName + ", " + firstName + " : " + totalSales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SalePerson)) {
            return false;
        }
        SalePerson other = (SalePerson) obj;
        return firstName.equals(other.firstName) && lastName.equals(other.lastName);
    }

    @Override
    public int compareTo(SalePerson other) {
        if (this.totalSales != other.totalSales) {
            return Integer.compare(this.totalSales, other.totalSales);
        }
        return other.lastName.compareTo(this.lastName);
    }
}

package lab4.sorting;

public class WeeklySales {
    public static void main(String[] args) {
        SalePerson[] staff = {
            new SalePerson("Amy", "Tan", 50),
            new SalePerson("Ben", "Lim", 70),
            new SalePerson("Cara", "Ang", 70),
            new SalePerson("Dan", "Ng", 40),
            new SalePerson("Eli", "Goh", 85)
        };

        Sorting.insertionSort(staff);

        System.out.println("Sales staff listed from most to least sales:");
        for (SalePerson s : staff) {
            System.out.println(s);
        }
    }
}

package adapter;

public class Main {

    public static void main(String[] args) {
        NewDateInterface date = new CalendarToNewDateAdapter();

        date.setDay(7);
        date.setMonth(11);
        date.setYear(2026);

        System.out.println("Date: " + date.getDay() + "/" + date.getMonth() + "/" + date.getYear());

        date.advanceDays(30);

        System.out.println("After advancing 30 days: " + date.getDay() + "/" + date.getMonth() + "/" + date.getYear());
    }
}

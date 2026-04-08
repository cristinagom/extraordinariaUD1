package model;

public class Fine {

    private int year;
    private int month;
    private int amount;

    public Fine(int year, int month, int amount) {
        this.year = year;
        this.month = month;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Fine{" +
                "year=" + year +
                ", month=" + month +
                ", amount=" + amount +
                '}';
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getAmount() {
        return amount;
    }
}

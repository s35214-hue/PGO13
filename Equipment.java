public abstract class Equipment implements Displayable {

    private String id;
    private String name;
    private double baseDailyPrice;
    private boolean available;

    public Equipment(String id, String name, double baseDailyPrice, boolean available) {
        this.id = id;
        this.name = name;
        this.baseDailyPrice = baseDailyPrice;
        this.available = available;
    }

    abstract double calculateDailyPrice();


}

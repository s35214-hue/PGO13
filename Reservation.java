public class Reservation implements DiscountPolicy {

    private String id;
    private String student;
    private Equipment equipment;
    private int days;
    private boolean status;

    public Reservation(String id, String student, Equipment equipment, int days, boolean status) {
        this.id = id;
        this.student = student;
        this.equipment = equipment;
        this.days = days;
        this.status = status;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public String getStudent() {
        return student;
    }

    public void setStudent(String student) {
        this.student = student;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public double applyDiscount(Student student, double price) {
        return 0;
    }

    public double calculateTotalCost(DiscountPolicy policy) {
        return 0;
    }
}

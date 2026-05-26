package entities;

public abstract class Service {

    protected String code;

    protected String name;

    protected String description;

    protected String date;

    protected String startHour;

    protected String endHour;

    protected int totalSlots;

    protected int availableSlots;

    protected double basePrice;

    protected String status;

    public Service(

            String code,

            String name,

            String description,

            String date,

            String startHour,

            String endHour,

            int totalSlots,

            double basePrice,

            String status

    ){

        this.code=code;

        this.name=name;

        this.description=description;

        this.date=date;

        this.startHour=startHour;

        this.endHour=endHour;

        this.totalSlots=totalSlots;

        availableSlots=
                totalSlots;

        this.basePrice=basePrice;

        this.status=status;

    }

    public abstract double calculatePrice();

    public abstract void showInfo();

    public String getCode(){
        return code;
    }

    public int getAvailableSlots(){
        return availableSlots;
    }

    public String getStatus(){
        return status;
    }

    public void reserve(
            int slots
    ){

        availableSlots-=slots;

    }

    public void restore(
            int slots
    ){

        availableSlots+=slots;

    }

}
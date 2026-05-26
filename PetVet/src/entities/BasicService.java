package entities;

public class BasicService
        extends Service{

    private int duration;

    private boolean certificate;

    public BasicService(

            String code,

            String name,

            String description,

            String date,

            String startHour,

            String endHour,

            int totalSlots,

            double basePrice,

            String status,

            int duration,

            boolean certificate

    ){

        super(

                code,

                name,

                description,

                date,

                startHour,

                endHour,

                totalSlots,

                basePrice,

                status

        );

        this.duration=
                duration;

        this.certificate=
                certificate;

    }

    @Override
    public double calculatePrice(){

        return basePrice;

    }

    @Override
    public void showInfo(){

        System.out.println(

                "\nServicio Basico"

                        +

                        "\nPrecio: "

                        +

                        calculatePrice()

        );

    }

}

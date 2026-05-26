package entities;

public class SpecializedService
        extends Service{

    private String specialty;

    private boolean exams;

    private double extra;

    public SpecializedService(

            String code,

            String name,

            String description,

            String date,

            String startHour,

            String endHour,

            int totalSlots,

            double basePrice,

            String status,

            String specialty,

            boolean exams,

            double extra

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

        this.specialty=
                specialty;

        this.exams=
                exams;

        this.extra=
                extra;

    }

    @Override
    public double calculatePrice(){

        return
                basePrice
                        +
                        extra;

    }

    @Override
    public void showInfo(){

        System.out.println(

                "\nEspecializado: "

                        +

                        "\nPrecio: "

                        +

                        calculatePrice()

        );

    }

}
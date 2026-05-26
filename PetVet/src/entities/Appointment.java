package entities;

public class Appointment {

    private String code;

    private Owner owner;

    private Service service;

    private int slots;

    private double total;

    private String status;

    public Appointment(

            String code,

            Owner owner,

            Service service,

            int slots

    ){

        this.code=
                code;

        this.owner=
                owner;

        this.service=
                service;

        this.slots=
                slots;

        total=

                service
                        .calculatePrice()

                        *

                        slots;

        status=
                "Confirmado";

    }

    public String getCode(){

        return code;

    }

    public int getSlots(){

        return slots;

    }

    public Service getService(){

        return service;

    }

    public void cancel(){

        status=
                "Cancelado";

    }

}
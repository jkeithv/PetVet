package services;

import entities.*;

import repositories.AppointmentRepository;

public class AppointmentServices {

    private AppointmentRepository repository =
            new AppointmentRepository();

    public void create(

            String code,

            Owner owner,

            Service service,

            int slots

    ){

        try{

            if(

                    repository
                            .find(
                                    code
                            )

                            !=null

            ){

                throw new Exception(
                        "Hay una cita programada"
                );

            }

            if(

                    slots<1
                            ||
                            slots>3

            ){

                throw new Exception(
                        "Solo de 1 a 3 cupos"
                );

            }

            if(

                    !service
                            .getStatus()
                            .equals(
                                    "Disponible"
                            )

            ){

                throw new Exception(
                        "Servicio No Disponible"                );

            }

            if(

                    slots
                            >

                            service
                                    .getAvailableSlots()

            ){

                throw new Exception(
                        "No hay cupos disponibles"
                );

            }

            Appointment appointment =

                    new Appointment(

                            code,

                            owner,

                            service,

                            slots

                    );

            repository
                    .create(
                            appointment
                    );

            service
                    .reserve(
                            slots
                    );

            System.out.println(
                    "Cita creada"
            );

        }

        catch(
                Exception e
        ){

            System.out.println(
                    "Error: "
                            +
                            e.getMessage()
            );

        }

    }

    public void cancel(
            String code
    ){

        try{

            Appointment appointment =

                    repository
                            .find(
                                    code
                            );

            if(
                    appointment
                            ==
                            null
            ){

                throw new Exception(
                        "La cita no ha sido encontrada"
                );

            }

            appointment
                    .cancel();

            appointment
                    .getService()
                    .restore(

                            appointment
                                    .getSlots()

                    );

            System.out.println(
                    "la cita fue cancelada"
            );

        }

        catch(
                Exception e
        ){

            System.out.println(
                    "Error: "
                            +
                            e.getMessage()
            );

        }

    }

    public void list(){

        repository
                .showAll();

    }

}
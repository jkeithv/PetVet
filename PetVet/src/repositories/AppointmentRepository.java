package repositories;

import entities.Appointment;

import java.util.ArrayList;

public class AppointmentRepository {

    private ArrayList<Appointment>
            list =
            new ArrayList<>();

    public void create(
            Appointment appointment
    ){

        list.add(
                appointment
        );

    }

    public Appointment find(
            String code
    ){

        for(
                Appointment a
                :
                list
        ){

            if(

                    a
                            .getCode()
                            .equals(
                                    code
                            )

            ){

                return a;

            }

        }

        return null;

    }

    public ArrayList<Appointment>
    getAll(){

        return list;

    }

    public void showAll(){

        list.forEach(
                System.out::println
        );

    }

}
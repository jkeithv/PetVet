package repositories;

import entities.Service;

import java.util.ArrayList;

public class ServiceRepository {

    private ArrayList<Service>
            list =
            new ArrayList<>();

    public void create(
            Service service
    ){

        list.add(
                service
        );

    }

    public Service find(
            String code
    ){

        for(
                Service s
                :
                list
        ){

            if(

                    s
                            .getCode()
                            .equals(
                                    code
                            )

            ){

                return s;

            }

        }

        return null;

    }

    public ArrayList<Service>
    getAll(){

        return list;

    }

    public void showAll(){

        for(
                Service s
                :
                list
        ){

            s.showInfo();

        }

    }

}

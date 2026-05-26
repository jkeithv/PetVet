package repositories;

import entities.Owner;

import java.util.ArrayList;

public class OwnerRepository {

    private ArrayList<Owner> list =
            new ArrayList<>();

    public void create(
            Owner owner
    ){

        list.add(
                owner
        );

    }

    public Owner findById(
            String id
    ){

        for(
                Owner o
                :
                list
        ){

            if(

                    o
                            .getId()
                            .equals(
                                    id
                            )

            ){

                return o;

            }

        }

        return null;

    }

    public ArrayList<Owner>
    getAll(){

        return list;

    }

    public void showAll(){

        list.forEach(
                System.out::println
        );

    }

}

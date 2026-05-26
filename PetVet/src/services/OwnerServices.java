package services;

import entities.Owner;

import repositories.OwnerRepository;

public class OwnerServices {

    private OwnerRepository repository =
            new OwnerRepository();

    public void register(
            Owner owner
    ){

        try{

            if(

                    repository
                            .findById(
                                    owner
                                            .getId()
                            )

                            !=null

            ){

                throw new Exception(
                        "El propietario ya existe"
                );

            }

            if(

                    !owner
                            .getEmail()
                            .contains(
                                    "@"
                            )

            ){

                throw new Exception(
                        "El correo debe contener @"
                );

            }

            repository
                    .create(
                            owner
                    );

            System.out.println(
                    "Propietario creado"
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

    public Owner find(
            String id
    ){

        return repository
                .findById(
                        id
                );

    }

    public void list(){

        if(
                repository
                        .getAll()
                        .isEmpty()
        ){

            System.out.println(
                    "No hay propietarios"
            );

            return;

        }

        repository
                .showAll();

    }

}
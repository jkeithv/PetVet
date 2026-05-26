package services;

import entities.Service;

import repositories.ServiceRepository;

public class ServiceServices {

    private ServiceRepository repository =
            new ServiceRepository();

    public void register(
            Service service
    ){

        try{

            if(

                    repository
                            .find(
                                    service
                                            .getCode()
                            )

                            !=null

            ){

                throw new Exception(
                        "El servicio ya existe"
                );

            }

            if(

                    service
                            .calculatePrice()

                            <=0

            ){

                throw new Exception(
                        "El precio debe ser mayor que 0"
                );

            }

            repository
                    .create(
                            service
                    );

            System.out.println(
                    "Servicio creado"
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

    public Service find(
            String code
    ){

        return repository
                .find(
                        code
                );

    }

    public void list(){

        repository
                .showAll();

    }

}
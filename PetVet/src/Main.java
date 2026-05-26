import entities.*;

import services.*;

import java.util.Scanner;

public class Main {

    static Scanner scanner =
            new Scanner(
                    System.in
            );

    static OwnerServices ownerServices =
            new OwnerServices();

    static ServiceServices serviceServices =
            new ServiceServices();

    static AppointmentServices appointmentServices =
            new AppointmentServices();

    public static void main(
            String[] args
    ){

        int option;

        do{

            System.out.println(
                    "\n===== SISTEMA PETVET ====="
            );

            System.out.println(
                    "1. Registrar dueño"
            );

            System.out.println(
                    "2. Listar dueños"
            );

            System.out.println(
                    "3. Crear servicio básico"
            );

            System.out.println(
                    "4. Crear servicio especializado"
            );

            System.out.println(
                    "5. Listar servicios"
            );

            System.out.println(
                    "6. Agendar cita"
            );

            System.out.println(
                    "7. Cancelar cita"
            );

            System.out.println(
                    "8. Listar citas"
            );

            System.out.println(
                    "0. Salir"
            );

            System.out.print(
                    "Seleccione una opción: "
            );

            option =
                    scanner.nextInt();

            scanner.nextLine();

            switch(option){

                case 1:

                    createOwner();

                    break;

                case 2:

                    ownerServices
                            .list();

                    break;

                case 3:

                    createBasicService();

                    break;

                case 4:

                    createSpecializedService();

                    break;

                case 5:

                    serviceServices
                            .list();

                    break;

                case 6:

                    createAppointment();

                    break;

                case 7:

                    cancelAppointment();

                    break;

                case 8:

                    appointmentServices
                            .list();

                    break;

                case 0:

                    System.out.println(
                            "Programa finalizado"
                    );

                    break;

                default:

                    System.out.println(
                            "Opción inválida"
                    );

            }

        }

        while(
                option!=0
        );

    }

    static void createOwner(){

        System.out.print(
                "Ingrese identificación: "
        );

        String id =
                scanner.nextLine();

        System.out.print(
                "Ingrese nombre: "
        );

        String name =
                scanner.nextLine();

        System.out.print(
                "Ingrese apellido: "
        );

        String lastname =
                scanner.nextLine();

        System.out.print(
                "Ingrese correo: "
        );

        String email =
                scanner.nextLine();

        System.out.print(
                "Ingrese teléfono: "
        );

        String phone =
                scanner.nextLine();

        System.out.print(
                "Ingrese dirección: "
        );

        String address =
                scanner.nextLine();

        System.out.print(
                "Ingrese nombre de la mascota: "
        );

        String petName =
                scanner.nextLine();

        System.out.print(
                "Ingrese especie: "
        );

        String species =
                scanner.nextLine();

        System.out.print(
                "Ingrese raza: "
        );

        String breed =
                scanner.nextLine();

        System.out.print(
                "Ingrese edad: "
        );

        int age =
                scanner.nextInt();

        scanner.nextLine();

        Pet pet =
                new Pet(
                        petName,
                        species,
                        breed,
                        age
                );

        Owner owner =
                new Owner(
                        id,
                        name,
                        lastname,
                        email,
                        phone,
                        address,
                        pet
                );

        ownerServices
                .register(
                        owner
                );

    }

    static void createBasicService(){

        System.out.print(
                "Código: "
        );

        String code =
                scanner.nextLine();

        System.out.print(
                "Nombre: "
        );

        String name =
                scanner.nextLine();

        System.out.print(
                "Descripción: "
        );

        String description =
                scanner.nextLine();

        System.out.print(
                "Fecha: "
        );

        String date =
                scanner.nextLine();

        System.out.print(
                "Hora inicio: "
        );

        String start =
                scanner.nextLine();

        System.out.print(
                "Hora fin: "
        );

        String end =
                scanner.nextLine();

        System.out.print(
                "Cantidad cupos: "
        );

        int slots =
                scanner.nextInt();

        System.out.print(
                "Precio: "
        );

        double price =
                scanner.nextDouble();

        System.out.print(
                "Duración: "
        );

        int duration =
                scanner.nextInt();

        System.out.print(
                "¿Incluye certificado? (1 Sí / 0 No): "
        );

        boolean certificate =
                scanner.nextInt()==1;

        scanner.nextLine();

        serviceServices.register(

                new BasicService(

                        code,

                        name,

                        description,

                        date,

                        start,

                        end,

                        slots,

                        price,

                        "Available",

                        duration,

                        certificate

                )

        );

    }

    static void createSpecializedService(){

        System.out.print(
                "Código: "
        );

        String code =
                scanner.nextLine();

        System.out.print(
                "Nombre: "
        );

        String name =
                scanner.nextLine();

        System.out.print(
                "Descripción: "
        );

        String description =
                scanner.nextLine();

        System.out.print(
                "Fecha: "
        );

        String date =
                scanner.nextLine();

        System.out.print(
                "Hora inicio: "
        );

        String start =
                scanner.nextLine();

        System.out.print(
                "Hora fin: "
        );

        String end =
                scanner.nextLine();

        System.out.print(
                "Cantidad cupos: "
        );

        int slots =
                scanner.nextInt();

        System.out.print(
                "Precio: "
        );

        double price =
                scanner.nextDouble();

        scanner.nextLine();

        System.out.print(
                "Especialidad: "
        );

        String specialty =
                scanner.nextLine();

        System.out.print(
                "¿Incluye exámenes? (1 Sí / 0 No): "
        );

        boolean exams =
                scanner.nextInt()==1;

        System.out.print(
                "Costo adicional: "
        );

        double extra =
                scanner.nextDouble();

        scanner.nextLine();

        serviceServices.register(

                new SpecializedService(

                        code,

                        name,

                        description,

                        date,

                        start,

                        end,

                        slots,

                        price,

                        "Available",

                        specialty,

                        exams,

                        extra

                )

        );

    }

    static void createAppointment(){

        System.out.print(
                "Código de cita: "
        );

        String code =
                scanner.nextLine();

        System.out.print(
                "Identificación dueño: "
        );

        String ownerId =
                scanner.nextLine();

        Owner owner =
                ownerServices
                        .find(
                                ownerId
                        );

        System.out.print(
                "Código servicio: "
        );

        String serviceCode =
                scanner.nextLine();

        Service service =
                serviceServices
                        .find(
                                serviceCode
                        );

        System.out.print(
                "Cantidad cupos: "
        );

        int slots =
                scanner.nextInt();

        scanner.nextLine();

        appointmentServices
                .create(
                        code,
                        owner,
                        service,
                        slots
                );

    }

    static void cancelAppointment(){

        System.out.print(
                "Ingrese código de cita: "
        );

        String code =
                scanner.nextLine();

        appointmentServices
                .cancel(
                        code
                );

    }

}
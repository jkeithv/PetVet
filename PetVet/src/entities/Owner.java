package entities;

public class Owner {

    private String id;

    private String name;

    private String lastname;

    private String email;

    private String phone;

    private String address;

    private Pet pet;

    public Owner(

            String id,

            String name,

            String lastname,

            String email,

            String phone,

            String address,

            Pet pet

    ){

        this.id=id;

        this.name=name;

        this.lastname=lastname;

        this.email=email;

        this.phone=phone;

        this.address=address;

        this.pet=pet;

    }

    public String getId(){
        return id;
    }

    public String getEmail(){
        return email;
    }

    public Pet getPet(){
        return pet;
    }

    @Override
    public String toString(){

        return

                "\nID: "
                        +id+

                        "\nNombre: "
                        +name+

                        "\nApellido: "
                        +lastname+

                        "\nEmail: "
                        +email+

                        pet;

    }

}
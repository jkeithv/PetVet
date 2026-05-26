package entities;

public class Pet {

    private String name;

    private String species;

    private String breed;

    private int age;

    public Pet(
            String name,
            String species,
            String breed,
            int age
    ){

        this.name=name;

        this.species=species;

        this.breed=breed;

        this.age=age;

    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    @Override
    public String toString(){

        return

                "\nMascotas: "
                        + name +

                        "\nEspecie: "
                        + species +

                        "\nRaza: "
                        + breed +

                        "\nEdad: "
                        + age;

    }

}
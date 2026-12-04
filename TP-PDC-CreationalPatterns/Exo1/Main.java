//Let's test it 

public class Main {

    public static void main(String[] args) {

        AnimalU catFactory = new CatU();
        AnimalU dogFactory = new DogU();

        Animal c1 = catFactory.instantitateAnimal();
        Animal c2 = catFactory.instantitateAnimal();

        Animal d1 = dogFactory.instantitateAnimal();
        Animal d2 = dogFactory.instantitateAnimal();

        System.out.println(c1 == c2);
        System.out.println(d1 == d2);
        System.out.println(c1 == d1);
    }
}
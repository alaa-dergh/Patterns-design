public class CatU extends AnimalU {

    @Override
    public Animal instantitateAnimal() {

        return Cat.getInstance();
    }
}
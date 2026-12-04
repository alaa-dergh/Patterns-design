public class DogU extends AnimalU {
    @Override
    public Animal instantitateAnimal(){
        return Dog.getInstance();
    }
}
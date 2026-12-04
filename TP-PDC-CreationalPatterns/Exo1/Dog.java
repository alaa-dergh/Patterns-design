public class Dog implements Animal {

    private static Dog instance;  //private variable
    private Dog(){}; //Private constructor

    public static synchronized Dog getInstance(){
        if (instance == null){
            instance = new Dog();
        }

        return instance;
    }

}
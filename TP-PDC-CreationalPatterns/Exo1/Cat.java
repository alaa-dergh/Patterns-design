public class Cat implements Animal {

    private static Cat instance;  //private variable
    private Cat(){}; //Private constructor

    public static synchronized Cat getInstance(){
        if (instance == null){
            instance = new Cat();
        }

        return instance;
    }

}
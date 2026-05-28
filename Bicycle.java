public class Bicycle extends Vehicle{
    int number;

    public Bicycle(String marka , int speed, int number){
        super(marka , speed);
        this.number = number;
    }

    public void showInfo(){
        System.out.println(marka+":   Velosipedin sebeti var  "  );
    }

}

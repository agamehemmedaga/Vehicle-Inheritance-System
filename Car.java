public class Car extends Vehicle{
    String model;
    String yanacaq;

    public Car (String marka , int speed , String model , String yanacaq){
        super(marka , speed);
        this.model = model;
        this.yanacaq = yanacaq;
    }

    public void  showInfo(){
        System.out.println(model+"   Bakiya daxil oldu:   " +"yanacaq:"+yanacaq);
    }


}

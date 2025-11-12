public class ch3_p28
{
    public static void main(String[] args) 
    {
    	Car_p28 car1 = new Car_p28();
    	car1.show();

    	Car_p28 car2 = new Car_p28(1234, 25.0);
    	car2.show();
    }
}

class Car_p28 {
    private int num;
    private double gas;

    public Car_p28() {
        num = 0;
        gas = 0.0;
        System.out.println("生產了車子");
    }

    public Car_p28(int n, double g) {
        this();          // 先呼叫無參數建構式
        num = n;
        gas = g;
        System.out.println("生產了車號為" + num + "，汽油量為" + gas + "的車子");
    }

    public void show() {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}





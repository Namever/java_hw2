public class ch3_p20
{
    public static void main(String[] args) 
    {
    	Car_p20 car1 = new Car_p20();
    	car1.num = 1234;
    	car1.gas = -10;   // 錯誤的汽油量示範

    	car1.show();
    }
}

class Car_p20 {
    int num;
    double gas;

    void show() {
        System.out.println("車號是" + this.num);
        System.out.println("汽油量是" + this.gas);
    }
}
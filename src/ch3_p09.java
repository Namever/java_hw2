public class ch3_p09
{
    public static void main(String[] args) 
    {
    	Car_p09 car1 = new Car_p09();
    	car1.num = 1234;
    	car1.gas = 20.5;

    }
}

class Car_p09
{
	int num;
	double gas;
	
	void show() {
		System.out.println("車號是" + num);    //System.out.println("車號是" + this.num);
    	System.out.println("汽油量是" + gas);  //System.out.println("汽油量是" + this.gas);  
	}
}
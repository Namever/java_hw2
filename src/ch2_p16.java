import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ch2_p16
{
    public static void main(String[] args) throws IOException
    {
    	System.out.println("請輸入 a 或 b");

    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	String str = br.readLine();
    	char letter = str.charAt(0);

    	switch (letter) {
    	    case 'a':
    	        System.out.println("輸入的是a");
    	        break;
    	    case 'b':
    	        System.out.println("輸入的是b");
    	        break;
    	    default:
    	        System.out.println("請輸入a或b");
    	        break;
    	}

    	System.out.println("結束處理");

    }
}
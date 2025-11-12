import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ch2_p47
{
    public static void main(String[] args) throws IOException
    {
    	System.out.println("請輸入5個人的分數");

    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	Integer[] test = new Integer[5];

    	// 依序讀入
    	for (int i = 0; i < test.length; i++) {
    	    String str = br.readLine();
    	    test[i] = Integer.parseInt(str);
    	}

    	// 由大到小排序
    	java.util.Arrays.sort(test, java.util.Collections.reverseOrder());

    	// 輸出名次
    	for (int i = 0; i < test.length; i++) {
    	    System.out.println("第" + (i + 1) + "名的分數是" + test[i] + "分");
    	}

    }
}
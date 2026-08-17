
import java.util.*;
class twist{
    public static void main(String args[])
    {
        Scanner Scan = new Scanner (System.in);
        int num1 = Scan.nextInt();
        int num2 = Scan.nextInt();

        String result = num1<num2?"true":"false";
        System.out.println(result);
    }

}
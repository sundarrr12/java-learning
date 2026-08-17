import java.util.Scanner;
class last{
    public static void main(String agrs[])
    {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if (num1==num2)
        {
            System.out.println("both are eqaul");
        }
        else {
            System.out.println("not equal");
        }
    }
}
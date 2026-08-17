import java.util.*;
class veg{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        int Salary = Scan.nextInt();
        int age = Scan.nextInt();

        if(Salary >=20000 || age<=25)
        {
            System.out.println("you take loan");
        }
        else{
            System.out.println("you dont take the loan");
        }
    }
}
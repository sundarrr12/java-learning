import java.util.*;

class song {
   public static void main(String args[])
   {
    int oddcount = 0;
    for(int i=1;i<=10;i=i+1)
{
    if(i%3 == 0){
        System.out.println("odd numbers:"+i);
    
    oddcount = oddcount+1;
    System.out.print(oddcount);
    }
}
   }

}
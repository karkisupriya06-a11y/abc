
/**
 * Write a description of class week062 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class week062
{
   public static void main(String[] args)
   {
       int[] arr={10,20,30,40,50};
       int sum=0;
       for(int i=0; i<arr.length; i++)
       {
           sum = sum + arr[i];
           
       }
       double average =(double)sum/arr.length;
       System.out.println("Average="+ average);
}
}
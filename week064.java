
/**
 * Write a description of class week064 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class week064
{
    public static void main(String[] args)
    {
        int[][] arr ={
            {1,2,3},
            {4,5,6}
        };
        System.out.println("These are the elements of 2D array");
        for(int i=0; i<=1; i++) {
            for(int j=0; j<=2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}
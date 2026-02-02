package Arrays;

public class jumbledWord {
    public static void main (String args[]){
        /*String[] jumbledWords= {"alpep", "argneo", "rgaeps"};
        System.out.println("Elements stored in this array are: ");
        for( String i : jumbledWords){
        System.out.println(i);*/
        /*int a[][]= {{1,2},{4,3}};
        for (int i=0; i<a.length; i++)
        {
            for (int j=0; j<a[i].length; j++)
                System.out.println(a[i][j]);*/
        /*String [][]jumbledWords = new String [][]{
                {"elapp", "apple"}, {"argneo","orange"},{"agrspe","grapes"}};
                System.out.println("Elements stored in array are:");
                for(int i=0;i<3;i++){
                    for(int j=0; j<2;j++){
                        System.out.println(jumbledWords[i][j]);
                    }
                }*/
        String [][] jumbledWords= new String[][]{{"elapp","apple"},{"argneo","orange"},{"agrspe","grapes"}};
        System.out.println("Fruits in the array are: ");
        for (String[]i:jumbledWords) {
            for (String j : i) {
                System.out.println(j);
            }
        }

        }
}

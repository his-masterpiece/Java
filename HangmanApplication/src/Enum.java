//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Enum {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        /*int i=0;
        for ( ; ;i++) {//int i = 1; i <= 5; i++
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("\ni = " + i);
        }
        */



class MangoVarieties{
    enum Mango{ Carrie(10), Fairchild(9), Haden(12);
    private int price;
    Mango(int p)
    { price = p;}
     int getPrice(){return price;}

    }

}
       // System.out.print(mango.values);
    }

}
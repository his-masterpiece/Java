//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MethodLocalInner {
    private String x = "MyOuterClass";
    void display()
    {
        final String z = "local variable";
        System.out.println(x);
        class Inner
        {
            public void print() {
                System.out.println("Outer x: " + x);
                System.out.println("Local variable z: "+ z);
            }
        }
        Inner obj = new Inner();
        obj.print();
        }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        MethodLocalInner m =  new MethodLocalInner();
        m.display();
        //System.out.printf("Hello and welcome!");
    }
}
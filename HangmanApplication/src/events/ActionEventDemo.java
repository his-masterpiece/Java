package events;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class ActionEventDemo extends JFrame implements ActionListener
{

    JButton click;
    JPanel panel;
    JLabel message;

    public ActionEventDemo()
    {
        super("Action Event Demo");
        click = new JButton("Click");
        panel = new JPanel();
        message = new JLabel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS ));

        add(panel);
        panel.add(click);
        panel.add(message);

        click.addActionListener(this);

        setSize(300, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /* Some code to be added */

    }

    public void actionPerformed(ActionEvent e)
    {
        message.setText("Welcome to Event Handling in Java");


    }

    public static void main(String[] args)
    {
        ActionEventDemo obj = new ActionEventDemo();
    }
}

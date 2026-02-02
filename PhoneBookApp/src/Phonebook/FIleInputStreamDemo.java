package Phonebook;

import java.io.FileInputStream;
import java.io.IOException;

public class FIleInputStreamDemo {
    public static void main(String[] args)
    {
        int i;
        char c;
        try (FileInputStream f = new FileInputStream("C:\\Users\\USER\\IdeaProjects\\PhoneBookApp\\src\\Phonebook\\Readme.txt"))
        {
            while ((i = f.read()) != -1)
            {
                c = (char) i;
                System.out.print(c);
            }
        }
        catch (IOException ex)
        {
            System.out.println(ex);
        }
    }

}

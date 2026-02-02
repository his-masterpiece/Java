

package Phonebook;
import java.io.*;

class FileReaderDemo {
    public static void main(String args[])
    {
        try (FileReader f = new FileReader("C:\\Users\\USER\\IdeaProjects\\PhoneBookApp\\src\\Phonebook\\Readme.txt"))
        {
            char[] a = new char[50];
            f.read(a);
            for (char c : a)
            {
                System.out.print(c);
            }
        }
        catch (IOException e)
        {
            System.out.println(e);
        }
    }
}


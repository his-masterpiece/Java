package inventory;
import java.sql.*;

public class CreateTrans
{
    public static void main(String arg[])
    {
        try
        {
            /*Initialize and load the Type 4 JDBC driver*/
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            /*Establish a connection with a data source*/
            try (Connection con = DriverManager.getConnection("jdbc:sqlserver://sqlserver01;databaseName=Library;user=user1;password=password#1234");)
            {
                /*Set the auto commit mode to false*/
                con.setAutoCommit(false);

                /*Create a transaction*/
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO publishers (pub_id, pub_name) VALUES (?, ?)");)
                {
                    /*Specify the value for the placeholders in the PreparedStatement object*/
                    ps.setString(1, "P006");
                    ps.setString(2, "Darwin Press");
                    int firstctr = ps.executeUpdate();
                    System.out.println("First Row Inserted but not committed");

                    /*Insert a row in the database table using the prepareStatement() method*/
                    try (PreparedStatement ps2 = con.prepareStatement("INSERT INTO publishers(pub_id, pub_name) VALUES (?, ?)");)
                    {
                        ps2.setString(1, "P007");
                        ps2.setString(2, "MainStream Publishing");
                        int secondctr = ps2.executeUpdate();
                        System.out.println("Second Row Inserted but not committed");

                        /*Commit a transaction*/
                        con.commit();
                        System.out.println("Transaction Committed, Please check table for data");

                    }
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error : " + e);
        }
    }
}


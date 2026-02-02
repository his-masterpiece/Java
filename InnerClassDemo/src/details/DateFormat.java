package details;

import java.util.Locale;

import java.util.*;

public class DateFormat {

    public class DateDemo {
        public static void main(String args[]){
            DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, new Locale(("de"),"DE"));
            String date = df.format(new Date());
            System.out.println(date);
        }
    }
}

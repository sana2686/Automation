package testngScripts;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class GetDateAndTime {

	public static void main(String[] args) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		System.out.println(d);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
		String dateAndtime = sdf.format(d);
		System.out.println(dateAndtime);

	}
	public String getdateAndtime(String pattern) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat(pattern);
		String dateAndtime = sdf.format(d);
		return dateAndtime ;

	}

}

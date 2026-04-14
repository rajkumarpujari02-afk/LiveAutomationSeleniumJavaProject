package temp;

import java.util.Date;

public class GenerateEmailDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date date=new Date();
		String samedate=date.toString();
		String origin=samedate.replaceAll(" ", "");
		String neworigin=origin.replaceAll("\\:", "");
		String Timestamp=neworigin+"gmail.com";
		System.out.println(neworigin);

	}

}

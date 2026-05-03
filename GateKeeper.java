import java.util.Scanner;
import java.util.regex.*;

public class GateKeeper {

public static void main(String[] args) {
 
	Scanner input = new Scanner(System.in);

	System.out.println("Enter Pharmacy License (e.g: PPB/RET/123456) ");
	String licenseInput = input.nextLine();
	verifyLicense(licenseInput); 

	System.out.println("\n Enter the medicine Batch number (e.g AB123456XY)       	  ");
	String batchInput = input.nextLine();
	verifyBatch(batchInput);

	System.out.println("\n Enter the Expiry date of the medicine in the 		 format 	 DD-MM-YYYY (e.g 01-01-2000)  ");
	String dateInput = input.nextLine();
        verifyDate(dateInput);
 
	input.close();

}
public static void verifyLicense(String License) {
 
	String licenseRegex = "^PPB/(RET|WHL)/\\d{4,6}$";
	Pattern pattern = Pattern.compile(licenseRegex);
	Matcher matcher = pattern.matcher(License);

	System.out.println("------Analyzing the license structure -----");
	if (matcher.find()){
		System.out.println("RESULT: Valid Pharmacy License.");
		}
	else{
		System.out.println("ALERT: Invalid License Format! ");
		}
}

public static void verifyBatch(String Batch) {
 
	String batchRegex = "^[A-Z]{2}\\d{6}[A-Z]{2}$" ;
	Pattern pattern = Pattern.compile(batchRegex);
	Matcher matcher = pattern.matcher(Batch);

	System.out.println("------Analyzing the batch structure -----");
	if (matcher.find()){
		System.out.println("RESULT: Valid Batch code.");
		}
	else{
		System.out.println("ALERT: Invalid Batch code! ");
		}
}

public static void verifyDate(String Date) {
 
	String dateRegex = "^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[012])-\\d{4}$" ;
	Pattern pattern = Pattern.compile(dateRegex);
	Matcher matcher = pattern.matcher(Date);

	System.out.println("------Analyzing the date structure -----");
	if (matcher.find()){
		System.out.println("RESULT: Valid Date structure.");
		}
	else{
		System.out.println("ALERT: Invalid Date Structure! ");
		}
}

}











 
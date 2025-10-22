package BasicDay1;

public class PrimitiveTypes {

	public static void main(String[] args) {
		
		  String message = "Hello Java Test Engineers";
		  System.out.println(message);
				
	      byte SalaryInPeanuts = 100;
	   	  System.out.println(SalaryInPeanuts);
				
	     boolean HappyIndex = false;
	   	 System.out.println(HappyIndex);
		
		String name = "ExecuteAutomation Ltd";
		String ownername = "Mariam";

		System.out.println(name.toUpperCase());
		System.out.println(name.toLowerCase());
		System.out.println(name.startsWith("Execute"));
		System.out.println(name.endsWith("Ltd"));

	    String result = name.concat(" ").concat(ownername);
		System.out.println(result);

		System.out.println(name.split(" ")[0]);

		System.out.println(name.replace("Ltd", "Pvt Ltd"));
		    

	//ConditionalStatements object calling
	ConditionalStatements.IfStatement(9);
	ConditionalStatements.SwitchStatement("+91");
}
}
	



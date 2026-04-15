package assingnment4;

public class PropertyDriver {
	 public static void main(String[] args) {

		// Creating object and adding properties
		ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");  
		
		Property p1 = new Property("Property -1", "Rockville",  3500.00, "Joe");
		Property p2 = new Property("Property-2",      "Gaithersburg", 2500.00, "Bob Jones");
 		Property p3 = new Property("Property-3",      "Germantown", 2100.00, "Jack");
		// Creating an array of Property objects to demonstrate array of object 
 		
 		Property[] propertyArray = new Property[3];
		propertyArray[0] = p1;
		propertyArray[1] = p2;
		propertyArray[2] = p3;
		
		// Adding each property from the array to the company 
		for (Property p : propertyArray) {
		    company.addProperty(p);
		}
		// displaying the objects and total rent
		System.out.println(company.toString());
		
		// coping an object for the deep copy 
		Property copiedProperty = new Property(propertyArray[0]); 
		
   
		// Demonstrating the deep copy
		System.out.println("============================================");
     	System.out.println("Copied Constructor");
     	System.out.println(copiedProperty); 
    }
}



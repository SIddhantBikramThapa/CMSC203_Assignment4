package assingnment4;

public class ManagementCompany {
	
	 public static final int MAX_PROPERTIES= 5;
	 
	    private String name;
	    private String taxId;
	    private Property[] properties;
	    private int propertyCount;
	    
	    // parameterized constructor
	    public ManagementCompany(String name, String taxId) {
	        this.name = name;
	        if(taxId== null||taxId== "") {
	        	this.taxId="-1, Error: Not Possible";
	        }
	        else {
	        this.taxId = taxId;
	        }
	        
	        this.properties = new Property[MAX_PROPERTIES];
	        this.propertyCount = 0;  
	    }
	    
	    // copy constructor
	    public ManagementCompany(ManagementCompany other) {
	        this.name = other.name;
	        this.taxId = other.taxId;
	        this.propertyCount =other.propertyCount;
	        this.properties= new Property[MAX_PROPERTIES];
	        
	        // deep copies all the properties
	        for (int i = 0; i < other.propertyCount; i++) {
	            
	            this.properties[i] = new Property(other.properties[i]);
	        }
	    }
	    // adds property to the array 
	    public int addProperty(Property p) {
	    	// first checks if there is null or not
	    	if (p == null)
	    		return -2;
	    	
	    	// then checks the either property count of is bigger and equal then the number of properties
	        if (propertyCount>= MAX_PROPERTIES) {
	        	// returning error 
	            return -1;
	        }
	        
	        // add a property and copying to the array
	        properties[propertyCount] = new Property(p); 
	        return propertyCount++;
	    }
	    
	    // to sum all the property rents
	    public double totalRent() {
	        double total = 0.0;
	        //at first it set the total to 0
	        for (int i = 0; i< propertyCount; i++) {
	        	
	        	// it adds each property rent,in each loop till the propertyCount times
	        	// and store it in total variable
	        	
	            total+= properties[i].getRentAmount();
	        }
	        // it returns the total sum of rent stored in total variable
	        
	        return total;
	    }
	    
	    public int getPropertyCount() {
	        return propertyCount;
	    }
	    
	    // displaying all the properties in the this class for output
	    @Override
	    public String toString() {
	    	// made and used set builder to append values to make accordingly the required output 
	    	StringBuilder result = new StringBuilder();
	        
	        result.append("Management Company: ").append(name) .append("\n");
	        result.append("Tax ID: ") .append(taxId).append("\n");
	        result.append("----------------------------------------\n");
	        result.append("Properties:\n");
	        
	        for (int i= 0; i < propertyCount; i++) {
	            result.append("  ") .append(i + 1). append(": ");
	            result.append(properties[i].toString() ).append("\n");
	        }
	           
	        result.append("====================================\n");
	        result.append(String.format("Total Rent: $%.2f%n" , totalRent()));
	 
	        return result.toString();
	    }

	    // Getter access private property objects for JUnit test 
	    public Property getProperty(int index) {
	    	return properties[index];
	    }

	    public String getName() { 
	    	return name; 
	    }

	    public String getTaxId() { 
	    	return taxId; 
	    }
}
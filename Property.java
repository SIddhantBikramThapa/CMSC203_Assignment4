package assingnment4;

public class Property {

	private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;
    
    // default constructor 
    public Property() {
        this.propertyName ="";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
    }
    
    // parameterized constructor
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        
        this.owner = owner;
        // to set the value of the 0 if negative if the user types negative rent
        if (rentAmount < 0) {
            this.rentAmount= 0.00  ;
        } else {
            this.rentAmount = rentAmount;
      }
    
    }
    
    // copy constructor
    public Property(Property other) {
        this.propertyName= other.propertyName;
        this.city = other.city;
        this.rentAmount =other.rentAmount;
        this.owner= other.owner;
    }
    
    // getters
    public String getPropertyName(){
    	return propertyName; 
    	}
    public String getCity() {
    	return city; 
    	}
    public double getRentAmount() { 
    	return rentAmount; 
    	}
    public String getOwner(){ 
    	return owner; 
    	}
    
    // setters
    public void setPropertyName(String propertyName) { 
    	this.propertyName= propertyName; 
    	}
    public void setCity(String city) { 
    	this.city = city; 
    	}
    public void setRentAmount(double rentAmount) {
    	// to prevent the negative rent value to be added in total rent amount
        if (rentAmount < 0) {
            this.rentAmount= 0.00;
        }
        else {
            this.rentAmount= rentAmount;
        }
    }
    public void setOwner(String owner) { 
    	this.owner= owner; 
    	}
    
    
    @Override
    public String toString() {
        return  propertyName + 
        		", " + 
        		city+ 
        		", Rent: $" + 
        		String.format("%.2f", rentAmount)+
              ", Owner: "+ owner;
    }
}

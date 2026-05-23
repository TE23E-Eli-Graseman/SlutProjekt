package projekt.se;

public class Publications {

    protected String Id; 
    protected String Title; 
    protected boolean isAvailable; 

    public Publications(String Id, String Title, boolean isAvailable) {
        this.Id = Id;    
        this.Title = Title; 
        this.isAvailable = isAvailable; 
    }

    public String getId() {
        return Id; 
    }

    public String gettile() {
        return Title; 
    }

    public boolean getisAvailable(){
        return isAvailable; 
    }


}

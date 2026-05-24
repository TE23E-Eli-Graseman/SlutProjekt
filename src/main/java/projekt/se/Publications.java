
//Eli Graseman - Basklass för böcker och tidningar
package projekt.se;

public class Publications {
    protected String id;
    protected String Title;
    protected boolean isAvailable;

    public Publications(String id, String title, boolean isAvailable) {
        this.id = id;
        this.Title = title;
        this.isAvailable = isAvailable;
    }

    public String getId() { 
        return id; 
    }
    public void setId(String id) { 
        this.id = id; 
    }

    public String getTitle() { 
        return Title; 
    }
    public void setTitle(String title) { 
        this.Title = title;
     }

    public boolean getIsAvailable() { 
        return isAvailable; 
    }
    public void setIsAvailable(boolean isAvailable) { 
        this.isAvailable = isAvailable; 
    }
}
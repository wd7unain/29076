package pkg29076.entit;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity() {}

    public Entity(int id, String createdDate, String updatedDate) {
        this.setId(id);
        this.setCreatedDate(createdDate);
        this.setUpdatedDate(updatedDate);
    }

    
    protected int digCount(String num) {
        return num == null ? 0 : num.length();
    }

    public int getId() {
        return this.id;
    }
    
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.err.println("ERROR: ID must be > 0");
        }
    }

    public String getCreatedDate() {
        return this.createdDate;
    }
    
    public void setCreatedDate(String createdDate) {
        if (createdDate != null && !createdDate.isEmpty()) {
            this.createdDate = createdDate;
        } else {
            System.err.println("ERROR: Date cannot be empty");
        }
    }

    public String getUpdatedDate() {
        return this.updatedDate;
    }
    
    public void setUpdatedDate(String updatedDate) {
        if (updatedDate != null && !updatedDate.isEmpty()) {
            this.updatedDate = updatedDate;
        } else {
            System.err.println("ERROR: Date cannot be empty");
        }
    }
}
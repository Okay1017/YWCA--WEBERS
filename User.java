package backend.src;

public class User {
    private int id;
    private String name;
    private String role;        // Citizen, Technician, Government, Ambassador
    private String contactInfo; // Email, phone, etc.

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
}

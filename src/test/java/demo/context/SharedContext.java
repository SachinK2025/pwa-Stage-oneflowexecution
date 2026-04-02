package demo.context;

public class SharedContext {
    private static SharedContext instance = null;
    private String createdLocationName;

    private String createdUserEmail;

    private String createdAccountName;

    private String createdAccountWebsite;

    private String createdContactEmail;

    private SharedContext() {}

    public static SharedContext getInstance() {
        if (instance == null) {
            instance = new SharedContext();
        }
        return instance;
    }

    public String getCreatedLocationName() {
        return createdLocationName;
    }

    public void setCreatedLocationName(String createdLocationName) {
        this.createdLocationName = createdLocationName;
    }

    public void setCreatedUserName(String userEmail) {
        this.createdUserEmail = userEmail;
    }

    public String getCreatedUserEmail() { return createdUserEmail; }

    public void setCreatedAccountName(String accountName) { this.createdAccountName = accountName; }

    public String getCreatedAccountName() { return createdAccountName; }

    public void setCreatedAccountWebsite(String accountWebsite) { this.createdAccountWebsite = accountWebsite; }

    public String getCreatedAccountWebsite() { return createdAccountWebsite; }

    public void setCreatedContactEmail(String contactEmail) { this.createdContactEmail = contactEmail; }

    public String getCreatedContactEmail() { return createdContactEmail; }
}

package CreationalPattern.SingletonPattern.Problem;

public class AppSettings {
    private String databaseUrl;
    private String apiKey;

    //Step 2 : Private constructor to prevent direct object creation
    public AppSettings(){
        //Read settings from a config file
        databaseUrl = "jdbc:mysql://localhost:3306/mydatabase";
        apiKey = "12345-ABCDE";
    }

    public String getDatabaseUrl(){
        return databaseUrl;
    }
    public String getApiKey(){
        return apiKey;
    }
}
package CreationalPattern.SingletonPattern.Solution;

import java.sql.SQLOutput;

public class WithSingletonPattern {
    public static void main(String[] args) throws CloneNotSupportedException {
        AppSettings appSettings = AppSettings.getInstance();
        AppSettings appSettings1 = AppSettings.getInstance();
        AppSettings appSettings2 = (AppSettings) AppSettings.getInstance().clone();
        System.out.println(appSettings.getApiKey());
        System.out.println(appSettings1.getApiKey());
        System.out.println(appSettings == appSettings1);
        System.out.println(appSettings == appSettings2);
    }
}

package CreationalPattern.SingletonPattern.Problem;

import CreationalPattern.SingletonPattern.Problem.AppSettings;

public class WithoutSingleTonPattern {
    public static void main(String[] args) {
        AppSettings appSetting = new AppSettings();
        AppSettings appSetting1  = new AppSettings();

        System.out.println(appSetting.getDatabaseUrl());
        System.out.println(appSetting1.getApiKey());

        System.out.println(appSetting == appSetting1);
    }
}

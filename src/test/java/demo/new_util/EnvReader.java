package demo.new_util;

import java.util.HashMap;
import java.util.Map;

public class EnvReader {

    private static final Map<String, String> variableErrorMessages = new HashMap<>();;

    static {
            System.out.println("Initializing environmental variables ...");
            initializeErrorMessages();
    }

    private static void initializeErrorMessages() {
        variableErrorMessages.put("LOCAL_APPLICATION_BASE_URL", "LOCAL_APPLICATION_BASE_URL not exported as environmental variable");
        variableErrorMessages.put("LOCAL_LOGIN_EMAIL", "LOCAL_LOGIN_EMAIL not exported as environmental variable");
        variableErrorMessages.put("LOCAL_LOGIN_PASSWORD", "LOCAL_LOGIN_PASSWORD not exported as environmental variable");
        variableErrorMessages.put("LOCAL_FULL_NAME", "LOCAL_FULL_NAME not exported as environmental variable");
        variableErrorMessages.put("LOCAL_JOB_TITLE", "LOCAL_JOB_TITLE not exported as environmental variable");
        variableErrorMessages.put("LOCAL_PHONE_NUMBER", "LOCAL_PHONE_NUMBER not exported as environmental variable");
        variableErrorMessages.put("LOCAL_TEAM_MEMBER_EMAIL", "LOCAL_TEAM_MEMBER_EMAIL not exported as environmental variable");
        variableErrorMessages.put("LOCAL_CONNECTION_STRING", "LOCAL_CONNECTION_STRING not exported as environmental variable");
        variableErrorMessages.put("LOCAL_TESTRAIL_URL", "LOCAL_TESTRAIL_URL not exported as environmental variable");
        variableErrorMessages.put("TENANT_USERNAME", "TENANT_USERNAME not exported as environmental variable");
        variableErrorMessages.put("TENANT_PASSWORD", "TENANT_PASSWORD not exported as environmental variable");
        variableErrorMessages.put("DIRECT_URL", "DIRECT_URL not exported as environmental variable");
        variableErrorMessages.put("PASSWORD", "PASSWORD not exported as environmental variable");
        variableErrorMessages.put("USERNAME", "USERNAME not exported as environmental variable");
        variableErrorMessages.put("INCORRECT_PASSWORD", "INCORRECT_PASSWORD not exported as environmental variable");
        variableErrorMessages.put("INCORRECT_USERNAME", "INCORRECT_USERNAME not exported as environmental variable");
        variableErrorMessages.put("USERNAME_FOR_TAX_BEACON", "USERNAME_FOR_TAX_BEACON not exported as environmental variable");
        variableErrorMessages.put("PASSWORD_FOR_TAX_BEACON", "PASSWORD_FOR_TAX_BEACON not exported as environmental variable");
        variableErrorMessages.put("USERNAME_FOR_TAX_BEACON_2", "USERNAME_FOR_TAX_BEACON_2 not exported as environmental variable");
        variableErrorMessages.put("PASSWORD_FOR_TAX_BEACON_2", "PASSWORD_FOR_TAX_BEACON_2 not exported as environmental variable");
        variableErrorMessages.put("DB_TYPE", "DB_TYPE not exported as environmental variable");
        variableErrorMessages.put("ORACLE_URL", "ORACLE_URL not exported as environmental variable");
        variableErrorMessages.put("ORACLE_USERNAME", "ORACLE_USERNAME not exported as environmental variable");
        variableErrorMessages.put("ORACLE_PASSWORD", "ORACLE_PASSWORD not exported as environmental variable");
        variableErrorMessages.put("ALREADY_EXISTED_EMAIL", "ALREADY_EXISTED_EMAIL not exported as environmental variable");
        variableErrorMessages.put("USERNAME_WITH_LIMITED_PERMISSIONS", "USERNAME_WITH_LIMITED_PERMISSIONS not exported as environmental variable");
        variableErrorMessages.put("PASSWORD_WITH_LIMITED_PERMISSIONS", "PASSWORD_WITH_LIMITED_PERMISSIONS not exported as environmental variable");

    }

    private static String getEnvVariable(String variableName) {
        String value = System.getenv(variableName);
        if (value != null) return value;
        else throw new RuntimeException(variableErrorMessages.get(variableName));
    }

    public static String getEnv(String variableName) {
        return getEnvVariable(variableName);
    }
}




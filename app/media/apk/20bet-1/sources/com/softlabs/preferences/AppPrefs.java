package com.softlabs.preferences;

import com.fredporciuncula.flow.preferences.Preference;
import com.softlabs.core.domain.enums.OddsFormatType;
import kotlin.Metadata;
/* compiled from: AppPrefs.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b4\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\r\bf\u0018\u0000 \u0094\u00012\u00020\u0001:\u0002\u0094\u0001J\n\u0010\u0087\u0001\u001a\u00030\u0088\u0001H&J\n\u0010\u0089\u0001\u001a\u00030\u0088\u0001H&J\n\u0010\u008a\u0001\u001a\u00030\u0088\u0001H&J\n\u0010\u008b\u0001\u001a\u00030\u0088\u0001H&J\u001b\u0010\u008c\u0001\u001a\u00020\u00112\u0007\u0010\u008d\u0001\u001a\u00020\u00042\u0007\u0010\u008e\u0001\u001a\u00020\u0011H&J\u001c\u0010\u008f\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u00042\u0007\u0010\u0091\u0001\u001a\u00020\u0001H&J\u001c\u0010\u0092\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u00042\u0007\u0010\u0091\u0001\u001a\u00020\u0001H&J\u001c\u0010\u0093\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00042\u0007\u0010\u008e\u0001\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0006R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0006R\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0006R\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0006R\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0006R\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0006R\u001a\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0006R\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0006R\u001a\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0006R\u001a\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0006R\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0006R\u0018\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0006R\u0018\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0006R\u0018\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0006R\u0018\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0006R\u0018\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0006R\u0018\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0006R\u0018\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0006R\u0018\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0006R\u0018\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0006R\u0018\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u0006R\u0018\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0006R\u0018\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0006R\u0018\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0006R\u0018\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0006R\u0018\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0006R\u0018\u0010T\u001a\b\u0012\u0004\u0012\u00020.0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0006R\u0018\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0006R\u0018\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0006R\u0018\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0006R\u0018\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u0006R\u0018\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010\u0006R\u001a\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u0006R\u0018\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0006R\u0018\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\u0006R\u0018\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0006R\u0018\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u0006R\u0018\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0006R\u0018\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u0006R\u0018\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0006R\u0018\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0006R\u0018\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0006R\u0018\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0006R\u0018\u0010w\u001a\b\u0012\u0004\u0012\u00020.0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010\u0006R\u0018\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u0006R\u0018\u0010{\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u0006R\u0018\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u0006R\u0019\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0006R\u001a\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0006R\u001a\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0006R\u001a\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0006¨\u0006\u0095\u0001"}, d2 = {"Lcom/softlabs/preferences/AppPrefs;", "", "appsFlyerBTag", "Lcom/fredporciuncula/flow/preferences/Preference;", "", "getAppsFlyerBTag", "()Lcom/fredporciuncula/flow/preferences/Preference;", "appsFlyerBid", "getAppsFlyerBid", "appsFlyerLPid", "getAppsFlyerLPid", "appsFlyerPid", "getAppsFlyerPid", "authType", "", "getAuthType", "createPasswordAlreadyBeenShown", "", "getCreatePasswordAlreadyBeenShown", "email", "getEmail", "environment", "getEnvironment", "gaid", "getGaid", "isActiveFastBet", "isActiveNotification", "isFirstInput", "isNeedShowGamblingSnack", "isNeedToSelectLiveTab", "isSoundActive", "isSystemKeyboardEnabled", "loginPhone", "getLoginPhone", "loginPrefix", "getLoginPrefix", "loginType", "getLoginType", "oddsFormat", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "getOddsFormat", "password", "getPassword", "pendingDeepLink", "getPendingDeepLink", "pinTimeInBackground", "", "getPinTimeInBackground", "privateKey", "getPrivateKey", "publicKey", "getPublicKey", "recoveryEmail", "getRecoveryEmail", "recoveryPhone", "getRecoveryPhone", "regCity", "getRegCity", "regDay", "getRegDay", "regEmail", "getRegEmail", "regGender", "getRegGender", "regIban", "getRegIban", "regMonth", "getRegMonth", "regName", "getRegName", "regPersonalCode", "getRegPersonalCode", "regPersonalCodeLatvia", "getRegPersonalCodeLatvia", "regPersonalCodeTony", "getRegPersonalCodeTony", "regPhone", "getRegPhone", "regPostcode", "getRegPostcode", "regPromotions", "getRegPromotions", "regProvince", "getRegProvince", "regSavedTime", "getRegSavedTime", "regSelectedBonus", "getRegSelectedBonus", "regStreet", "getRegStreet", "regSurname", "getRegSurname", "regYear", "getRegYear", "savedLanguage", "getSavedLanguage", "secretPasswordBiometric", "getSecretPasswordBiometric", "userBalanceWithBonusBalance", "", "getUserBalanceWithBonusBalance", "userCityField", "getUserCityField", "userCountry", "getUserCountry", "userCountryField", "getUserCountryField", "userCurrencyCode", "getUserCurrencyCode", "userCurrencyField", "getUserCurrencyField", "userDayField", "getUserDayField", "userEmailField", "getUserEmailField", "userFirstNameField", "getUserFirstNameField", "userHasPassword", "getUserHasPassword", "userId", "getUserId", "userLastNameField", "getUserLastNameField", "userMonthField", "getUserMonthField", "userPersonalCodeField", "getUserPersonalCodeField", "userPostCodeField", "getUserPostCodeField", "userStreetField", "getUserStreetField", "userToken", "getUserToken", "userYearField", "getUserYearField", "clear", "", "clearCredentials", "clearRegistrationCache", "clearUserFieldsCache", "isFeatureEnabled", "key", "defaultValue", "saveRegField", "id", "data", "saveUserInfoField", "setFeatureEnabled", "Companion", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AppPrefs {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String ODDS_FORMAT_TYPE = "oddsFormatType";
    public static final String PENDING_DEEP_LINK = "pendingDeepLink";
    public static final String PREF_APPS_FLYER_GAID = "gaid";
    public static final String PREF_AUTH_TYPE = "authType";
    public static final String PREF_DAY = "day";
    public static final String PREF_EMAIL = "email";
    public static final String PREF_ENVIRONMENT = "environment";
    public static final String PREF_FAST_BET = "fast bet";
    public static final String PREF_FIRST_INPUT = "first input";
    public static final String PREF_GAMBLING_SNACK = "gambling snack";
    public static final String PREF_LIVE_VIDEO_TAB = "live video tab";
    public static final String PREF_LOGIN_TYPE = "login type";
    public static final String PREF_MONTH = "month";
    public static final String PREF_NOTIFICATION = "notification";
    public static final String PREF_PASSWORD = "password";
    public static final String PREF_PHONE = "login phone";
    public static final String PREF_PIN_TIME_IN_BACKGROUND = "pinTimeInBackground";
    public static final String PREF_PREFIX = "login prefix";
    public static final String PREF_PRIVATE_KEY = "pairSeed";
    public static final String PREF_PUBLIC_KEY = "publicKey";
    public static final String PREF_RECOVERY_EMAIL = "recovery email";
    public static final String PREF_RECOVERY_PHONE = "recovery phone";
    public static final String PREF_SAVED_LANGUAGE = "saved language";
    public static final String PREF_SAVED_TIME = "saved time";
    public static final String PREF_SECRET_PASSWORD_KEY = "secretPassword";
    public static final String PREF_SOUND_CHECK = "sound check";
    public static final String PREF_SYS_KEYBOARD = "sys keyboard";
    public static final String PREF_TOKEN = "token";
    public static final String PREF_USER_BALANCE_WITH_BONUS_BALANCE = "userBalanceWithBonusBalance";
    public static final String PREF_USER_COUNTRY = "userCountry";
    public static final String PREF_USER_CURRENCY_CODE = "userCurrencyCode";
    public static final String PREF_USER_HAS_PASSWORD = "userHasPassword";
    public static final String PREF_USER_ID = "userId";
    public static final String PREF_YEAR = "year";
    public static final String SHOW_CREATE_PASSWORD = "showCreatePassword";

    void clear();

    void clearCredentials();

    void clearRegistrationCache();

    void clearUserFieldsCache();

    Preference<String> getAppsFlyerBTag();

    Preference<String> getAppsFlyerBid();

    Preference<String> getAppsFlyerLPid();

    Preference<String> getAppsFlyerPid();

    Preference<Integer> getAuthType();

    Preference<Boolean> getCreatePasswordAlreadyBeenShown();

    Preference<String> getEmail();

    Preference<String> getEnvironment();

    Preference<String> getGaid();

    Preference<String> getLoginPhone();

    Preference<String> getLoginPrefix();

    Preference<Integer> getLoginType();

    Preference<OddsFormatType> getOddsFormat();

    Preference<String> getPassword();

    Preference<String> getPendingDeepLink();

    Preference<Long> getPinTimeInBackground();

    Preference<String> getPrivateKey();

    Preference<String> getPublicKey();

    Preference<String> getRecoveryEmail();

    Preference<String> getRecoveryPhone();

    Preference<String> getRegCity();

    Preference<Integer> getRegDay();

    Preference<String> getRegEmail();

    Preference<Integer> getRegGender();

    Preference<String> getRegIban();

    Preference<Integer> getRegMonth();

    Preference<String> getRegName();

    Preference<String> getRegPersonalCode();

    Preference<String> getRegPersonalCodeLatvia();

    Preference<String> getRegPersonalCodeTony();

    Preference<String> getRegPhone();

    Preference<String> getRegPostcode();

    Preference<Boolean> getRegPromotions();

    Preference<String> getRegProvince();

    Preference<Long> getRegSavedTime();

    Preference<Integer> getRegSelectedBonus();

    Preference<String> getRegStreet();

    Preference<String> getRegSurname();

    Preference<Integer> getRegYear();

    Preference<String> getSavedLanguage();

    Preference<String> getSecretPasswordBiometric();

    Preference<Float> getUserBalanceWithBonusBalance();

    Preference<String> getUserCityField();

    Preference<String> getUserCountry();

    Preference<String> getUserCountryField();

    Preference<String> getUserCurrencyCode();

    Preference<String> getUserCurrencyField();

    Preference<Integer> getUserDayField();

    Preference<String> getUserEmailField();

    Preference<String> getUserFirstNameField();

    Preference<Boolean> getUserHasPassword();

    Preference<Long> getUserId();

    Preference<String> getUserLastNameField();

    Preference<Integer> getUserMonthField();

    Preference<String> getUserPersonalCodeField();

    Preference<String> getUserPostCodeField();

    Preference<String> getUserStreetField();

    Preference<String> getUserToken();

    Preference<Integer> getUserYearField();

    Preference<Boolean> isActiveFastBet();

    Preference<Boolean> isActiveNotification();

    boolean isFeatureEnabled(String str, boolean z);

    Preference<Boolean> isFirstInput();

    Preference<Boolean> isNeedShowGamblingSnack();

    Preference<Boolean> isNeedToSelectLiveTab();

    Preference<Boolean> isSoundActive();

    Preference<Boolean> isSystemKeyboardEnabled();

    void saveRegField(String str, Object obj);

    void saveUserInfoField(String str, Object obj);

    void setFeatureEnabled(String str, boolean z);

    /* compiled from: AppPrefs.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/softlabs/preferences/AppPrefs$Companion;", "", "()V", "ODDS_FORMAT_TYPE", "", "PENDING_DEEP_LINK", "PREF_APPS_FLYER_GAID", "PREF_AUTH_TYPE", "PREF_DAY", "PREF_EMAIL", "PREF_ENVIRONMENT", "PREF_FAST_BET", "PREF_FIRST_INPUT", "PREF_GAMBLING_SNACK", "PREF_LIVE_VIDEO_TAB", "PREF_LOGIN_TYPE", "PREF_MONTH", "PREF_NOTIFICATION", "PREF_PASSWORD", "PREF_PHONE", "PREF_PIN_TIME_IN_BACKGROUND", "PREF_PREFIX", "PREF_PRIVATE_KEY", "PREF_PUBLIC_KEY", "PREF_RECOVERY_EMAIL", "PREF_RECOVERY_PHONE", "PREF_SAVED_LANGUAGE", "PREF_SAVED_TIME", "PREF_SECRET_PASSWORD_KEY", "PREF_SOUND_CHECK", "PREF_SYS_KEYBOARD", "PREF_TOKEN", "PREF_USER_BALANCE_WITH_BONUS_BALANCE", "PREF_USER_COUNTRY", "PREF_USER_CURRENCY_CODE", "PREF_USER_HAS_PASSWORD", "PREF_USER_ID", "PREF_YEAR", "SHOW_CREATE_PASSWORD", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ODDS_FORMAT_TYPE = "oddsFormatType";
        public static final String PENDING_DEEP_LINK = "pendingDeepLink";
        public static final String PREF_APPS_FLYER_GAID = "gaid";
        public static final String PREF_AUTH_TYPE = "authType";
        public static final String PREF_DAY = "day";
        public static final String PREF_EMAIL = "email";
        public static final String PREF_ENVIRONMENT = "environment";
        public static final String PREF_FAST_BET = "fast bet";
        public static final String PREF_FIRST_INPUT = "first input";
        public static final String PREF_GAMBLING_SNACK = "gambling snack";
        public static final String PREF_LIVE_VIDEO_TAB = "live video tab";
        public static final String PREF_LOGIN_TYPE = "login type";
        public static final String PREF_MONTH = "month";
        public static final String PREF_NOTIFICATION = "notification";
        public static final String PREF_PASSWORD = "password";
        public static final String PREF_PHONE = "login phone";
        public static final String PREF_PIN_TIME_IN_BACKGROUND = "pinTimeInBackground";
        public static final String PREF_PREFIX = "login prefix";
        public static final String PREF_PRIVATE_KEY = "pairSeed";
        public static final String PREF_PUBLIC_KEY = "publicKey";
        public static final String PREF_RECOVERY_EMAIL = "recovery email";
        public static final String PREF_RECOVERY_PHONE = "recovery phone";
        public static final String PREF_SAVED_LANGUAGE = "saved language";
        public static final String PREF_SAVED_TIME = "saved time";
        public static final String PREF_SECRET_PASSWORD_KEY = "secretPassword";
        public static final String PREF_SOUND_CHECK = "sound check";
        public static final String PREF_SYS_KEYBOARD = "sys keyboard";
        public static final String PREF_TOKEN = "token";
        public static final String PREF_USER_BALANCE_WITH_BONUS_BALANCE = "userBalanceWithBonusBalance";
        public static final String PREF_USER_COUNTRY = "userCountry";
        public static final String PREF_USER_CURRENCY_CODE = "userCurrencyCode";
        public static final String PREF_USER_HAS_PASSWORD = "userHasPassword";
        public static final String PREF_USER_ID = "userId";
        public static final String PREF_YEAR = "year";
        public static final String SHOW_CREATE_PASSWORD = "showCreatePassword";

        private Companion() {
        }
    }
}

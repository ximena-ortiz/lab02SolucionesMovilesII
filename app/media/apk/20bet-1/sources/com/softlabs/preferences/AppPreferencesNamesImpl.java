package com.softlabs.preferences;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppPrefs.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/softlabs/preferences/AppPreferencesNamesImpl;", "Lcom/softlabs/preferences/AppPreferencesNames;", "defaultPrefsName", "", "registrationPrefsName", "userInfoPrefsName", "featurePrefsName", "credentialsPrefsName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCredentialsPrefsName", "()Ljava/lang/String;", "getDefaultPrefsName", "getFeaturePrefsName", "getRegistrationPrefsName", "getUserInfoPrefsName", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AppPreferencesNamesImpl implements AppPreferencesNames {
    private final String credentialsPrefsName;
    private final String defaultPrefsName;
    private final String featurePrefsName;
    private final String registrationPrefsName;
    private final String userInfoPrefsName;

    public AppPreferencesNamesImpl() {
        this(null, null, null, null, null, 31, null);
    }

    public AppPreferencesNamesImpl(String defaultPrefsName, String registrationPrefsName, String userInfoPrefsName, String featurePrefsName, String credentialsPrefsName) {
        Intrinsics.checkNotNullParameter(defaultPrefsName, "defaultPrefsName");
        Intrinsics.checkNotNullParameter(registrationPrefsName, "registrationPrefsName");
        Intrinsics.checkNotNullParameter(userInfoPrefsName, "userInfoPrefsName");
        Intrinsics.checkNotNullParameter(featurePrefsName, "featurePrefsName");
        Intrinsics.checkNotNullParameter(credentialsPrefsName, "credentialsPrefsName");
        this.defaultPrefsName = defaultPrefsName;
        this.registrationPrefsName = registrationPrefsName;
        this.userInfoPrefsName = userInfoPrefsName;
        this.featurePrefsName = featurePrefsName;
        this.credentialsPrefsName = credentialsPrefsName;
    }

    public /* synthetic */ AppPreferencesNamesImpl(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "default" : str, (i & 2) != 0 ? "registration" : str2, (i & 4) != 0 ? "userInfo" : str3, (i & 8) != 0 ? "feature" : str4, (i & 16) != 0 ? "credentials" : str5);
    }

    @Override // com.softlabs.preferences.AppPreferencesNames
    public String getDefaultPrefsName() {
        return this.defaultPrefsName;
    }

    @Override // com.softlabs.preferences.AppPreferencesNames
    public String getRegistrationPrefsName() {
        return this.registrationPrefsName;
    }

    @Override // com.softlabs.preferences.AppPreferencesNames
    public String getUserInfoPrefsName() {
        return this.userInfoPrefsName;
    }

    @Override // com.softlabs.preferences.AppPreferencesNames
    public String getFeaturePrefsName() {
        return this.featurePrefsName;
    }

    @Override // com.softlabs.preferences.AppPreferencesNames
    public String getCredentialsPrefsName() {
        return this.credentialsPrefsName;
    }
}

package com.softlabs.core.data.models;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppLanguage.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/softlabs/core/data/models/ApplicationLanguageData;", "Ljava/io/Serializable;", "lang", "", "url", "localeData", "Lcom/softlabs/core/data/models/ApplicationLocaleData;", "flagResPath", "selfName", "fullLang", "(Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/core/data/models/ApplicationLocaleData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFlagResPath", "()Ljava/lang/String;", "getFullLang", "getLang", "getLocaleData", "()Lcom/softlabs/core/data/models/ApplicationLocaleData;", "getSelfName", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApplicationLanguageData implements Serializable {
    private final String flagResPath;
    private final String fullLang;
    private final String lang;
    private final ApplicationLocaleData localeData;
    private final String selfName;
    private final String url;

    public static /* synthetic */ ApplicationLanguageData copy$default(ApplicationLanguageData applicationLanguageData, String str, String str2, ApplicationLocaleData applicationLocaleData, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationLanguageData.lang;
        }
        if ((i & 2) != 0) {
            str2 = applicationLanguageData.url;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            applicationLocaleData = applicationLanguageData.localeData;
        }
        ApplicationLocaleData applicationLocaleData2 = applicationLocaleData;
        if ((i & 8) != 0) {
            str3 = applicationLanguageData.flagResPath;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = applicationLanguageData.selfName;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = applicationLanguageData.fullLang;
        }
        return applicationLanguageData.copy(str, str6, applicationLocaleData2, str7, str8, str5);
    }

    public final String component1() {
        return this.lang;
    }

    public final String component2() {
        return this.url;
    }

    public final ApplicationLocaleData component3() {
        return this.localeData;
    }

    public final String component4() {
        return this.flagResPath;
    }

    public final String component5() {
        return this.selfName;
    }

    public final String component6() {
        return this.fullLang;
    }

    public final ApplicationLanguageData copy(String lang, String url, ApplicationLocaleData localeData, String str, String selfName, String fullLang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localeData, "localeData");
        Intrinsics.checkNotNullParameter(selfName, "selfName");
        Intrinsics.checkNotNullParameter(fullLang, "fullLang");
        return new ApplicationLanguageData(lang, url, localeData, str, selfName, fullLang);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApplicationLanguageData) {
            ApplicationLanguageData applicationLanguageData = (ApplicationLanguageData) obj;
            return Intrinsics.areEqual(this.lang, applicationLanguageData.lang) && Intrinsics.areEqual(this.url, applicationLanguageData.url) && Intrinsics.areEqual(this.localeData, applicationLanguageData.localeData) && Intrinsics.areEqual(this.flagResPath, applicationLanguageData.flagResPath) && Intrinsics.areEqual(this.selfName, applicationLanguageData.selfName) && Intrinsics.areEqual(this.fullLang, applicationLanguageData.fullLang);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.lang.hashCode() * 31) + this.url.hashCode()) * 31) + this.localeData.hashCode()) * 31;
        String str = this.flagResPath;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.selfName.hashCode()) * 31) + this.fullLang.hashCode();
    }

    public String toString() {
        String str = this.lang;
        String str2 = this.url;
        ApplicationLocaleData applicationLocaleData = this.localeData;
        String str3 = this.flagResPath;
        String str4 = this.selfName;
        String str5 = this.fullLang;
        return "ApplicationLanguageData(lang=" + str + ", url=" + str2 + ", localeData=" + applicationLocaleData + ", flagResPath=" + str3 + ", selfName=" + str4 + ", fullLang=" + str5 + ")";
    }

    public ApplicationLanguageData(String lang, String url, ApplicationLocaleData localeData, String str, String selfName, String fullLang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localeData, "localeData");
        Intrinsics.checkNotNullParameter(selfName, "selfName");
        Intrinsics.checkNotNullParameter(fullLang, "fullLang");
        this.lang = lang;
        this.url = url;
        this.localeData = localeData;
        this.flagResPath = str;
        this.selfName = selfName;
        this.fullLang = fullLang;
    }

    public /* synthetic */ ApplicationLanguageData(String str, String str2, ApplicationLocaleData applicationLocaleData, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, applicationLocaleData, (i & 8) != 0 ? null : str3, str4, str5);
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ApplicationLocaleData getLocaleData() {
        return this.localeData;
    }

    public final String getFlagResPath() {
        return this.flagResPath;
    }

    public final String getSelfName() {
        return this.selfName;
    }

    public final String getFullLang() {
        return this.fullLang;
    }
}

package com.softlabs.core.data.models;

import io.sentry.protocol.Device;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppLanguage.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/softlabs/core/data/models/ApplicationLocaleData;", "Ljava/io/Serializable;", Device.JsonKeys.LOCALE, "", "country", "alternativeIso", "fullLocale", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlternativeIso", "()Ljava/lang/String;", "getCountry", "getFullLocale", "getLocale", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApplicationLocaleData implements Serializable {
    private final String alternativeIso;
    private final String country;
    private final String fullLocale;
    private final String locale;

    public static /* synthetic */ ApplicationLocaleData copy$default(ApplicationLocaleData applicationLocaleData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationLocaleData.locale;
        }
        if ((i & 2) != 0) {
            str2 = applicationLocaleData.country;
        }
        if ((i & 4) != 0) {
            str3 = applicationLocaleData.alternativeIso;
        }
        if ((i & 8) != 0) {
            str4 = applicationLocaleData.fullLocale;
        }
        return applicationLocaleData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.locale;
    }

    public final String component2() {
        return this.country;
    }

    public final String component3() {
        return this.alternativeIso;
    }

    public final String component4() {
        return this.fullLocale;
    }

    public final ApplicationLocaleData copy(String locale, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new ApplicationLocaleData(locale, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApplicationLocaleData) {
            ApplicationLocaleData applicationLocaleData = (ApplicationLocaleData) obj;
            return Intrinsics.areEqual(this.locale, applicationLocaleData.locale) && Intrinsics.areEqual(this.country, applicationLocaleData.country) && Intrinsics.areEqual(this.alternativeIso, applicationLocaleData.alternativeIso) && Intrinsics.areEqual(this.fullLocale, applicationLocaleData.fullLocale);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.locale.hashCode() * 31;
        String str = this.country;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.alternativeIso;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullLocale;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.country;
        String str3 = this.alternativeIso;
        String str4 = this.fullLocale;
        return "ApplicationLocaleData(locale=" + str + ", country=" + str2 + ", alternativeIso=" + str3 + ", fullLocale=" + str4 + ")";
    }

    public ApplicationLocaleData(String locale, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.locale = locale;
        this.country = str;
        this.alternativeIso = str2;
        this.fullLocale = str3;
    }

    public /* synthetic */ ApplicationLocaleData(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getAlternativeIso() {
        return this.alternativeIso;
    }

    public final String getFullLocale() {
        return this.fullLocale;
    }
}

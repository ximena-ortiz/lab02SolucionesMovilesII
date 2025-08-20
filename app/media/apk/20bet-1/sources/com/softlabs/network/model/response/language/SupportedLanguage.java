package com.softlabs.network.model.response.language;

import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SupportedLanguage.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/response/language/SupportedLanguage;", "", "iso", "", "url", Device.JsonKeys.LOCALE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIso", "()Ljava/lang/String;", "getLocale", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SupportedLanguage {
    private final String iso;
    private final String locale;
    private final String url;

    public SupportedLanguage() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SupportedLanguage copy$default(SupportedLanguage supportedLanguage, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = supportedLanguage.iso;
        }
        if ((i & 2) != 0) {
            str2 = supportedLanguage.url;
        }
        if ((i & 4) != 0) {
            str3 = supportedLanguage.locale;
        }
        return supportedLanguage.copy(str, str2, str3);
    }

    public final String component1() {
        return this.iso;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.locale;
    }

    public final SupportedLanguage copy(String iso, String url, String locale) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new SupportedLanguage(iso, url, locale);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SupportedLanguage) {
            SupportedLanguage supportedLanguage = (SupportedLanguage) obj;
            return Intrinsics.areEqual(this.iso, supportedLanguage.iso) && Intrinsics.areEqual(this.url, supportedLanguage.url) && Intrinsics.areEqual(this.locale, supportedLanguage.locale);
        }
        return false;
    }

    public int hashCode() {
        return (((this.iso.hashCode() * 31) + this.url.hashCode()) * 31) + this.locale.hashCode();
    }

    public String toString() {
        String str = this.iso;
        String str2 = this.url;
        String str3 = this.locale;
        return "SupportedLanguage(iso=" + str + ", url=" + str2 + ", locale=" + str3 + ")";
    }

    public SupportedLanguage(String iso, String url, String locale) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.iso = iso;
        this.url = url;
        this.locale = locale;
    }

    public /* synthetic */ SupportedLanguage(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public final String getIso() {
        return this.iso;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getLocale() {
        return this.locale;
    }
}

package com.softlabs.database.entities;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationIpDataEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006&"}, d2 = {"Lcom/softlabs/database/entities/RegistrationIpData;", "", "id", "", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "countryName", "countryPhoneCode", "currency", "isBlockedCasino", "", "countryCodeIso3", "countryOrProvinceBlocked", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "getCountryCode", "()Ljava/lang/String;", "getCountryCodeIso3", "getCountryName", "getCountryOrProvinceBlocked", "()Z", "getCountryPhoneCode", "getCurrency", "getId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationIpData {
    private final String countryCode;
    private final String countryCodeIso3;
    private final String countryName;
    private final boolean countryOrProvinceBlocked;
    private final String countryPhoneCode;
    private final String currency;
    private final long id;
    private final boolean isBlockedCasino;

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final String component3() {
        return this.countryName;
    }

    public final String component4() {
        return this.countryPhoneCode;
    }

    public final String component5() {
        return this.currency;
    }

    public final boolean component6() {
        return this.isBlockedCasino;
    }

    public final String component7() {
        return this.countryCodeIso3;
    }

    public final boolean component8() {
        return this.countryOrProvinceBlocked;
    }

    public final RegistrationIpData copy(long j, String countryCode, String countryName, String countryPhoneCode, String currency, boolean z, String countryCodeIso3, boolean z2) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(countryPhoneCode, "countryPhoneCode");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(countryCodeIso3, "countryCodeIso3");
        return new RegistrationIpData(j, countryCode, countryName, countryPhoneCode, currency, z, countryCodeIso3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegistrationIpData) {
            RegistrationIpData registrationIpData = (RegistrationIpData) obj;
            return this.id == registrationIpData.id && Intrinsics.areEqual(this.countryCode, registrationIpData.countryCode) && Intrinsics.areEqual(this.countryName, registrationIpData.countryName) && Intrinsics.areEqual(this.countryPhoneCode, registrationIpData.countryPhoneCode) && Intrinsics.areEqual(this.currency, registrationIpData.currency) && this.isBlockedCasino == registrationIpData.isBlockedCasino && Intrinsics.areEqual(this.countryCodeIso3, registrationIpData.countryCodeIso3) && this.countryOrProvinceBlocked == registrationIpData.countryOrProvinceBlocked;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.countryCode.hashCode()) * 31) + this.countryName.hashCode()) * 31) + this.countryPhoneCode.hashCode()) * 31) + this.currency.hashCode()) * 31;
        boolean z = this.isBlockedCasino;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode = (((m + i) * 31) + this.countryCodeIso3.hashCode()) * 31;
        boolean z2 = this.countryOrProvinceBlocked;
        return hashCode + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.countryCode;
        String str2 = this.countryName;
        String str3 = this.countryPhoneCode;
        String str4 = this.currency;
        boolean z = this.isBlockedCasino;
        String str5 = this.countryCodeIso3;
        boolean z2 = this.countryOrProvinceBlocked;
        return "RegistrationIpData(id=" + j + ", countryCode=" + str + ", countryName=" + str2 + ", countryPhoneCode=" + str3 + ", currency=" + str4 + ", isBlockedCasino=" + z + ", countryCodeIso3=" + str5 + ", countryOrProvinceBlocked=" + z2 + ")";
    }

    public RegistrationIpData(long j, String countryCode, String countryName, String countryPhoneCode, String currency, boolean z, String countryCodeIso3, boolean z2) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(countryPhoneCode, "countryPhoneCode");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(countryCodeIso3, "countryCodeIso3");
        this.id = j;
        this.countryCode = countryCode;
        this.countryName = countryName;
        this.countryPhoneCode = countryPhoneCode;
        this.currency = currency;
        this.isBlockedCasino = z;
        this.countryCodeIso3 = countryCodeIso3;
        this.countryOrProvinceBlocked = z2;
    }

    public /* synthetic */ RegistrationIpData(long j, String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, str2, str3, str4, z, str5, z2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCountryPhoneCode() {
        return this.countryPhoneCode;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final boolean isBlockedCasino() {
        return this.isBlockedCasino;
    }

    public final String getCountryCodeIso3() {
        return this.countryCodeIso3;
    }

    public final boolean getCountryOrProvinceBlocked() {
        return this.countryOrProvinceBlocked;
    }
}

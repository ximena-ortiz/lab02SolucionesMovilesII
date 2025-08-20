package com.softlabs.network.model.response.userInfo;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Device;
import io.sentry.protocol.Geo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: IPData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J¿\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u000bHÆ\u0001J\u0013\u0010B\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0011\u0010\u0017\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001a¨\u0006G"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/IPData;", "", "ip", "", "city", "country", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "countryCodeIso3", "countryName", "continentCode", "inEU", "", "postal", "latitude", "", "longitude", Device.JsonKeys.TIMEZONE, "utcOffset", "countryCallingCode", "currency", "currencyName", "internalCountry", "Lcom/softlabs/network/model/response/userInfo/InternalCountry;", "provinceBlocked", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;FFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/userInfo/InternalCountry;Z)V", "getCity", "()Ljava/lang/String;", "getContinentCode", "getCountry", "getCountryCallingCode", "getCountryCode", "getCountryCodeIso3", "getCountryName", "getCurrency", "getCurrencyName", "getInEU", "()Z", "getInternalCountry", "()Lcom/softlabs/network/model/response/userInfo/InternalCountry;", "getIp", "getLatitude", "()F", "getLongitude", "getPostal", "getProvinceBlocked", "getTimezone", "getUtcOffset", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class IPData {
    private final String city;
    @SerializedName("continent_code")
    private final String continentCode;
    private final String country;
    @SerializedName("country_calling_code")
    private final String countryCallingCode;
    @SerializedName(Geo.JsonKeys.COUNTRY_CODE)
    private final String countryCode;
    @SerializedName("country_code_iso3")
    private final String countryCodeIso3;
    @SerializedName("country_name")
    private final String countryName;
    private final String currency;
    @SerializedName("currency_name")
    private final String currencyName;
    @SerializedName("in_eu")
    private final boolean inEU;
    @SerializedName("internalCountry")
    private final InternalCountry internalCountry;
    private final String ip;
    private final float latitude;
    private final float longitude;
    private final String postal;
    private final boolean provinceBlocked;
    private final String timezone;
    @SerializedName("utc_offset")
    private final String utcOffset;

    public IPData() {
        this(null, null, null, null, null, null, null, false, null, 0.0f, 0.0f, null, null, null, null, null, null, false, 262143, null);
    }

    public final String component1() {
        return this.ip;
    }

    public final float component10() {
        return this.latitude;
    }

    public final float component11() {
        return this.longitude;
    }

    public final String component12() {
        return this.timezone;
    }

    public final String component13() {
        return this.utcOffset;
    }

    public final String component14() {
        return this.countryCallingCode;
    }

    public final String component15() {
        return this.currency;
    }

    public final String component16() {
        return this.currencyName;
    }

    public final InternalCountry component17() {
        return this.internalCountry;
    }

    public final boolean component18() {
        return this.provinceBlocked;
    }

    public final String component2() {
        return this.city;
    }

    public final String component3() {
        return this.country;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.countryCodeIso3;
    }

    public final String component6() {
        return this.countryName;
    }

    public final String component7() {
        return this.continentCode;
    }

    public final boolean component8() {
        return this.inEU;
    }

    public final String component9() {
        return this.postal;
    }

    public final IPData copy(String ip, String city, String country, String countryCode, String countryCodeIso3, String countryName, String continentCode, boolean z, String postal, float f, float f2, String timezone, String utcOffset, String countryCallingCode, String currency, String currencyName, InternalCountry internalCountry, boolean z2) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryCodeIso3, "countryCodeIso3");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(continentCode, "continentCode");
        Intrinsics.checkNotNullParameter(postal, "postal");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(utcOffset, "utcOffset");
        Intrinsics.checkNotNullParameter(countryCallingCode, "countryCallingCode");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(currencyName, "currencyName");
        return new IPData(ip, city, country, countryCode, countryCodeIso3, countryName, continentCode, z, postal, f, f2, timezone, utcOffset, countryCallingCode, currency, currencyName, internalCountry, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IPData) {
            IPData iPData = (IPData) obj;
            return Intrinsics.areEqual(this.ip, iPData.ip) && Intrinsics.areEqual(this.city, iPData.city) && Intrinsics.areEqual(this.country, iPData.country) && Intrinsics.areEqual(this.countryCode, iPData.countryCode) && Intrinsics.areEqual(this.countryCodeIso3, iPData.countryCodeIso3) && Intrinsics.areEqual(this.countryName, iPData.countryName) && Intrinsics.areEqual(this.continentCode, iPData.continentCode) && this.inEU == iPData.inEU && Intrinsics.areEqual(this.postal, iPData.postal) && Float.compare(this.latitude, iPData.latitude) == 0 && Float.compare(this.longitude, iPData.longitude) == 0 && Intrinsics.areEqual(this.timezone, iPData.timezone) && Intrinsics.areEqual(this.utcOffset, iPData.utcOffset) && Intrinsics.areEqual(this.countryCallingCode, iPData.countryCallingCode) && Intrinsics.areEqual(this.currency, iPData.currency) && Intrinsics.areEqual(this.currencyName, iPData.currencyName) && Intrinsics.areEqual(this.internalCountry, iPData.internalCountry) && this.provinceBlocked == iPData.provinceBlocked;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((this.ip.hashCode() * 31) + this.city.hashCode()) * 31) + this.country.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.countryCodeIso3.hashCode()) * 31) + this.countryName.hashCode()) * 31) + this.continentCode.hashCode()) * 31;
        boolean z = this.inEU;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode2 = (((((((((((((((((hashCode + i) * 31) + this.postal.hashCode()) * 31) + Float.floatToIntBits(this.latitude)) * 31) + Float.floatToIntBits(this.longitude)) * 31) + this.timezone.hashCode()) * 31) + this.utcOffset.hashCode()) * 31) + this.countryCallingCode.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.currencyName.hashCode()) * 31;
        InternalCountry internalCountry = this.internalCountry;
        int hashCode3 = (hashCode2 + (internalCountry == null ? 0 : internalCountry.hashCode())) * 31;
        boolean z2 = this.provinceBlocked;
        return hashCode3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        String str = this.ip;
        String str2 = this.city;
        String str3 = this.country;
        String str4 = this.countryCode;
        String str5 = this.countryCodeIso3;
        String str6 = this.countryName;
        String str7 = this.continentCode;
        boolean z = this.inEU;
        String str8 = this.postal;
        float f = this.latitude;
        float f2 = this.longitude;
        String str9 = this.timezone;
        String str10 = this.utcOffset;
        String str11 = this.countryCallingCode;
        String str12 = this.currency;
        String str13 = this.currencyName;
        InternalCountry internalCountry = this.internalCountry;
        boolean z2 = this.provinceBlocked;
        return "IPData(ip=" + str + ", city=" + str2 + ", country=" + str3 + ", countryCode=" + str4 + ", countryCodeIso3=" + str5 + ", countryName=" + str6 + ", continentCode=" + str7 + ", inEU=" + z + ", postal=" + str8 + ", latitude=" + f + ", longitude=" + f2 + ", timezone=" + str9 + ", utcOffset=" + str10 + ", countryCallingCode=" + str11 + ", currency=" + str12 + ", currencyName=" + str13 + ", internalCountry=" + internalCountry + ", provinceBlocked=" + z2 + ")";
    }

    public IPData(String ip, String city, String country, String countryCode, String countryCodeIso3, String countryName, String continentCode, boolean z, String postal, float f, float f2, String timezone, String utcOffset, String countryCallingCode, String currency, String currencyName, InternalCountry internalCountry, boolean z2) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryCodeIso3, "countryCodeIso3");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(continentCode, "continentCode");
        Intrinsics.checkNotNullParameter(postal, "postal");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(utcOffset, "utcOffset");
        Intrinsics.checkNotNullParameter(countryCallingCode, "countryCallingCode");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(currencyName, "currencyName");
        this.ip = ip;
        this.city = city;
        this.country = country;
        this.countryCode = countryCode;
        this.countryCodeIso3 = countryCodeIso3;
        this.countryName = countryName;
        this.continentCode = continentCode;
        this.inEU = z;
        this.postal = postal;
        this.latitude = f;
        this.longitude = f2;
        this.timezone = timezone;
        this.utcOffset = utcOffset;
        this.countryCallingCode = countryCallingCode;
        this.currency = currency;
        this.currencyName = currencyName;
        this.internalCountry = internalCountry;
        this.provinceBlocked = z2;
    }

    public /* synthetic */ IPData(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, float f, float f2, String str9, String str10, String str11, String str12, String str13, InternalCountry internalCountry, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? false : z, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? 0.0f : f, (i & 1024) == 0 ? f2 : 0.0f, (i & 2048) != 0 ? "" : str9, (i & 4096) != 0 ? "" : str10, (i & 8192) != 0 ? "" : str11, (i & 16384) != 0 ? "" : str12, (i & 32768) != 0 ? "" : str13, (i & 65536) != 0 ? null : internalCountry, (i & 131072) != 0 ? false : z2);
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryCodeIso3() {
        return this.countryCodeIso3;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getContinentCode() {
        return this.continentCode;
    }

    public final boolean getInEU() {
        return this.inEU;
    }

    public final String getPostal() {
        return this.postal;
    }

    public final float getLatitude() {
        return this.latitude;
    }

    public final float getLongitude() {
        return this.longitude;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getUtcOffset() {
        return this.utcOffset;
    }

    public final String getCountryCallingCode() {
        return this.countryCallingCode;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getCurrencyName() {
        return this.currencyName;
    }

    public final InternalCountry getInternalCountry() {
        return this.internalCountry;
    }

    public final boolean getProvinceBlocked() {
        return this.provinceBlocked;
    }
}

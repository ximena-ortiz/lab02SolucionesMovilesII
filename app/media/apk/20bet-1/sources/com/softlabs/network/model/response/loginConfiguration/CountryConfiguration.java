package com.softlabs.network.model.response.loginConfiguration;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CountryConfiguration.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/softlabs/network/model/response/loginConfiguration/CountryConfiguration;", "Ljava/io/Serializable;", "id", "", "name", "", "alpha2", "dialCode", "flagData", "Lcom/softlabs/network/model/response/loginConfiguration/FlagData;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/loginConfiguration/FlagData;)V", "getAlpha2", "()Ljava/lang/String;", "getDialCode", "getFlagData", "()Lcom/softlabs/network/model/response/loginConfiguration/FlagData;", "getId", "()I", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CountryConfiguration implements Serializable {
    @SerializedName("alpha_2")
    private final String alpha2;
    private final String dialCode;
    @SerializedName("flagUrl")
    private final FlagData flagData;
    private final int id;
    private final String name;

    public static /* synthetic */ CountryConfiguration copy$default(CountryConfiguration countryConfiguration, int i, String str, String str2, String str3, FlagData flagData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = countryConfiguration.id;
        }
        if ((i2 & 2) != 0) {
            str = countryConfiguration.name;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = countryConfiguration.alpha2;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = countryConfiguration.dialCode;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            flagData = countryConfiguration.flagData;
        }
        return countryConfiguration.copy(i, str4, str5, str6, flagData);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.alpha2;
    }

    public final String component4() {
        return this.dialCode;
    }

    public final FlagData component5() {
        return this.flagData;
    }

    public final CountryConfiguration copy(int i, String name, String alpha2, String dialCode, FlagData flagData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        Intrinsics.checkNotNullParameter(dialCode, "dialCode");
        return new CountryConfiguration(i, name, alpha2, dialCode, flagData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountryConfiguration) {
            CountryConfiguration countryConfiguration = (CountryConfiguration) obj;
            return this.id == countryConfiguration.id && Intrinsics.areEqual(this.name, countryConfiguration.name) && Intrinsics.areEqual(this.alpha2, countryConfiguration.alpha2) && Intrinsics.areEqual(this.dialCode, countryConfiguration.dialCode) && Intrinsics.areEqual(this.flagData, countryConfiguration.flagData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((this.id * 31) + this.name.hashCode()) * 31) + this.alpha2.hashCode()) * 31) + this.dialCode.hashCode()) * 31;
        FlagData flagData = this.flagData;
        return hashCode + (flagData == null ? 0 : flagData.hashCode());
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        String str2 = this.alpha2;
        String str3 = this.dialCode;
        FlagData flagData = this.flagData;
        return "CountryConfiguration(id=" + i + ", name=" + str + ", alpha2=" + str2 + ", dialCode=" + str3 + ", flagData=" + flagData + ")";
    }

    public CountryConfiguration(int i, String name, String alpha2, String dialCode, FlagData flagData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        Intrinsics.checkNotNullParameter(dialCode, "dialCode");
        this.id = i;
        this.name = name;
        this.alpha2 = alpha2;
        this.dialCode = dialCode;
        this.flagData = flagData;
    }

    public /* synthetic */ CountryConfiguration(int i, String str, String str2, String str3, FlagData flagData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, (i2 & 16) != 0 ? null : flagData);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAlpha2() {
        return this.alpha2;
    }

    public final String getDialCode() {
        return this.dialCode;
    }

    public final FlagData getFlagData() {
        return this.flagData;
    }
}

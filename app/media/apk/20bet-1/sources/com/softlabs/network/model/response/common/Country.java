package com.softlabs.network.model.response.common;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Country.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000bHÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/response/common/Country;", "", "()V", "name", "", "code", "dialCode", "id", "", "alpha2", "requiredAge", "", "flagUrl", "Lcom/softlabs/network/model/response/common/FlagUrl;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/softlabs/network/model/response/common/FlagUrl;)V", "getAlpha2", "()Ljava/lang/String;", "getCode", "getDialCode", "getFlagUrl", "()Lcom/softlabs/network/model/response/common/FlagUrl;", "getId", "()J", "getName", "getRequiredAge", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Country {
    @SerializedName("alpha_2")
    private final String alpha2;
    private final String code;
    private final String dialCode;
    private final FlagUrl flagUrl;
    private final long id;
    private final String name;
    private final int requiredAge;

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.code;
    }

    public final String component3() {
        return this.dialCode;
    }

    public final long component4() {
        return this.id;
    }

    public final String component5() {
        return this.alpha2;
    }

    public final int component6() {
        return this.requiredAge;
    }

    public final FlagUrl component7() {
        return this.flagUrl;
    }

    public final Country copy(String name, String code, String dialCode, long j, String alpha2, int i, FlagUrl flagUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(dialCode, "dialCode");
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        return new Country(name, code, dialCode, j, alpha2, i, flagUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Country) {
            Country country = (Country) obj;
            return Intrinsics.areEqual(this.name, country.name) && Intrinsics.areEqual(this.code, country.code) && Intrinsics.areEqual(this.dialCode, country.dialCode) && this.id == country.id && Intrinsics.areEqual(this.alpha2, country.alpha2) && this.requiredAge == country.requiredAge && Intrinsics.areEqual(this.flagUrl, country.flagUrl);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.name.hashCode() * 31) + this.code.hashCode()) * 31) + this.dialCode.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.id)) * 31) + this.alpha2.hashCode()) * 31) + this.requiredAge) * 31;
        FlagUrl flagUrl = this.flagUrl;
        return hashCode + (flagUrl == null ? 0 : flagUrl.hashCode());
    }

    public String toString() {
        String str = this.name;
        String str2 = this.code;
        String str3 = this.dialCode;
        long j = this.id;
        String str4 = this.alpha2;
        int i = this.requiredAge;
        FlagUrl flagUrl = this.flagUrl;
        return "Country(name=" + str + ", code=" + str2 + ", dialCode=" + str3 + ", id=" + j + ", alpha2=" + str4 + ", requiredAge=" + i + ", flagUrl=" + flagUrl + ")";
    }

    public Country(String name, String code, String dialCode, long j, String alpha2, int i, FlagUrl flagUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(dialCode, "dialCode");
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        this.name = name;
        this.code = code;
        this.dialCode = dialCode;
        this.id = j;
        this.alpha2 = alpha2;
        this.requiredAge = i;
        this.flagUrl = flagUrl;
    }

    public /* synthetic */ Country(String str, String str2, String str3, long j, String str4, int i, FlagUrl flagUrl, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, str4, (i2 & 32) != 0 ? 18 : i, flagUrl);
    }

    public final String getName() {
        return this.name;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDialCode() {
        return this.dialCode;
    }

    public final long getId() {
        return this.id;
    }

    public final String getAlpha2() {
        return this.alpha2;
    }

    public final int getRequiredAge() {
        return this.requiredAge;
    }

    public final FlagUrl getFlagUrl() {
        return this.flagUrl;
    }

    public Country() {
        this("", "", "", 0L, "", 18, null);
    }
}

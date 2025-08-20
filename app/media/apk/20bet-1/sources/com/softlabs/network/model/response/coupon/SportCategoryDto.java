package com.softlabs.network.model.response.coupon;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\\\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006%"}, d2 = {"Lcom/softlabs/network/model/response/coupon/SportCategoryDto;", "", "sportCategoryId", "", GlobalKt.ARG_SPORT_ID, "countryId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "name", "flag", "flagURL", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getCountryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFlag", "getFlagURL", "getName", "getSportCategoryId", "()I", "getSportId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/softlabs/network/model/response/coupon/SportCategoryDto;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportCategoryDto {
    private final String countryCode;
    private final Integer countryId;
    private final String flag;
    private final String flagURL;
    private final String name;
    @SerializedName("id")
    private final int sportCategoryId;
    private final int sportId;

    public static /* synthetic */ SportCategoryDto copy$default(SportCategoryDto sportCategoryDto, int i, int i2, Integer num, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sportCategoryDto.sportCategoryId;
        }
        if ((i3 & 2) != 0) {
            i2 = sportCategoryDto.sportId;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            num = sportCategoryDto.countryId;
        }
        Integer num2 = num;
        if ((i3 & 8) != 0) {
            str = sportCategoryDto.countryCode;
        }
        String str5 = str;
        if ((i3 & 16) != 0) {
            str2 = sportCategoryDto.name;
        }
        String str6 = str2;
        if ((i3 & 32) != 0) {
            str3 = sportCategoryDto.flag;
        }
        String str7 = str3;
        if ((i3 & 64) != 0) {
            str4 = sportCategoryDto.flagURL;
        }
        return sportCategoryDto.copy(i, i4, num2, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.sportCategoryId;
    }

    public final int component2() {
        return this.sportId;
    }

    public final Integer component3() {
        return this.countryId;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.name;
    }

    public final String component6() {
        return this.flag;
    }

    public final String component7() {
        return this.flagURL;
    }

    public final SportCategoryDto copy(int i, int i2, Integer num, String str, String name, String str2, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SportCategoryDto(i, i2, num, str, name, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportCategoryDto) {
            SportCategoryDto sportCategoryDto = (SportCategoryDto) obj;
            return this.sportCategoryId == sportCategoryDto.sportCategoryId && this.sportId == sportCategoryDto.sportId && Intrinsics.areEqual(this.countryId, sportCategoryDto.countryId) && Intrinsics.areEqual(this.countryCode, sportCategoryDto.countryCode) && Intrinsics.areEqual(this.name, sportCategoryDto.name) && Intrinsics.areEqual(this.flag, sportCategoryDto.flag) && Intrinsics.areEqual(this.flagURL, sportCategoryDto.flagURL);
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.sportCategoryId * 31) + this.sportId) * 31;
        Integer num = this.countryId;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.countryCode;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31;
        String str2 = this.flag;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flagURL;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        int i = this.sportCategoryId;
        int i2 = this.sportId;
        Integer num = this.countryId;
        String str = this.countryCode;
        String str2 = this.name;
        String str3 = this.flag;
        String str4 = this.flagURL;
        return "SportCategoryDto(sportCategoryId=" + i + ", sportId=" + i2 + ", countryId=" + num + ", countryCode=" + str + ", name=" + str2 + ", flag=" + str3 + ", flagURL=" + str4 + ")";
    }

    public SportCategoryDto(int i, int i2, Integer num, String str, String name, String str2, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.sportCategoryId = i;
        this.sportId = i2;
        this.countryId = num;
        this.countryCode = str;
        this.name = name;
        this.flag = str2;
        this.flagURL = str3;
    }

    public final int getSportCategoryId() {
        return this.sportCategoryId;
    }

    public final int getSportId() {
        return this.sportId;
    }

    public final Integer getCountryId() {
        return this.countryId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getFlagURL() {
        return this.flagURL;
    }
}

package com.softlabs.network.model.response.coupon;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jn\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018¨\u00067"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CompetitorItem;", "", "competitorId", "", "vendorCompetitorId", "name", "", "countryId", "abbreviation", "gender", "players", "", "Lcom/softlabs/network/model/response/coupon/PlayerItem;", "ageGroup", "(IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)V", "getAbbreviation", "()Ljava/lang/String;", "setAbbreviation", "(Ljava/lang/String;)V", "getAgeGroup", "setAgeGroup", "getCompetitorId", "()I", "setCompetitorId", "(I)V", "getCountryId", "()Ljava/lang/Integer;", "setCountryId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGender", "setGender", "getName", "setName", "getPlayers", "()Ljava/util/List;", "setPlayers", "(Ljava/util/List;)V", "getVendorCompetitorId", "setVendorCompetitorId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(IILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)Lcom/softlabs/network/model/response/coupon/CompetitorItem;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CompetitorItem {
    private String abbreviation;
    private String ageGroup;
    @SerializedName("id")
    private int competitorId;
    private Integer countryId;
    private Integer gender;
    private String name;
    private List<PlayerItem> players;
    private int vendorCompetitorId;

    public final int component1() {
        return this.competitorId;
    }

    public final int component2() {
        return this.vendorCompetitorId;
    }

    public final String component3() {
        return this.name;
    }

    public final Integer component4() {
        return this.countryId;
    }

    public final String component5() {
        return this.abbreviation;
    }

    public final Integer component6() {
        return this.gender;
    }

    public final List<PlayerItem> component7() {
        return this.players;
    }

    public final String component8() {
        return this.ageGroup;
    }

    public final CompetitorItem copy(int i, int i2, String name, Integer num, String str, Integer num2, List<PlayerItem> list, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new CompetitorItem(i, i2, name, num, str, num2, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CompetitorItem) {
            CompetitorItem competitorItem = (CompetitorItem) obj;
            return this.competitorId == competitorItem.competitorId && this.vendorCompetitorId == competitorItem.vendorCompetitorId && Intrinsics.areEqual(this.name, competitorItem.name) && Intrinsics.areEqual(this.countryId, competitorItem.countryId) && Intrinsics.areEqual(this.abbreviation, competitorItem.abbreviation) && Intrinsics.areEqual(this.gender, competitorItem.gender) && Intrinsics.areEqual(this.players, competitorItem.players) && Intrinsics.areEqual(this.ageGroup, competitorItem.ageGroup);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.competitorId * 31) + this.vendorCompetitorId) * 31) + this.name.hashCode()) * 31;
        Integer num = this.countryId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.abbreviation;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.gender;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<PlayerItem> list = this.players;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.ageGroup;
        return hashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i = this.competitorId;
        int i2 = this.vendorCompetitorId;
        String str = this.name;
        Integer num = this.countryId;
        String str2 = this.abbreviation;
        Integer num2 = this.gender;
        List<PlayerItem> list = this.players;
        String str3 = this.ageGroup;
        return "CompetitorItem(competitorId=" + i + ", vendorCompetitorId=" + i2 + ", name=" + str + ", countryId=" + num + ", abbreviation=" + str2 + ", gender=" + num2 + ", players=" + list + ", ageGroup=" + str3 + ")";
    }

    public CompetitorItem(int i, int i2, String name, Integer num, String str, Integer num2, List<PlayerItem> list, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.competitorId = i;
        this.vendorCompetitorId = i2;
        this.name = name;
        this.countryId = num;
        this.abbreviation = str;
        this.gender = num2;
        this.players = list;
        this.ageGroup = str2;
    }

    public /* synthetic */ CompetitorItem(int i, int i2, String str, Integer num, String str2, Integer num2, List list, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, num, str2, num2, (i3 & 64) != 0 ? null : list, str3);
    }

    public final int getCompetitorId() {
        return this.competitorId;
    }

    public final void setCompetitorId(int i) {
        this.competitorId = i;
    }

    public final int getVendorCompetitorId() {
        return this.vendorCompetitorId;
    }

    public final void setVendorCompetitorId(int i) {
        this.vendorCompetitorId = i;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final Integer getCountryId() {
        return this.countryId;
    }

    public final void setCountryId(Integer num) {
        this.countryId = num;
    }

    public final String getAbbreviation() {
        return this.abbreviation;
    }

    public final void setAbbreviation(String str) {
        this.abbreviation = str;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final void setGender(Integer num) {
        this.gender = num;
    }

    public final List<PlayerItem> getPlayers() {
        return this.players;
    }

    public final void setPlayers(List<PlayerItem> list) {
        this.players = list;
    }

    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final void setAgeGroup(String str) {
        this.ageGroup = str;
    }
}

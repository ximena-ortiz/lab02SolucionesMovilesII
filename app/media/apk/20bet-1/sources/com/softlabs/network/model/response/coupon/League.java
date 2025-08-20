package com.softlabs.network.model.response.coupon;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\bQ\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0002\u0010\u0019J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u000bHÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0014HÆ\u0003J\t\u0010S\u001a\u00020\u0014HÆ\u0003J\t\u0010T\u001a\u00020\u0014HÆ\u0003J\t\u0010U\u001a\u00020\u0014HÆ\u0003J\t\u0010V\u001a\u00020\u000bHÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010>J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u000bHÆ\u0003JÖ\u0001\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010`J\u0013\u0010a\u001a\u00020\u00142\b\u0010b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010c\u001a\u00020\u0005HÖ\u0001J\t\u0010d\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u0013\u0010(\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0015\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001a\u0010\u0017\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010-\"\u0004\b4\u0010/R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010#\"\u0004\bE\u0010%R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010#\"\u0004\bG\u0010%R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010#\"\u0004\bK\u0010%¨\u0006e"}, d2 = {"Lcom/softlabs/network/model/response/coupon/League;", "", "leagueId", "", GlobalKt.ARG_SPORT_ID, "", "sportCategoryId", "type", "order", "express", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "flagCode", "flagUrl", "top", "name", "description", "translationSlug", "topLive", "isIsOutright", "", "hasOutrights", "hasLiveEvents", "hasPrematchEvents", "endDate", "(JILjava/lang/Integer;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZLjava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getEndDate", "setEndDate", "getExpress", "()I", "setExpress", "(I)V", "getFlagCode", "setFlagCode", "flagPngUrl", "getFlagPngUrl", "getFlagUrl", "setFlagUrl", "getHasLiveEvents", "()Z", "setHasLiveEvents", "(Z)V", "getHasOutrights", "setHasOutrights", "getHasPrematchEvents", "setHasPrematchEvents", "setIsOutright", "getLeagueId", "()J", "setLeagueId", "(J)V", "getName", "setName", "getOrder", "setOrder", "getSportCategoryId", "()Ljava/lang/Integer;", "setSportCategoryId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSportId", "setSportId", "getTop", "setTop", "getTopLive", "setTopLive", "getTranslationSlug", "setTranslationSlug", "getType", "setType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JILjava/lang/Integer;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZLjava/lang/String;)Lcom/softlabs/network/model/response/coupon/League;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class League {
    private String countryCode;
    private String description;
    private String endDate;
    private int express;
    private String flagCode;
    @SerializedName(alternate = {"flagUrl"}, value = "flagURL")
    private String flagUrl;
    private boolean hasLiveEvents;
    private boolean hasOutrights;
    private boolean hasPrematchEvents;
    private boolean isIsOutright;
    @SerializedName("id")
    private long leagueId;
    private String name;
    private int order;
    private Integer sportCategoryId;
    private int sportId;
    private int top;
    private int topLive;
    private String translationSlug;
    private int type;

    public final long component1() {
        return this.leagueId;
    }

    public final int component10() {
        return this.top;
    }

    public final String component11() {
        return this.name;
    }

    public final String component12() {
        return this.description;
    }

    public final String component13() {
        return this.translationSlug;
    }

    public final int component14() {
        return this.topLive;
    }

    public final boolean component15() {
        return this.isIsOutright;
    }

    public final boolean component16() {
        return this.hasOutrights;
    }

    public final boolean component17() {
        return this.hasLiveEvents;
    }

    public final boolean component18() {
        return this.hasPrematchEvents;
    }

    public final String component19() {
        return this.endDate;
    }

    public final int component2() {
        return this.sportId;
    }

    public final Integer component3() {
        return this.sportCategoryId;
    }

    public final int component4() {
        return this.type;
    }

    public final int component5() {
        return this.order;
    }

    public final int component6() {
        return this.express;
    }

    public final String component7() {
        return this.countryCode;
    }

    public final String component8() {
        return this.flagCode;
    }

    public final String component9() {
        return this.flagUrl;
    }

    public final League copy(long j, int i, Integer num, int i2, int i3, int i4, String str, String str2, String str3, int i5, String name, String description, String str4, int i6, boolean z, boolean z2, boolean z3, boolean z4, String endDate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new League(j, i, num, i2, i3, i4, str, str2, str3, i5, name, description, str4, i6, z, z2, z3, z4, endDate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof League) {
            League league = (League) obj;
            return this.leagueId == league.leagueId && this.sportId == league.sportId && Intrinsics.areEqual(this.sportCategoryId, league.sportCategoryId) && this.type == league.type && this.order == league.order && this.express == league.express && Intrinsics.areEqual(this.countryCode, league.countryCode) && Intrinsics.areEqual(this.flagCode, league.flagCode) && Intrinsics.areEqual(this.flagUrl, league.flagUrl) && this.top == league.top && Intrinsics.areEqual(this.name, league.name) && Intrinsics.areEqual(this.description, league.description) && Intrinsics.areEqual(this.translationSlug, league.translationSlug) && this.topLive == league.topLive && this.isIsOutright == league.isIsOutright && this.hasOutrights == league.hasOutrights && this.hasLiveEvents == league.hasLiveEvents && this.hasPrematchEvents == league.hasPrematchEvents && Intrinsics.areEqual(this.endDate, league.endDate);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId) * 31) + this.sportId) * 31;
        Integer num = this.sportCategoryId;
        int hashCode = (((((((m + (num == null ? 0 : num.hashCode())) * 31) + this.type) * 31) + this.order) * 31) + this.express) * 31;
        String str = this.countryCode;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.flagCode;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flagUrl;
        int hashCode4 = (((((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.top) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str4 = this.translationSlug;
        int hashCode5 = (((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.topLive) * 31;
        boolean z = this.isIsOutright;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode5 + i) * 31;
        boolean z2 = this.hasOutrights;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.hasLiveEvents;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.hasPrematchEvents;
        return ((i6 + (z4 ? 1 : z4 ? 1 : 0)) * 31) + this.endDate.hashCode();
    }

    public String toString() {
        long j = this.leagueId;
        int i = this.sportId;
        Integer num = this.sportCategoryId;
        int i2 = this.type;
        int i3 = this.order;
        int i4 = this.express;
        String str = this.countryCode;
        String str2 = this.flagCode;
        String str3 = this.flagUrl;
        int i5 = this.top;
        String str4 = this.name;
        String str5 = this.description;
        String str6 = this.translationSlug;
        int i6 = this.topLive;
        boolean z = this.isIsOutright;
        boolean z2 = this.hasOutrights;
        boolean z3 = this.hasLiveEvents;
        boolean z4 = this.hasPrematchEvents;
        String str7 = this.endDate;
        return "League(leagueId=" + j + ", sportId=" + i + ", sportCategoryId=" + num + ", type=" + i2 + ", order=" + i3 + ", express=" + i4 + ", countryCode=" + str + ", flagCode=" + str2 + ", flagUrl=" + str3 + ", top=" + i5 + ", name=" + str4 + ", description=" + str5 + ", translationSlug=" + str6 + ", topLive=" + i6 + ", isIsOutright=" + z + ", hasOutrights=" + z2 + ", hasLiveEvents=" + z3 + ", hasPrematchEvents=" + z4 + ", endDate=" + str7 + ")";
    }

    public League(long j, int i, Integer num, int i2, int i3, int i4, String str, String str2, String str3, int i5, String name, String description, String str4, int i6, boolean z, boolean z2, boolean z3, boolean z4, String endDate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.leagueId = j;
        this.sportId = i;
        this.sportCategoryId = num;
        this.type = i2;
        this.order = i3;
        this.express = i4;
        this.countryCode = str;
        this.flagCode = str2;
        this.flagUrl = str3;
        this.top = i5;
        this.name = name;
        this.description = description;
        this.translationSlug = str4;
        this.topLive = i6;
        this.isIsOutright = z;
        this.hasOutrights = z2;
        this.hasLiveEvents = z3;
        this.hasPrematchEvents = z4;
        this.endDate = endDate;
    }

    public final long getLeagueId() {
        return this.leagueId;
    }

    public final void setLeagueId(long j) {
        this.leagueId = j;
    }

    public final int getSportId() {
        return this.sportId;
    }

    public final void setSportId(int i) {
        this.sportId = i;
    }

    public final Integer getSportCategoryId() {
        return this.sportCategoryId;
    }

    public final void setSportCategoryId(Integer num) {
        this.sportCategoryId = num;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final int getOrder() {
        return this.order;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final int getExpress() {
        return this.express;
    }

    public final void setExpress(int i) {
        this.express = i;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final String getFlagCode() {
        return this.flagCode;
    }

    public final void setFlagCode(String str) {
        this.flagCode = str;
    }

    public final String getFlagUrl() {
        return this.flagUrl;
    }

    public final void setFlagUrl(String str) {
        this.flagUrl = str;
    }

    public final int getTop() {
        return this.top;
    }

    public final void setTop(int i) {
        this.top = i;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final String getTranslationSlug() {
        return this.translationSlug;
    }

    public final void setTranslationSlug(String str) {
        this.translationSlug = str;
    }

    public final int getTopLive() {
        return this.topLive;
    }

    public final void setTopLive(int i) {
        this.topLive = i;
    }

    public final boolean isIsOutright() {
        return this.isIsOutright;
    }

    public final void setIsOutright(boolean z) {
        this.isIsOutright = z;
    }

    public final boolean getHasOutrights() {
        return this.hasOutrights;
    }

    public final void setHasOutrights(boolean z) {
        this.hasOutrights = z;
    }

    public final boolean getHasLiveEvents() {
        return this.hasLiveEvents;
    }

    public final void setHasLiveEvents(boolean z) {
        this.hasLiveEvents = z;
    }

    public final boolean getHasPrematchEvents() {
        return this.hasPrematchEvents;
    }

    public final void setHasPrematchEvents(boolean z) {
        this.hasPrematchEvents = z;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final void setEndDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDate = str;
    }

    public final String getFlagPngUrl() {
        String str = this.flagUrl;
        if (str != null) {
            return StringsKt.replace$default(str, ".svg", ".png", false, 4, (Object) null);
        }
        return null;
    }
}

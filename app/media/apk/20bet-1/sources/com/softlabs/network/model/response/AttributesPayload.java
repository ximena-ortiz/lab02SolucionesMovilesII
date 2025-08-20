package com.softlabs.network.model.response;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AttributesPayload.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ`\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/response/AttributesPayload;", "", "currentServer", "", "homeGameScore", "awayGameScore", "tiebreak", "", "homeDismissals", "", "awayDismissals", "innings", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAwayDismissals", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAwayGameScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCurrentServer", "getHomeDismissals", "getHomeGameScore", "getInnings", "getTiebreak", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/AttributesPayload;", "equals", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AttributesPayload {
    @SerializedName("away_dismissals")
    private final Integer awayDismissals;
    @SerializedName("away_gamescore")
    private final Double awayGameScore;
    @SerializedName("current_server")
    private final Double currentServer;
    @SerializedName("home_dismissals")
    private final Integer homeDismissals;
    @SerializedName("home_gamescore")
    private final Double homeGameScore;
    private final Integer innings;
    @SerializedName("tiebreak")
    private final boolean tiebreak;

    public static /* synthetic */ AttributesPayload copy$default(AttributesPayload attributesPayload, Double d, Double d2, Double d3, boolean z, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = attributesPayload.currentServer;
        }
        if ((i & 2) != 0) {
            d2 = attributesPayload.homeGameScore;
        }
        Double d4 = d2;
        if ((i & 4) != 0) {
            d3 = attributesPayload.awayGameScore;
        }
        Double d5 = d3;
        if ((i & 8) != 0) {
            z = attributesPayload.tiebreak;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            num = attributesPayload.homeDismissals;
        }
        Integer num4 = num;
        if ((i & 32) != 0) {
            num2 = attributesPayload.awayDismissals;
        }
        Integer num5 = num2;
        if ((i & 64) != 0) {
            num3 = attributesPayload.innings;
        }
        return attributesPayload.copy(d, d4, d5, z2, num4, num5, num3);
    }

    public final Double component1() {
        return this.currentServer;
    }

    public final Double component2() {
        return this.homeGameScore;
    }

    public final Double component3() {
        return this.awayGameScore;
    }

    public final boolean component4() {
        return this.tiebreak;
    }

    public final Integer component5() {
        return this.homeDismissals;
    }

    public final Integer component6() {
        return this.awayDismissals;
    }

    public final Integer component7() {
        return this.innings;
    }

    public final AttributesPayload copy(Double d, Double d2, Double d3, boolean z, Integer num, Integer num2, Integer num3) {
        return new AttributesPayload(d, d2, d3, z, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AttributesPayload) {
            AttributesPayload attributesPayload = (AttributesPayload) obj;
            return Intrinsics.areEqual((Object) this.currentServer, (Object) attributesPayload.currentServer) && Intrinsics.areEqual((Object) this.homeGameScore, (Object) attributesPayload.homeGameScore) && Intrinsics.areEqual((Object) this.awayGameScore, (Object) attributesPayload.awayGameScore) && this.tiebreak == attributesPayload.tiebreak && Intrinsics.areEqual(this.homeDismissals, attributesPayload.homeDismissals) && Intrinsics.areEqual(this.awayDismissals, attributesPayload.awayDismissals) && Intrinsics.areEqual(this.innings, attributesPayload.innings);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Double d = this.currentServer;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.homeGameScore;
        int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.awayGameScore;
        int hashCode3 = (hashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        boolean z = this.tiebreak;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode3 + i) * 31;
        Integer num = this.homeDismissals;
        int hashCode4 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.awayDismissals;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.innings;
        return hashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        Double d = this.currentServer;
        Double d2 = this.homeGameScore;
        Double d3 = this.awayGameScore;
        boolean z = this.tiebreak;
        Integer num = this.homeDismissals;
        Integer num2 = this.awayDismissals;
        Integer num3 = this.innings;
        return "AttributesPayload(currentServer=" + d + ", homeGameScore=" + d2 + ", awayGameScore=" + d3 + ", tiebreak=" + z + ", homeDismissals=" + num + ", awayDismissals=" + num2 + ", innings=" + num3 + ")";
    }

    public AttributesPayload(Double d, Double d2, Double d3, boolean z, Integer num, Integer num2, Integer num3) {
        this.currentServer = d;
        this.homeGameScore = d2;
        this.awayGameScore = d3;
        this.tiebreak = z;
        this.homeDismissals = num;
        this.awayDismissals = num2;
        this.innings = num3;
    }

    public /* synthetic */ AttributesPayload(Double d, Double d2, Double d3, boolean z, Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i & 8) != 0 ? false : z, num, num2, num3);
    }

    public final Double getCurrentServer() {
        return this.currentServer;
    }

    public final Double getHomeGameScore() {
        return this.homeGameScore;
    }

    public final Double getAwayGameScore() {
        return this.awayGameScore;
    }

    public final boolean getTiebreak() {
        return this.tiebreak;
    }

    public final Integer getHomeDismissals() {
        return this.homeDismissals;
    }

    public final Integer getAwayDismissals() {
        return this.awayDismissals;
    }

    public final Integer getInnings() {
        return this.innings;
    }
}

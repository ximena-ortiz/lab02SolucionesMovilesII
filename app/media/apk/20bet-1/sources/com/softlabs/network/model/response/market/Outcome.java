package com.softlabs.network.model.response.market;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Outcome.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010!\u001a\u00020\tHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003JX\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/softlabs/network/model/response/market/Outcome;", "", "id", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", FullLeagueRepositoryKt.RELATION_ODDS, "", "player", "", "playerVendorId", "type", "vendorOutcomeId", "", "(JILjava/lang/Float;ZLjava/lang/Long;ILjava/lang/String;)V", "getActive", "()I", "getId", "()J", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPlayer", "()Z", "getPlayerVendorId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getType", "getVendorOutcomeId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JILjava/lang/Float;ZLjava/lang/Long;ILjava/lang/String;)Lcom/softlabs/network/model/response/market/Outcome;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Outcome {
    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    private final int active;
    @SerializedName("id")
    private final long id;
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private final Float odds;
    @SerializedName("player")
    private final boolean player;
    @SerializedName("playerVendorId")
    private final Long playerVendorId;
    @SerializedName("type")
    private final int type;
    @SerializedName("vendorOutcomeId")
    private final String vendorOutcomeId;

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.active;
    }

    public final Float component3() {
        return this.odds;
    }

    public final boolean component4() {
        return this.player;
    }

    public final Long component5() {
        return this.playerVendorId;
    }

    public final int component6() {
        return this.type;
    }

    public final String component7() {
        return this.vendorOutcomeId;
    }

    public final Outcome copy(long j, int i, Float f, boolean z, Long l, int i2, String vendorOutcomeId) {
        Intrinsics.checkNotNullParameter(vendorOutcomeId, "vendorOutcomeId");
        return new Outcome(j, i, f, z, l, i2, vendorOutcomeId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Outcome) {
            Outcome outcome = (Outcome) obj;
            return this.id == outcome.id && this.active == outcome.active && Intrinsics.areEqual((Object) this.odds, (Object) outcome.odds) && this.player == outcome.player && Intrinsics.areEqual(this.playerVendorId, outcome.playerVendorId) && this.type == outcome.type && Intrinsics.areEqual(this.vendorOutcomeId, outcome.vendorOutcomeId);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.active) * 31;
        Float f = this.odds;
        int hashCode = (m + (f == null ? 0 : f.hashCode())) * 31;
        boolean z = this.player;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        Long l = this.playerVendorId;
        return ((((i2 + (l != null ? l.hashCode() : 0)) * 31) + this.type) * 31) + this.vendorOutcomeId.hashCode();
    }

    public String toString() {
        long j = this.id;
        int i = this.active;
        Float f = this.odds;
        boolean z = this.player;
        Long l = this.playerVendorId;
        int i2 = this.type;
        String str = this.vendorOutcomeId;
        return "Outcome(id=" + j + ", active=" + i + ", odds=" + f + ", player=" + z + ", playerVendorId=" + l + ", type=" + i2 + ", vendorOutcomeId=" + str + ")";
    }

    public Outcome(long j, int i, Float f, boolean z, Long l, int i2, String vendorOutcomeId) {
        Intrinsics.checkNotNullParameter(vendorOutcomeId, "vendorOutcomeId");
        this.id = j;
        this.active = i;
        this.odds = f;
        this.player = z;
        this.playerVendorId = l;
        this.type = i2;
        this.vendorOutcomeId = vendorOutcomeId;
    }

    public final long getId() {
        return this.id;
    }

    public final int getActive() {
        return this.active;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final boolean getPlayer() {
        return this.player;
    }

    public final Long getPlayerVendorId() {
        return this.playerVendorId;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVendorOutcomeId() {
        return this.vendorOutcomeId;
    }
}

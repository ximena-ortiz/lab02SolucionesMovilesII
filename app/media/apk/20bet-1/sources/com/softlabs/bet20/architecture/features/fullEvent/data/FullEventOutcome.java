package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\u0010HÆ\u0003J\u0084\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0007HÖ\u0001J\t\u0010?\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u001f\"\u0004\b\"\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0015¨\u0006@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventOutcome;", "", "id", "", FullLeagueRepositoryKt.RELATION_ODDS, "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "type", "isBet", "", "diff", "marketSpecifiers", "", "displayName", GlobalKt.ARG_DISPLAY_MODE, "Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;", "isPlayer", "playerId", "(JLjava/lang/Float;IIZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;ZLjava/lang/Long;)V", "getActive", "()I", "getDiff", "()Ljava/lang/Boolean;", "setDiff", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getDisplayName", "()Ljava/lang/String;", "getId", "()J", "()Z", "setBet", "(Z)V", "setPlayer", "getMarketSpecifiers", "getMode", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPlayerId", "()Ljava/lang/Long;", "setPlayerId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getType", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/Float;IIZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;ZLjava/lang/Long;)Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventOutcome;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventOutcome {
    public static final int $stable = 8;
    private final int active;
    private Boolean diff;
    private final String displayName;
    private final long id;
    private boolean isBet;
    @SerializedName("player")
    private boolean isPlayer;
    private final String marketSpecifiers;
    private final OutcomeMode mode;
    private final Float odds;
    @SerializedName("playerVendorId")
    private Long playerId;
    private final int type;

    public FullEventOutcome() {
        this(0L, null, 0, 0, false, null, null, null, null, false, null, 2047, null);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isPlayer;
    }

    public final Long component11() {
        return this.playerId;
    }

    public final Float component2() {
        return this.odds;
    }

    public final int component3() {
        return this.active;
    }

    public final int component4() {
        return this.type;
    }

    public final boolean component5() {
        return this.isBet;
    }

    public final Boolean component6() {
        return this.diff;
    }

    public final String component7() {
        return this.marketSpecifiers;
    }

    public final String component8() {
        return this.displayName;
    }

    public final OutcomeMode component9() {
        return this.mode;
    }

    public final FullEventOutcome copy(long j, Float f, int i, int i2, boolean z, Boolean bool, String str, String displayName, OutcomeMode mode, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new FullEventOutcome(j, f, i, i2, z, bool, str, displayName, mode, z2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventOutcome) {
            FullEventOutcome fullEventOutcome = (FullEventOutcome) obj;
            return this.id == fullEventOutcome.id && Intrinsics.areEqual((Object) this.odds, (Object) fullEventOutcome.odds) && this.active == fullEventOutcome.active && this.type == fullEventOutcome.type && this.isBet == fullEventOutcome.isBet && Intrinsics.areEqual(this.diff, fullEventOutcome.diff) && Intrinsics.areEqual(this.marketSpecifiers, fullEventOutcome.marketSpecifiers) && Intrinsics.areEqual(this.displayName, fullEventOutcome.displayName) && this.mode == fullEventOutcome.mode && this.isPlayer == fullEventOutcome.isPlayer && Intrinsics.areEqual(this.playerId, fullEventOutcome.playerId);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        Float f = this.odds;
        int hashCode = (((((m + (f == null ? 0 : f.hashCode())) * 31) + this.active) * 31) + this.type) * 31;
        boolean z = this.isBet;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        Boolean bool = this.diff;
        int hashCode2 = (i2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.marketSpecifiers;
        int hashCode3 = (((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.displayName.hashCode()) * 31) + this.mode.hashCode()) * 31;
        boolean z2 = this.isPlayer;
        int i3 = (hashCode3 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        Long l = this.playerId;
        return i3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        Float f = this.odds;
        int i = this.active;
        int i2 = this.type;
        boolean z = this.isBet;
        Boolean bool = this.diff;
        String str = this.marketSpecifiers;
        String str2 = this.displayName;
        OutcomeMode outcomeMode = this.mode;
        boolean z2 = this.isPlayer;
        Long l = this.playerId;
        return "FullEventOutcome(id=" + j + ", odds=" + f + ", active=" + i + ", type=" + i2 + ", isBet=" + z + ", diff=" + bool + ", marketSpecifiers=" + str + ", displayName=" + str2 + ", mode=" + outcomeMode + ", isPlayer=" + z2 + ", playerId=" + l + ")";
    }

    public FullEventOutcome(long j, Float f, int i, int i2, boolean z, Boolean bool, String str, String displayName, OutcomeMode mode, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.id = j;
        this.odds = f;
        this.active = i;
        this.type = i2;
        this.isBet = z;
        this.diff = bool;
        this.marketSpecifiers = str;
        this.displayName = displayName;
        this.mode = mode;
        this.isPlayer = z2;
        this.playerId = l;
    }

    public final long getId() {
        return this.id;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final int getActive() {
        return this.active;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isBet() {
        return this.isBet;
    }

    public final void setBet(boolean z) {
        this.isBet = z;
    }

    public final Boolean getDiff() {
        return this.diff;
    }

    public final void setDiff(Boolean bool) {
        this.diff = bool;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public /* synthetic */ FullEventOutcome(long j, Float f, int i, int i2, boolean z, Boolean bool, String str, String str2, OutcomeMode outcomeMode, boolean z2, Long l, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? null : f, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : bool, (i3 & 64) != 0 ? null : str, (i3 & 128) != 0 ? "" : str2, (i3 & 256) != 0 ? OutcomeMode.EVENT_LIST : outcomeMode, (i3 & 512) == 0 ? z2 : false, (i3 & 1024) == 0 ? l : null);
    }

    public final OutcomeMode getMode() {
        return this.mode;
    }

    public final boolean isPlayer() {
        return this.isPlayer;
    }

    public final void setPlayer(boolean z) {
        this.isPlayer = z;
    }

    public final Long getPlayerId() {
        return this.playerId;
    }

    public final void setPlayerId(Long l) {
        this.playerId = l;
    }
}

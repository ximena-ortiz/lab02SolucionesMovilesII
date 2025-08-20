package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListPresentationData.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J4\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/OutrightData;", "", "hasOutrights", "", "leagueId", "", "onOutrightClick", "Lkotlin/Function0;", "", "(ZLjava/lang/Long;Lkotlin/jvm/functions/Function0;)V", "getHasOutrights", "()Z", "getLeagueId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOnOutrightClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "(ZLjava/lang/Long;Lkotlin/jvm/functions/Function0;)Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/OutrightData;", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightData {
    public static final int $stable = 0;
    private final boolean hasOutrights;
    private final Long leagueId;
    private final Function0<Unit> onOutrightClick;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OutrightData copy$default(OutrightData outrightData, boolean z, Long l, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = outrightData.hasOutrights;
        }
        if ((i & 2) != 0) {
            l = outrightData.leagueId;
        }
        if ((i & 4) != 0) {
            function0 = outrightData.onOutrightClick;
        }
        return outrightData.copy(z, l, function0);
    }

    public final boolean component1() {
        return this.hasOutrights;
    }

    public final Long component2() {
        return this.leagueId;
    }

    public final Function0<Unit> component3() {
        return this.onOutrightClick;
    }

    public final OutrightData copy(boolean z, Long l, Function0<Unit> onOutrightClick) {
        Intrinsics.checkNotNullParameter(onOutrightClick, "onOutrightClick");
        return new OutrightData(z, l, onOutrightClick);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightData) {
            OutrightData outrightData = (OutrightData) obj;
            return this.hasOutrights == outrightData.hasOutrights && Intrinsics.areEqual(this.leagueId, outrightData.leagueId) && Intrinsics.areEqual(this.onOutrightClick, outrightData.onOutrightClick);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.hasOutrights;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Long l = this.leagueId;
        return ((i + (l == null ? 0 : l.hashCode())) * 31) + this.onOutrightClick.hashCode();
    }

    public String toString() {
        boolean z = this.hasOutrights;
        Long l = this.leagueId;
        Function0<Unit> function0 = this.onOutrightClick;
        return "OutrightData(hasOutrights=" + z + ", leagueId=" + l + ", onOutrightClick=" + function0 + ")";
    }

    public OutrightData(boolean z, Long l, Function0<Unit> onOutrightClick) {
        Intrinsics.checkNotNullParameter(onOutrightClick, "onOutrightClick");
        this.hasOutrights = z;
        this.leagueId = l;
        this.onOutrightClick = onOutrightClick;
    }

    public final boolean getHasOutrights() {
        return this.hasOutrights;
    }

    public final Long getLeagueId() {
        return this.leagueId;
    }

    public final Function0<Unit> getOnOutrightClick() {
        return this.onOutrightClick;
    }
}

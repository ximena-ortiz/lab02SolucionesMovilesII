package com.softlabs.bet20.architecture.features.fullEventActionBar.domain;

import com.softlabs.network.model.response.events.Period;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/domain/PeriodsDto;", "", "currentPeriod", "Lcom/softlabs/network/model/response/events/Period;", "visiblePeriods", "", "isCurrentPeriodLayoutVisible", "", "(Lcom/softlabs/network/model/response/events/Period;Ljava/util/List;Z)V", "getCurrentPeriod", "()Lcom/softlabs/network/model/response/events/Period;", "()Z", "getVisiblePeriods", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class PeriodsDto {
    private final Period currentPeriod;
    private final boolean isCurrentPeriodLayoutVisible;
    private final List<Period> visiblePeriods;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PeriodsDto copy$default(PeriodsDto periodsDto, Period period, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            period = periodsDto.currentPeriod;
        }
        if ((i & 2) != 0) {
            list = periodsDto.visiblePeriods;
        }
        if ((i & 4) != 0) {
            z = periodsDto.isCurrentPeriodLayoutVisible;
        }
        return periodsDto.copy(period, list, z);
    }

    public final Period component1() {
        return this.currentPeriod;
    }

    public final List<Period> component2() {
        return this.visiblePeriods;
    }

    public final boolean component3() {
        return this.isCurrentPeriodLayoutVisible;
    }

    public final PeriodsDto copy(Period currentPeriod, List<Period> visiblePeriods, boolean z) {
        Intrinsics.checkNotNullParameter(currentPeriod, "currentPeriod");
        Intrinsics.checkNotNullParameter(visiblePeriods, "visiblePeriods");
        return new PeriodsDto(currentPeriod, visiblePeriods, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PeriodsDto) {
            PeriodsDto periodsDto = (PeriodsDto) obj;
            return Intrinsics.areEqual(this.currentPeriod, periodsDto.currentPeriod) && Intrinsics.areEqual(this.visiblePeriods, periodsDto.visiblePeriods) && this.isCurrentPeriodLayoutVisible == periodsDto.isCurrentPeriodLayoutVisible;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.currentPeriod.hashCode() * 31) + this.visiblePeriods.hashCode()) * 31;
        boolean z = this.isCurrentPeriodLayoutVisible;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        Period period = this.currentPeriod;
        List<Period> list = this.visiblePeriods;
        boolean z = this.isCurrentPeriodLayoutVisible;
        return "PeriodsDto(currentPeriod=" + period + ", visiblePeriods=" + list + ", isCurrentPeriodLayoutVisible=" + z + ")";
    }

    public PeriodsDto(Period currentPeriod, List<Period> visiblePeriods, boolean z) {
        Intrinsics.checkNotNullParameter(currentPeriod, "currentPeriod");
        Intrinsics.checkNotNullParameter(visiblePeriods, "visiblePeriods");
        this.currentPeriod = currentPeriod;
        this.visiblePeriods = visiblePeriods;
        this.isCurrentPeriodLayoutVisible = z;
    }

    public final Period getCurrentPeriod() {
        return this.currentPeriod;
    }

    public final List<Period> getVisiblePeriods() {
        return this.visiblePeriods;
    }

    public final boolean isCurrentPeriodLayoutVisible() {
        return this.isCurrentPeriodLayoutVisible;
    }
}

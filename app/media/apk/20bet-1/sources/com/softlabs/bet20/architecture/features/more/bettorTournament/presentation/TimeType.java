package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType;", "", "()V", "DaysValue", "HoursValue", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType$DaysValue;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType$HoursValue;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
abstract class TimeType {
    public /* synthetic */ TimeType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: MapToPresentation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType$DaysValue;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType;", "daysLeft", "", "(I)V", "getDaysLeft", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DaysValue extends TimeType {
        public static final int $stable = 0;
        private final int daysLeft;

        public static /* synthetic */ DaysValue copy$default(DaysValue daysValue, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = daysValue.daysLeft;
            }
            return daysValue.copy(i);
        }

        public final int component1() {
            return this.daysLeft;
        }

        public final DaysValue copy(int i) {
            return new DaysValue(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DaysValue) && this.daysLeft == ((DaysValue) obj).daysLeft;
        }

        public int hashCode() {
            return this.daysLeft;
        }

        public String toString() {
            int i = this.daysLeft;
            return "DaysValue(daysLeft=" + i + ")";
        }

        public DaysValue(int i) {
            super(null);
            this.daysLeft = i;
        }

        public final int getDaysLeft() {
            return this.daysLeft;
        }
    }

    private TimeType() {
    }

    /* compiled from: MapToPresentation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType$HoursValue;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TimeType;", "hoursLeft", "", "(I)V", "getHoursLeft", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class HoursValue extends TimeType {
        public static final int $stable = 0;
        private final int hoursLeft;

        public static /* synthetic */ HoursValue copy$default(HoursValue hoursValue, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = hoursValue.hoursLeft;
            }
            return hoursValue.copy(i);
        }

        public final int component1() {
            return this.hoursLeft;
        }

        public final HoursValue copy(int i) {
            return new HoursValue(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HoursValue) && this.hoursLeft == ((HoursValue) obj).hoursLeft;
        }

        public int hashCode() {
            return this.hoursLeft;
        }

        public String toString() {
            int i = this.hoursLeft;
            return "HoursValue(hoursLeft=" + i + ")";
        }

        public HoursValue(int i) {
            super(null);
            this.hoursLeft = i;
        }

        public final int getHoursLeft() {
            return this.hoursLeft;
        }
    }
}

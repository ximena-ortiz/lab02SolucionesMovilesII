package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import com.softlabs.bet20.GlobalKt;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchMode.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "Ljava/io/Serializable;", "()V", "All", "Calendar", "Live", "Outright", "Today", "TopEvents", "TopLeagues", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$All;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Calendar;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Live;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Outright;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Today;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$TopEvents;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$TopLeagues;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class PreMatchMode implements Serializable {
    public static final int $stable = 0;

    public /* synthetic */ PreMatchMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$All;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class All extends PreMatchMode {
        public static final int $stable = 0;
        public static final All INSTANCE = new All();

        private All() {
            super(null);
        }
    }

    private PreMatchMode() {
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$TopLeagues;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class TopLeagues extends PreMatchMode {
        public static final int $stable = 0;
        public static final TopLeagues INSTANCE = new TopLeagues();

        private TopLeagues() {
            super(null);
        }
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$TopEvents;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class TopEvents extends PreMatchMode {
        public static final int $stable = 0;
        public static final TopEvents INSTANCE = new TopEvents();

        private TopEvents() {
            super(null);
        }
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Live;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Live extends PreMatchMode {
        public static final int $stable = 0;
        public static final Live INSTANCE = new Live();

        private Live() {
            super(null);
        }
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Outright;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Outright extends PreMatchMode {
        public static final int $stable = 0;
        public static final Outright INSTANCE = new Outright();

        private Outright() {
            super(null);
        }
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Today;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", GlobalKt.ARG_DISPLAY_MODE, "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/TodayPreMatchMode;", GlobalKt.ARG_DATE, "Ljava/util/Date;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/TodayPreMatchMode;Ljava/util/Date;)V", "getDate", "()Ljava/util/Date;", "getMode", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/TodayPreMatchMode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Today extends PreMatchMode {
        public static final int $stable = 8;
        private final Date date;
        private final TodayPreMatchMode mode;

        public static /* synthetic */ Today copy$default(Today today, TodayPreMatchMode todayPreMatchMode, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                todayPreMatchMode = today.mode;
            }
            if ((i & 2) != 0) {
                date = today.date;
            }
            return today.copy(todayPreMatchMode, date);
        }

        public final TodayPreMatchMode component1() {
            return this.mode;
        }

        public final Date component2() {
            return this.date;
        }

        public final Today copy(TodayPreMatchMode mode, Date date) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(date, "date");
            return new Today(mode, date);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Today) {
                Today today = (Today) obj;
                return this.mode == today.mode && Intrinsics.areEqual(this.date, today.date);
            }
            return false;
        }

        public int hashCode() {
            return (this.mode.hashCode() * 31) + this.date.hashCode();
        }

        public String toString() {
            TodayPreMatchMode todayPreMatchMode = this.mode;
            Date date = this.date;
            return "Today(mode=" + todayPreMatchMode + ", date=" + date + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Today(TodayPreMatchMode mode, Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(date, "date");
            this.mode = mode;
            this.date = date;
        }

        public final Date getDate() {
            return this.date;
        }

        public final TodayPreMatchMode getMode() {
            return this.mode;
        }
    }

    /* compiled from: PreMatchMode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode$Calendar;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", GlobalKt.ARG_DATE, "Ljava/util/Date;", "(Ljava/util/Date;)V", "getDate", "()Ljava/util/Date;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Calendar extends PreMatchMode {
        public static final int $stable = 8;
        private final Date date;

        public static /* synthetic */ Calendar copy$default(Calendar calendar, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                date = calendar.date;
            }
            return calendar.copy(date);
        }

        public final Date component1() {
            return this.date;
        }

        public final Calendar copy(Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new Calendar(date);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Calendar) && Intrinsics.areEqual(this.date, ((Calendar) obj).date);
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        public String toString() {
            Date date = this.date;
            return "Calendar(date=" + date + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Calendar(Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public final Date getDate() {
            return this.date;
        }
    }
}

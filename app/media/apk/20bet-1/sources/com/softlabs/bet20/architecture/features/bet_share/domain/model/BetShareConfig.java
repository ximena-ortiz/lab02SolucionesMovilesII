package com.softlabs.bet20.architecture.features.bet_share.domain.model;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: BetShareConfig.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", "Ljava/io/Serializable;", "isSingle", "", "(Z)V", "()Z", "MultiBetCoupon", "MyBets", "SingleBetCoupon", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$MultiBetCoupon;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$MyBets;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$SingleBetCoupon;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BetShareConfig implements Serializable {
    public static final int $stable = 0;
    private final boolean isSingle;

    public /* synthetic */ BetShareConfig(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private BetShareConfig(boolean z) {
        this.isSingle = z;
    }

    public final boolean isSingle() {
        return this.isSingle;
    }

    /* compiled from: BetShareConfig.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$MyBets;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", MyBetsFragment.ARG_BET_ID, "", "isSingleBet", "", "(JZ)V", "getBetId", "()J", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class MyBets extends BetShareConfig {
        public static final int $stable = 0;
        private final long betId;
        private final boolean isSingleBet;

        public static /* synthetic */ MyBets copy$default(MyBets myBets, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = myBets.betId;
            }
            if ((i & 2) != 0) {
                z = myBets.isSingleBet;
            }
            return myBets.copy(j, z);
        }

        public final long component1() {
            return this.betId;
        }

        public final boolean component2() {
            return this.isSingleBet;
        }

        public final MyBets copy(long j, boolean z) {
            return new MyBets(j, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MyBets) {
                MyBets myBets = (MyBets) obj;
                return this.betId == myBets.betId && this.isSingleBet == myBets.isSingleBet;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.betId) * 31;
            boolean z = this.isSingleBet;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return m + i;
        }

        public String toString() {
            long j = this.betId;
            boolean z = this.isSingleBet;
            return "MyBets(betId=" + j + ", isSingleBet=" + z + ")";
        }

        public MyBets(long j, boolean z) {
            super(z, null);
            this.betId = j;
            this.isSingleBet = z;
        }

        public final long getBetId() {
            return this.betId;
        }

        public final boolean isSingleBet() {
            return this.isSingleBet;
        }
    }

    /* compiled from: BetShareConfig.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$SingleBetCoupon;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(JI)V", "getEventId", "()J", "getEventType", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class SingleBetCoupon extends BetShareConfig {
        public static final int $stable = 0;
        private final long eventId;
        private final int eventType;

        public static /* synthetic */ SingleBetCoupon copy$default(SingleBetCoupon singleBetCoupon, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = singleBetCoupon.eventId;
            }
            if ((i2 & 2) != 0) {
                i = singleBetCoupon.eventType;
            }
            return singleBetCoupon.copy(j, i);
        }

        public final long component1() {
            return this.eventId;
        }

        public final int component2() {
            return this.eventType;
        }

        public final SingleBetCoupon copy(long j, int i) {
            return new SingleBetCoupon(j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SingleBetCoupon) {
                SingleBetCoupon singleBetCoupon = (SingleBetCoupon) obj;
                return this.eventId == singleBetCoupon.eventId && this.eventType == singleBetCoupon.eventType;
            }
            return false;
        }

        public int hashCode() {
            return (EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType;
        }

        public String toString() {
            long j = this.eventId;
            int i = this.eventType;
            return "SingleBetCoupon(eventId=" + j + ", eventType=" + i + ")";
        }

        public final long getEventId() {
            return this.eventId;
        }

        public final int getEventType() {
            return this.eventType;
        }

        public SingleBetCoupon(long j, int i) {
            super(true, null);
            this.eventId = j;
            this.eventType = i;
        }
    }

    /* compiled from: BetShareConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig$MultiBetCoupon;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class MultiBetCoupon extends BetShareConfig {
        public static final int $stable = 0;
        public static final MultiBetCoupon INSTANCE = new MultiBetCoupon();

        private MultiBetCoupon() {
            super(false, null);
        }
    }
}

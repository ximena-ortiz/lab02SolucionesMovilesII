package com.softlabs.bet20.architecture.features.my_bets.data.models;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CashoutModels.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult;", "", "()V", "AmountWasChange", "Error", "Successful", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$AmountWasChange;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$Error;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$Successful;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class CashoutResult {
    public static final int $stable = 0;

    public /* synthetic */ CashoutResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: CashoutModels.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$Successful;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult;", "isSuccessful", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Successful extends CashoutResult {
        public static final int $stable = 0;
        private final boolean isSuccessful;

        public static /* synthetic */ Successful copy$default(Successful successful, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = successful.isSuccessful;
            }
            return successful.copy(z);
        }

        public final boolean component1() {
            return this.isSuccessful;
        }

        public final Successful copy(boolean z) {
            return new Successful(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Successful) && this.isSuccessful == ((Successful) obj).isSuccessful;
        }

        public int hashCode() {
            boolean z = this.isSuccessful;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            boolean z = this.isSuccessful;
            return "Successful(isSuccessful=" + z + ")";
        }

        public Successful(boolean z) {
            super(null);
            this.isSuccessful = z;
        }

        public final boolean isSuccessful() {
            return this.isSuccessful;
        }
    }

    private CashoutResult() {
    }

    /* compiled from: CashoutModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$Error;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error extends CashoutResult {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        public final String component1() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.message, ((Error) obj).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            String str = this.message;
            return "Error(message=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: CashoutModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult$AmountWasChange;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/models/CashoutResult;", MyBetsFragment.ARG_BET_ID, "", GlobalKt.ARG_EVENT_ID, "eventType", "", "newAmount", "", "(JJILjava/lang/String;)V", "getBetId", "()J", "getEventId", "getEventType", "()I", "getNewAmount", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class AmountWasChange extends CashoutResult {
        public static final int $stable = 0;
        private final long betId;
        private final long eventId;
        private final int eventType;
        private final String newAmount;

        public static /* synthetic */ AmountWasChange copy$default(AmountWasChange amountWasChange, long j, long j2, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = amountWasChange.betId;
            }
            long j3 = j;
            if ((i2 & 2) != 0) {
                j2 = amountWasChange.eventId;
            }
            long j4 = j2;
            if ((i2 & 4) != 0) {
                i = amountWasChange.eventType;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                str = amountWasChange.newAmount;
            }
            return amountWasChange.copy(j3, j4, i3, str);
        }

        public final long component1() {
            return this.betId;
        }

        public final long component2() {
            return this.eventId;
        }

        public final int component3() {
            return this.eventType;
        }

        public final String component4() {
            return this.newAmount;
        }

        public final AmountWasChange copy(long j, long j2, int i, String newAmount) {
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            return new AmountWasChange(j, j2, i, newAmount);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AmountWasChange) {
                AmountWasChange amountWasChange = (AmountWasChange) obj;
                return this.betId == amountWasChange.betId && this.eventId == amountWasChange.eventId && this.eventType == amountWasChange.eventType && Intrinsics.areEqual(this.newAmount, amountWasChange.newAmount);
            }
            return false;
        }

        public int hashCode() {
            return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.betId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId)) * 31) + this.eventType) * 31) + this.newAmount.hashCode();
        }

        public String toString() {
            long j = this.betId;
            long j2 = this.eventId;
            int i = this.eventType;
            String str = this.newAmount;
            return "AmountWasChange(betId=" + j + ", eventId=" + j2 + ", eventType=" + i + ", newAmount=" + str + ")";
        }

        public final long getBetId() {
            return this.betId;
        }

        public final long getEventId() {
            return this.eventId;
        }

        public final int getEventType() {
            return this.eventType;
        }

        public final String getNewAmount() {
            return this.newAmount;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AmountWasChange(long j, long j2, int i, String newAmount) {
            super(null);
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            this.betId = j;
            this.eventId = j2;
            this.eventType = i;
            this.newAmount = newAmount;
        }
    }
}

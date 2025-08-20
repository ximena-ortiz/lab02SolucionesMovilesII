package com.softlabs.bet20.architecture.features.my_bets.domain.model;

import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDomainModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/BetHistoryRiskFreeBet;", "", "returnType", "Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "returnAmount", "", "(Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;Ljava/lang/String;)V", "getReturnAmount", "()Ljava/lang/String;", "getReturnType", "()Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetHistoryRiskFreeBet {
    public static final int $stable = 0;
    private final String returnAmount;
    private final RiskFreeBetReturnType returnType;

    public static /* synthetic */ BetHistoryRiskFreeBet copy$default(BetHistoryRiskFreeBet betHistoryRiskFreeBet, RiskFreeBetReturnType riskFreeBetReturnType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            riskFreeBetReturnType = betHistoryRiskFreeBet.returnType;
        }
        if ((i & 2) != 0) {
            str = betHistoryRiskFreeBet.returnAmount;
        }
        return betHistoryRiskFreeBet.copy(riskFreeBetReturnType, str);
    }

    public final RiskFreeBetReturnType component1() {
        return this.returnType;
    }

    public final String component2() {
        return this.returnAmount;
    }

    public final BetHistoryRiskFreeBet copy(RiskFreeBetReturnType returnType, String returnAmount) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(returnAmount, "returnAmount");
        return new BetHistoryRiskFreeBet(returnType, returnAmount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetHistoryRiskFreeBet) {
            BetHistoryRiskFreeBet betHistoryRiskFreeBet = (BetHistoryRiskFreeBet) obj;
            return this.returnType == betHistoryRiskFreeBet.returnType && Intrinsics.areEqual(this.returnAmount, betHistoryRiskFreeBet.returnAmount);
        }
        return false;
    }

    public int hashCode() {
        return (this.returnType.hashCode() * 31) + this.returnAmount.hashCode();
    }

    public String toString() {
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        String str = this.returnAmount;
        return "BetHistoryRiskFreeBet(returnType=" + riskFreeBetReturnType + ", returnAmount=" + str + ")";
    }

    public BetHistoryRiskFreeBet(RiskFreeBetReturnType returnType, String returnAmount) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(returnAmount, "returnAmount");
        this.returnType = returnType;
        this.returnAmount = returnAmount;
    }

    public final RiskFreeBetReturnType getReturnType() {
        return this.returnType;
    }

    public final String getReturnAmount() {
        return this.returnAmount;
    }
}

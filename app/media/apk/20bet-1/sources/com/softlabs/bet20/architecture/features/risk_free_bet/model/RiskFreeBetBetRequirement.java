package com.softlabs.bet20.architecture.features.risk_free_bet.model;

import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetRequirements.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetBetRequirement;", "Ljava/io/Serializable;", "name", "", "value", "returnType", "Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;)V", "getName", "()Ljava/lang/String;", "getReturnType", "()Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetBetRequirement implements Serializable {
    public static final int $stable = 0;
    private final String name;
    private final RiskFreeBetReturnType returnType;
    private final String value;

    public static /* synthetic */ RiskFreeBetBetRequirement copy$default(RiskFreeBetBetRequirement riskFreeBetBetRequirement, String str, String str2, RiskFreeBetReturnType riskFreeBetReturnType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riskFreeBetBetRequirement.name;
        }
        if ((i & 2) != 0) {
            str2 = riskFreeBetBetRequirement.value;
        }
        if ((i & 4) != 0) {
            riskFreeBetReturnType = riskFreeBetBetRequirement.returnType;
        }
        return riskFreeBetBetRequirement.copy(str, str2, riskFreeBetReturnType);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.value;
    }

    public final RiskFreeBetReturnType component3() {
        return this.returnType;
    }

    public final RiskFreeBetBetRequirement copy(String str, String str2, RiskFreeBetReturnType riskFreeBetReturnType) {
        return new RiskFreeBetBetRequirement(str, str2, riskFreeBetReturnType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetBetRequirement) {
            RiskFreeBetBetRequirement riskFreeBetBetRequirement = (RiskFreeBetBetRequirement) obj;
            return Intrinsics.areEqual(this.name, riskFreeBetBetRequirement.name) && Intrinsics.areEqual(this.value, riskFreeBetBetRequirement.value) && this.returnType == riskFreeBetBetRequirement.returnType;
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        return hashCode2 + (riskFreeBetReturnType != null ? riskFreeBetReturnType.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.value;
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        return "RiskFreeBetBetRequirement(name=" + str + ", value=" + str2 + ", returnType=" + riskFreeBetReturnType + ")";
    }

    public RiskFreeBetBetRequirement(String str, String str2, RiskFreeBetReturnType riskFreeBetReturnType) {
        this.name = str;
        this.value = str2;
        this.returnType = riskFreeBetReturnType;
    }

    public /* synthetic */ RiskFreeBetBetRequirement(String str, String str2, RiskFreeBetReturnType riskFreeBetReturnType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : riskFreeBetReturnType);
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public final RiskFreeBetReturnType getReturnType() {
        return this.returnType;
    }
}

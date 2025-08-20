package com.softlabs.bet20.architecture.features.risk_free_bet.model;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetRequirements.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetSportRequirement;", "Ljava/io/Serializable;", "id", "", "name", "", "(JLjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetSportRequirement implements Serializable {
    public static final int $stable = 0;
    private final long id;
    private final String name;

    public static /* synthetic */ RiskFreeBetSportRequirement copy$default(RiskFreeBetSportRequirement riskFreeBetSportRequirement, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = riskFreeBetSportRequirement.id;
        }
        if ((i & 2) != 0) {
            str = riskFreeBetSportRequirement.name;
        }
        return riskFreeBetSportRequirement.copy(j, str);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final RiskFreeBetSportRequirement copy(long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RiskFreeBetSportRequirement(j, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetSportRequirement) {
            RiskFreeBetSportRequirement riskFreeBetSportRequirement = (RiskFreeBetSportRequirement) obj;
            return this.id == riskFreeBetSportRequirement.id && Intrinsics.areEqual(this.name, riskFreeBetSportRequirement.name);
        }
        return false;
    }

    public int hashCode() {
        return (EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode();
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        return "RiskFreeBetSportRequirement(id=" + j + ", name=" + str + ")";
    }

    public RiskFreeBetSportRequirement(long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }
}

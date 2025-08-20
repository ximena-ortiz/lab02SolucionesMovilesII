package com.softlabs.bet20.architecture.features.risk_free_bet.model;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetRequirements.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetEventRequirement;", "Ljava/io/Serializable;", "id", "", "name", "", "leagueName", GlobalKt.ARG_SPORT_ID, "(JLjava/lang/String;Ljava/lang/String;J)V", "getId", "()J", "getLeagueName", "()Ljava/lang/String;", "getName", "getSportId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetEventRequirement implements Serializable {
    public static final int $stable = 0;
    private final long id;
    private final String leagueName;
    private final String name;
    private final long sportId;

    public static /* synthetic */ RiskFreeBetEventRequirement copy$default(RiskFreeBetEventRequirement riskFreeBetEventRequirement, long j, String str, String str2, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = riskFreeBetEventRequirement.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = riskFreeBetEventRequirement.name;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = riskFreeBetEventRequirement.leagueName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j2 = riskFreeBetEventRequirement.sportId;
        }
        return riskFreeBetEventRequirement.copy(j3, str3, str4, j2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.leagueName;
    }

    public final long component4() {
        return this.sportId;
    }

    public final RiskFreeBetEventRequirement copy(long j, String name, String leagueName, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        return new RiskFreeBetEventRequirement(j, name, leagueName, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetEventRequirement) {
            RiskFreeBetEventRequirement riskFreeBetEventRequirement = (RiskFreeBetEventRequirement) obj;
            return this.id == riskFreeBetEventRequirement.id && Intrinsics.areEqual(this.name, riskFreeBetEventRequirement.name) && Intrinsics.areEqual(this.leagueName, riskFreeBetEventRequirement.leagueName) && this.sportId == riskFreeBetEventRequirement.sportId;
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.leagueName.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId);
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        String str2 = this.leagueName;
        long j2 = this.sportId;
        return "RiskFreeBetEventRequirement(id=" + j + ", name=" + str + ", leagueName=" + str2 + ", sportId=" + j2 + ")";
    }

    public RiskFreeBetEventRequirement(long j, String name, String leagueName, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        this.id = j;
        this.name = name;
        this.leagueName = leagueName;
        this.sportId = j2;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getLeagueName() {
        return this.leagueName;
    }

    public final long getSportId() {
        return this.sportId;
    }
}

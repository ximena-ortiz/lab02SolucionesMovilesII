package com.softlabs.bet20.architecture.features.risk_free_bet.model;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetRequirements.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetLeagueRequirement;", "Ljava/io/Serializable;", "id", "", "name", "", "image", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getImage", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetLeagueRequirement implements Serializable {
    public static final int $stable = 0;
    private final long id;
    private final String image;
    private final String name;

    public static /* synthetic */ RiskFreeBetLeagueRequirement copy$default(RiskFreeBetLeagueRequirement riskFreeBetLeagueRequirement, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = riskFreeBetLeagueRequirement.id;
        }
        if ((i & 2) != 0) {
            str = riskFreeBetLeagueRequirement.name;
        }
        if ((i & 4) != 0) {
            str2 = riskFreeBetLeagueRequirement.image;
        }
        return riskFreeBetLeagueRequirement.copy(j, str, str2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.image;
    }

    public final RiskFreeBetLeagueRequirement copy(long j, String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RiskFreeBetLeagueRequirement(j, name, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetLeagueRequirement) {
            RiskFreeBetLeagueRequirement riskFreeBetLeagueRequirement = (RiskFreeBetLeagueRequirement) obj;
            return this.id == riskFreeBetLeagueRequirement.id && Intrinsics.areEqual(this.name, riskFreeBetLeagueRequirement.name) && Intrinsics.areEqual(this.image, riskFreeBetLeagueRequirement.image);
        }
        return false;
    }

    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.image;
        return m + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        String str2 = this.image;
        return "RiskFreeBetLeagueRequirement(id=" + j + ", name=" + str + ", image=" + str2 + ")";
    }

    public RiskFreeBetLeagueRequirement(long j, String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.image = str;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getImage() {
        return this.image;
    }
}

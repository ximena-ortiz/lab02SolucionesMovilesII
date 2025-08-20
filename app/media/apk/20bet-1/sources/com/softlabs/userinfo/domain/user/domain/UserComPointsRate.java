package com.softlabs.userinfo.domain.user.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserComPointsRate;", "", "comPointSportRate", "", "comPointCasinoRate", "(DD)V", "getComPointCasinoRate", "()D", "getComPointSportRate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserComPointsRate {
    private final double comPointCasinoRate;
    private final double comPointSportRate;

    public static /* synthetic */ UserComPointsRate copy$default(UserComPointsRate userComPointsRate, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = userComPointsRate.comPointSportRate;
        }
        if ((i & 2) != 0) {
            d2 = userComPointsRate.comPointCasinoRate;
        }
        return userComPointsRate.copy(d, d2);
    }

    public final double component1() {
        return this.comPointSportRate;
    }

    public final double component2() {
        return this.comPointCasinoRate;
    }

    public final UserComPointsRate copy(double d, double d2) {
        return new UserComPointsRate(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserComPointsRate) {
            UserComPointsRate userComPointsRate = (UserComPointsRate) obj;
            return Double.compare(this.comPointSportRate, userComPointsRate.comPointSportRate) == 0 && Double.compare(this.comPointCasinoRate, userComPointsRate.comPointCasinoRate) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (EventListDomainData$$ExternalSyntheticBackport0.m(this.comPointSportRate) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.comPointCasinoRate);
    }

    public String toString() {
        double d = this.comPointSportRate;
        double d2 = this.comPointCasinoRate;
        return "UserComPointsRate(comPointSportRate=" + d + ", comPointCasinoRate=" + d2 + ")";
    }

    public UserComPointsRate(double d, double d2) {
        this.comPointSportRate = d;
        this.comPointCasinoRate = d2;
    }

    public final double getComPointSportRate() {
        return this.comPointSportRate;
    }

    public final double getComPointCasinoRate() {
        return this.comPointCasinoRate;
    }
}

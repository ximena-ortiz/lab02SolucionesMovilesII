package com.softlabs.userinfo.domain.user.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "", "userComPointsAmount", "Lcom/softlabs/userinfo/domain/user/domain/UserComPointsAmount;", "userComPointsRate", "Lcom/softlabs/userinfo/domain/user/domain/UserComPointsRate;", "(Lcom/softlabs/userinfo/domain/user/domain/UserComPointsAmount;Lcom/softlabs/userinfo/domain/user/domain/UserComPointsRate;)V", "getUserComPointsAmount", "()Lcom/softlabs/userinfo/domain/user/domain/UserComPointsAmount;", "getUserComPointsRate", "()Lcom/softlabs/userinfo/domain/user/domain/UserComPointsRate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserComPointsData {
    private final UserComPointsAmount userComPointsAmount;
    private final UserComPointsRate userComPointsRate;

    public static /* synthetic */ UserComPointsData copy$default(UserComPointsData userComPointsData, UserComPointsAmount userComPointsAmount, UserComPointsRate userComPointsRate, int i, Object obj) {
        if ((i & 1) != 0) {
            userComPointsAmount = userComPointsData.userComPointsAmount;
        }
        if ((i & 2) != 0) {
            userComPointsRate = userComPointsData.userComPointsRate;
        }
        return userComPointsData.copy(userComPointsAmount, userComPointsRate);
    }

    public final UserComPointsAmount component1() {
        return this.userComPointsAmount;
    }

    public final UserComPointsRate component2() {
        return this.userComPointsRate;
    }

    public final UserComPointsData copy(UserComPointsAmount userComPointsAmount, UserComPointsRate userComPointsRate) {
        Intrinsics.checkNotNullParameter(userComPointsAmount, "userComPointsAmount");
        Intrinsics.checkNotNullParameter(userComPointsRate, "userComPointsRate");
        return new UserComPointsData(userComPointsAmount, userComPointsRate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserComPointsData) {
            UserComPointsData userComPointsData = (UserComPointsData) obj;
            return Intrinsics.areEqual(this.userComPointsAmount, userComPointsData.userComPointsAmount) && Intrinsics.areEqual(this.userComPointsRate, userComPointsData.userComPointsRate);
        }
        return false;
    }

    public int hashCode() {
        return (this.userComPointsAmount.hashCode() * 31) + this.userComPointsRate.hashCode();
    }

    public String toString() {
        UserComPointsAmount userComPointsAmount = this.userComPointsAmount;
        UserComPointsRate userComPointsRate = this.userComPointsRate;
        return "UserComPointsData(userComPointsAmount=" + userComPointsAmount + ", userComPointsRate=" + userComPointsRate + ")";
    }

    public UserComPointsData(UserComPointsAmount userComPointsAmount, UserComPointsRate userComPointsRate) {
        Intrinsics.checkNotNullParameter(userComPointsAmount, "userComPointsAmount");
        Intrinsics.checkNotNullParameter(userComPointsRate, "userComPointsRate");
        this.userComPointsAmount = userComPointsAmount;
        this.userComPointsRate = userComPointsRate;
    }

    public final UserComPointsAmount getUserComPointsAmount() {
        return this.userComPointsAmount;
    }

    public final UserComPointsRate getUserComPointsRate() {
        return this.userComPointsRate;
    }
}

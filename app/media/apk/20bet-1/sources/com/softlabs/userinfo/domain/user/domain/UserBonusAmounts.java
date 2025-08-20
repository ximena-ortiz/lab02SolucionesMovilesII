package com.softlabs.userinfo.domain.user.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;", "", "sportBonusAmount", "", "sportBonusCount", "", "casinoBonusAmount", "casinoBonusCount", "(Ljava/lang/String;ILjava/lang/String;I)V", "getCasinoBonusAmount", "()Ljava/lang/String;", "getCasinoBonusCount", "()I", "getSportBonusAmount", "getSportBonusCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserBonusAmounts {
    private final String casinoBonusAmount;
    private final int casinoBonusCount;
    private final String sportBonusAmount;
    private final int sportBonusCount;

    public static /* synthetic */ UserBonusAmounts copy$default(UserBonusAmounts userBonusAmounts, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = userBonusAmounts.sportBonusAmount;
        }
        if ((i3 & 2) != 0) {
            i = userBonusAmounts.sportBonusCount;
        }
        if ((i3 & 4) != 0) {
            str2 = userBonusAmounts.casinoBonusAmount;
        }
        if ((i3 & 8) != 0) {
            i2 = userBonusAmounts.casinoBonusCount;
        }
        return userBonusAmounts.copy(str, i, str2, i2);
    }

    public final String component1() {
        return this.sportBonusAmount;
    }

    public final int component2() {
        return this.sportBonusCount;
    }

    public final String component3() {
        return this.casinoBonusAmount;
    }

    public final int component4() {
        return this.casinoBonusCount;
    }

    public final UserBonusAmounts copy(String sportBonusAmount, int i, String casinoBonusAmount, int i2) {
        Intrinsics.checkNotNullParameter(sportBonusAmount, "sportBonusAmount");
        Intrinsics.checkNotNullParameter(casinoBonusAmount, "casinoBonusAmount");
        return new UserBonusAmounts(sportBonusAmount, i, casinoBonusAmount, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserBonusAmounts) {
            UserBonusAmounts userBonusAmounts = (UserBonusAmounts) obj;
            return Intrinsics.areEqual(this.sportBonusAmount, userBonusAmounts.sportBonusAmount) && this.sportBonusCount == userBonusAmounts.sportBonusCount && Intrinsics.areEqual(this.casinoBonusAmount, userBonusAmounts.casinoBonusAmount) && this.casinoBonusCount == userBonusAmounts.casinoBonusCount;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.sportBonusAmount.hashCode() * 31) + this.sportBonusCount) * 31) + this.casinoBonusAmount.hashCode()) * 31) + this.casinoBonusCount;
    }

    public String toString() {
        String str = this.sportBonusAmount;
        int i = this.sportBonusCount;
        String str2 = this.casinoBonusAmount;
        int i2 = this.casinoBonusCount;
        return "UserBonusAmounts(sportBonusAmount=" + str + ", sportBonusCount=" + i + ", casinoBonusAmount=" + str2 + ", casinoBonusCount=" + i2 + ")";
    }

    public UserBonusAmounts(String sportBonusAmount, int i, String casinoBonusAmount, int i2) {
        Intrinsics.checkNotNullParameter(sportBonusAmount, "sportBonusAmount");
        Intrinsics.checkNotNullParameter(casinoBonusAmount, "casinoBonusAmount");
        this.sportBonusAmount = sportBonusAmount;
        this.sportBonusCount = i;
        this.casinoBonusAmount = casinoBonusAmount;
        this.casinoBonusCount = i2;
    }

    public final String getSportBonusAmount() {
        return this.sportBonusAmount;
    }

    public final int getSportBonusCount() {
        return this.sportBonusCount;
    }

    public final String getCasinoBonusAmount() {
        return this.casinoBonusAmount;
    }

    public final int getCasinoBonusCount() {
        return this.casinoBonusCount;
    }
}

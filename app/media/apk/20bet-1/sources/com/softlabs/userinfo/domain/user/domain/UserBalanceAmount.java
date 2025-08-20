package com.softlabs.userinfo.domain.user.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "", "balance", "", "(Ljava/lang/String;)V", "getBalance", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserBalanceAmount {
    private final String balance;

    public static /* synthetic */ UserBalanceAmount copy$default(UserBalanceAmount userBalanceAmount, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userBalanceAmount.balance;
        }
        return userBalanceAmount.copy(str);
    }

    public final String component1() {
        return this.balance;
    }

    public final UserBalanceAmount copy(String balance) {
        Intrinsics.checkNotNullParameter(balance, "balance");
        return new UserBalanceAmount(balance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserBalanceAmount) && Intrinsics.areEqual(this.balance, ((UserBalanceAmount) obj).balance);
    }

    public int hashCode() {
        return this.balance.hashCode();
    }

    public String toString() {
        String str = this.balance;
        return "UserBalanceAmount(balance=" + str + ")";
    }

    public UserBalanceAmount(String balance) {
        Intrinsics.checkNotNullParameter(balance, "balance");
        this.balance = balance;
    }

    public final String getBalance() {
        return this.balance;
    }
}

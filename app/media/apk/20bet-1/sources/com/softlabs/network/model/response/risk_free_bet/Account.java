package com.softlabs.network.model.response.risk_free_bet;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/response/risk_free_bet/Account;", "", "id", "", "currency", "", "(ILjava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Account {
    @SerializedName("currency")
    private final String currency;
    @SerializedName("id")
    private final int id;

    public static /* synthetic */ Account copy$default(Account account, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = account.id;
        }
        if ((i2 & 2) != 0) {
            str = account.currency;
        }
        return account.copy(i, str);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.currency;
    }

    public final Account copy(int i, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Account(i, currency);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Account) {
            Account account = (Account) obj;
            return this.id == account.id && Intrinsics.areEqual(this.currency, account.currency);
        }
        return false;
    }

    public int hashCode() {
        return (this.id * 31) + this.currency.hashCode();
    }

    public String toString() {
        int i = this.id;
        String str = this.currency;
        return "Account(id=" + i + ", currency=" + str + ")";
    }

    public Account(int i, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.id = i;
        this.currency = currency;
    }

    public final int getId() {
        return this.id;
    }

    public final String getCurrency() {
        return this.currency;
    }
}

package com.softlabs.network.model.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/softlabs/network/model/response/Cashout;", "", "amount", "", "errorCode", "", "errorMessage", "", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;)Lcom/softlabs/network/model/response/Cashout;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Cashout {
    private final Float amount;
    private final Integer errorCode;
    private final String errorMessage;

    public static /* synthetic */ Cashout copy$default(Cashout cashout, Float f, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cashout.amount;
        }
        if ((i & 2) != 0) {
            num = cashout.errorCode;
        }
        if ((i & 4) != 0) {
            str = cashout.errorMessage;
        }
        return cashout.copy(f, num, str);
    }

    public final Float component1() {
        return this.amount;
    }

    public final Integer component2() {
        return this.errorCode;
    }

    public final String component3() {
        return this.errorMessage;
    }

    public final Cashout copy(Float f, Integer num, String str) {
        return new Cashout(f, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Cashout) {
            Cashout cashout = (Cashout) obj;
            return Intrinsics.areEqual((Object) this.amount, (Object) cashout.amount) && Intrinsics.areEqual(this.errorCode, cashout.errorCode) && Intrinsics.areEqual(this.errorMessage, cashout.errorMessage);
        }
        return false;
    }

    public int hashCode() {
        Float f = this.amount;
        int hashCode = (f == null ? 0 : f.hashCode()) * 31;
        Integer num = this.errorCode;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.errorMessage;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Float f = this.amount;
        Integer num = this.errorCode;
        String str = this.errorMessage;
        return "Cashout(amount=" + f + ", errorCode=" + num + ", errorMessage=" + str + ")";
    }

    public Cashout(Float f, Integer num, String str) {
        this.amount = f;
        this.errorCode = num;
        this.errorMessage = str;
    }

    public final Float getAmount() {
        return this.amount;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}

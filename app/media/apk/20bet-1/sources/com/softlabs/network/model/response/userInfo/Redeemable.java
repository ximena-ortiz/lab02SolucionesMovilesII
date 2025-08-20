package com.softlabs.network.model.response.userInfo;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003J=\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR1\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/Redeemable;", "", "amount", "", "rates", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "(ILjava/util/HashMap;)V", "getAmount", "()I", "getRates", "()Ljava/util/HashMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Redeemable {
    private final int amount;
    private final HashMap<String, Double> rates;

    public Redeemable() {
        this(0, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Redeemable copy$default(Redeemable redeemable, int i, HashMap hashMap, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = redeemable.amount;
        }
        if ((i2 & 2) != 0) {
            hashMap = redeemable.rates;
        }
        return redeemable.copy(i, hashMap);
    }

    public final int component1() {
        return this.amount;
    }

    public final HashMap<String, Double> component2() {
        return this.rates;
    }

    public final Redeemable copy(int i, HashMap<String, Double> hashMap) {
        return new Redeemable(i, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Redeemable) {
            Redeemable redeemable = (Redeemable) obj;
            return this.amount == redeemable.amount && Intrinsics.areEqual(this.rates, redeemable.rates);
        }
        return false;
    }

    public int hashCode() {
        int i = this.amount * 31;
        HashMap<String, Double> hashMap = this.rates;
        return i + (hashMap == null ? 0 : hashMap.hashCode());
    }

    public String toString() {
        int i = this.amount;
        HashMap<String, Double> hashMap = this.rates;
        return "Redeemable(amount=" + i + ", rates=" + hashMap + ")";
    }

    public Redeemable(int i, HashMap<String, Double> hashMap) {
        this.amount = i;
        this.rates = hashMap;
    }

    public /* synthetic */ Redeemable(int i, HashMap hashMap, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : hashMap);
    }

    public final int getAmount() {
        return this.amount;
    }

    public final HashMap<String, Double> getRates() {
        return this.rates;
    }
}

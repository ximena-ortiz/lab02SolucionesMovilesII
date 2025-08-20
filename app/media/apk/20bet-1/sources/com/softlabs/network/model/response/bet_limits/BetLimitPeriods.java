package com.softlabs.network.model.response.bet_limits;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitPeriods.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012.\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007¢\u0006\u0002\u0010\bJ1\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007HÆ\u0003J;\u0010\f\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R9\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/response/bet_limits/BetLimitPeriods;", "", FirebaseAnalytics.Param.ITEMS, "Ljava/util/HashMap;", "", "", "Lcom/softlabs/network/model/response/bet_limits/BetLimitItem;", "Lkotlin/collections/HashMap;", "(Ljava/util/HashMap;)V", "getItems", "()Ljava/util/HashMap;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitPeriods {
    private final HashMap<String, List<BetLimitItem>> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BetLimitPeriods copy$default(BetLimitPeriods betLimitPeriods, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = betLimitPeriods.items;
        }
        return betLimitPeriods.copy(hashMap);
    }

    public final HashMap<String, List<BetLimitItem>> component1() {
        return this.items;
    }

    public final BetLimitPeriods copy(HashMap<String, List<BetLimitItem>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new BetLimitPeriods(items);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BetLimitPeriods) && Intrinsics.areEqual(this.items, ((BetLimitPeriods) obj).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        HashMap<String, List<BetLimitItem>> hashMap = this.items;
        return "BetLimitPeriods(items=" + hashMap + ")";
    }

    public BetLimitPeriods(HashMap<String, List<BetLimitItem>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public final HashMap<String, List<BetLimitItem>> getItems() {
        return this.items;
    }
}

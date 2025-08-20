package com.softlabs.network.model.response.bet_limits;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitConfigurations.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0002\u0010\u0007J%\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J/\u0010\u000b\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/softlabs/network/model/response/bet_limits/BetLimitConfigurations;", "", "limits", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "(Ljava/util/HashMap;)V", "getLimits", "()Ljava/util/HashMap;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitConfigurations {
    private final HashMap<String, Boolean> limits;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BetLimitConfigurations copy$default(BetLimitConfigurations betLimitConfigurations, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = betLimitConfigurations.limits;
        }
        return betLimitConfigurations.copy(hashMap);
    }

    public final HashMap<String, Boolean> component1() {
        return this.limits;
    }

    public final BetLimitConfigurations copy(HashMap<String, Boolean> limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        return new BetLimitConfigurations(limits);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BetLimitConfigurations) && Intrinsics.areEqual(this.limits, ((BetLimitConfigurations) obj).limits);
    }

    public int hashCode() {
        return this.limits.hashCode();
    }

    public String toString() {
        HashMap<String, Boolean> hashMap = this.limits;
        return "BetLimitConfigurations(limits=" + hashMap + ")";
    }

    public BetLimitConfigurations(HashMap<String, Boolean> limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.limits = limits;
    }

    public final HashMap<String, Boolean> getLimits() {
        return this.limits;
    }
}

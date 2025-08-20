package com.softlabs.network.model.response.configurations;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigRegistration.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J%\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/softlabs/network/model/response/configurations/LimitsItem;", "", "text", "", "defaultAmount", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getDefaultAmount", "()Ljava/util/HashMap;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LimitsItem {
    private final HashMap<String, Long> defaultAmount;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LimitsItem copy$default(LimitsItem limitsItem, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = limitsItem.text;
        }
        if ((i & 2) != 0) {
            hashMap = limitsItem.defaultAmount;
        }
        return limitsItem.copy(str, hashMap);
    }

    public final String component1() {
        return this.text;
    }

    public final HashMap<String, Long> component2() {
        return this.defaultAmount;
    }

    public final LimitsItem copy(String text, HashMap<String, Long> defaultAmount) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(defaultAmount, "defaultAmount");
        return new LimitsItem(text, defaultAmount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LimitsItem) {
            LimitsItem limitsItem = (LimitsItem) obj;
            return Intrinsics.areEqual(this.text, limitsItem.text) && Intrinsics.areEqual(this.defaultAmount, limitsItem.defaultAmount);
        }
        return false;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.defaultAmount.hashCode();
    }

    public String toString() {
        String str = this.text;
        HashMap<String, Long> hashMap = this.defaultAmount;
        return "LimitsItem(text=" + str + ", defaultAmount=" + hashMap + ")";
    }

    public LimitsItem(String text, HashMap<String, Long> defaultAmount) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(defaultAmount, "defaultAmount");
        this.text = text;
        this.defaultAmount = defaultAmount;
    }

    public final String getText() {
        return this.text;
    }

    public final HashMap<String, Long> getDefaultAmount() {
        return this.defaultAmount;
    }
}

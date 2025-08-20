package com.softlabs.network.model.response.coupon;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0002\u0010\u0007J%\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J/\u0010\u000b\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/coupon/EventResultDto;", "", "result", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/coupon/ResultItem;", "Lkotlin/collections/HashMap;", "(Ljava/util/HashMap;)V", "getResult", "()Ljava/util/HashMap;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventResultDto {
    private final HashMap<String, ResultItem> result;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventResultDto copy$default(EventResultDto eventResultDto, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = eventResultDto.result;
        }
        return eventResultDto.copy(hashMap);
    }

    public final HashMap<String, ResultItem> component1() {
        return this.result;
    }

    public final EventResultDto copy(HashMap<String, ResultItem> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new EventResultDto(result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventResultDto) && Intrinsics.areEqual(this.result, ((EventResultDto) obj).result);
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    public String toString() {
        HashMap<String, ResultItem> hashMap = this.result;
        return "EventResultDto(result=" + hashMap + ")";
    }

    public EventResultDto(HashMap<String, ResultItem> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    public final HashMap<String, ResultItem> getResult() {
        return this.result;
    }
}

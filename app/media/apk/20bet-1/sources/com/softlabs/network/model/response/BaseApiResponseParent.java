package com.softlabs.network.model.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: BaseApiResponse.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponseParent;", "", "apiErrorCode", "", "(Ljava/lang/Integer;)V", "getApiErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public class BaseApiResponseParent {
    private final Integer apiErrorCode;

    public BaseApiResponseParent() {
        this(null, 1, null);
    }

    public BaseApiResponseParent(Integer num) {
        this.apiErrorCode = num;
    }

    public /* synthetic */ BaseApiResponseParent(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public final Integer getApiErrorCode() {
        return this.apiErrorCode;
    }
}

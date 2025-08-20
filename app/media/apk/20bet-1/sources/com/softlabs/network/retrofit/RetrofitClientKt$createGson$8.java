package com.softlabs.network.retrofit;

import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$8 extends FunctionReferenceImpl implements Function1<Integer, EventStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$8(Object obj) {
        super(1, obj, EventStatus.IdMap.class, "get", "get(I)Lcom/softlabs/network/model/response/events/EventStatus;", 0);
    }

    public final EventStatus invoke(int i) {
        return (EventStatus) ((EventStatus.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ EventStatus invoke(Integer num) {
        return invoke(num.intValue());
    }
}

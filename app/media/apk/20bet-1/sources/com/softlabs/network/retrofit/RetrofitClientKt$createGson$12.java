package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.MarketStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$12 extends FunctionReferenceImpl implements Function1<Integer, MarketStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$12(Object obj) {
        super(1, obj, MarketStatus.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/MarketStatus;", 0);
    }

    public final MarketStatus invoke(int i) {
        return (MarketStatus) ((MarketStatus.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ MarketStatus invoke(Integer num) {
        return invoke(num.intValue());
    }
}

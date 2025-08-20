package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$22 extends FunctionReferenceImpl implements Function1<Integer, RiskFreeBetReturnType> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$22(Object obj) {
        super(1, obj, RiskFreeBetReturnType.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", 0);
    }

    public final RiskFreeBetReturnType invoke(int i) {
        return (RiskFreeBetReturnType) ((RiskFreeBetReturnType.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ RiskFreeBetReturnType invoke(Integer num) {
        return invoke(num.intValue());
    }
}

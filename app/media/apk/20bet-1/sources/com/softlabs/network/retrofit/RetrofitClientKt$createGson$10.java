package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.OutcomeType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$10 extends FunctionReferenceImpl implements Function1<Integer, OutcomeType> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$10(Object obj) {
        super(1, obj, OutcomeType.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/OutcomeType;", 0);
    }

    public final OutcomeType invoke(int i) {
        return (OutcomeType) ((OutcomeType.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ OutcomeType invoke(Integer num) {
        return invoke(num.intValue());
    }
}

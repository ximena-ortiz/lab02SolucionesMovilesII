package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.CheckPinCodeState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$6 extends FunctionReferenceImpl implements Function1<Integer, CheckPinCodeState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$6(Object obj) {
        super(1, obj, CheckPinCodeState.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/CheckPinCodeState;", 0);
    }

    public final CheckPinCodeState invoke(int i) {
        return (CheckPinCodeState) ((CheckPinCodeState.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CheckPinCodeState invoke(Integer num) {
        return invoke(num.intValue());
    }
}

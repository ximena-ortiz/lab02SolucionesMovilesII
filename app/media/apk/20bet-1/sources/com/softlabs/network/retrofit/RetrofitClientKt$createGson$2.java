package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.ServerResponseStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$2 extends FunctionReferenceImpl implements Function1<String, ServerResponseStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$2(Object obj) {
        super(1, obj, ServerResponseStatus.IdMap.class, "get", "get(Ljava/lang/String;)Lcom/softlabs/core/domain/enums/ServerResponseStatus;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ServerResponseStatus invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (ServerResponseStatus) ((ServerResponseStatus.IdMap) this.receiver).get((Object) p0);
    }
}

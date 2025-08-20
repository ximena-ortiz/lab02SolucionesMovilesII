package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$18 extends FunctionReferenceImpl implements Function1<String, ForecastHistoryStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$18(Object obj) {
        super(1, obj, ForecastHistoryStatus.statusMap.class, "get", "get(Ljava/lang/String;)Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ForecastHistoryStatus invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (ForecastHistoryStatus) ((ForecastHistoryStatus.statusMap) this.receiver).get((Object) p0);
    }
}

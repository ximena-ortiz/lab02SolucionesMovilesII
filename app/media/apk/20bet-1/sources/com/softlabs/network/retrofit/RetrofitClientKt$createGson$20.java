package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.ForecastOutcomeHistoryStatus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$20 extends FunctionReferenceImpl implements Function1<String, ForecastOutcomeHistoryStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$20(Object obj) {
        super(1, obj, ForecastOutcomeHistoryStatus.statusMap.class, "get", "get(Ljava/lang/String;)Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ForecastOutcomeHistoryStatus invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (ForecastOutcomeHistoryStatus) ((ForecastOutcomeHistoryStatus.statusMap) this.receiver).get((Object) p0);
    }
}

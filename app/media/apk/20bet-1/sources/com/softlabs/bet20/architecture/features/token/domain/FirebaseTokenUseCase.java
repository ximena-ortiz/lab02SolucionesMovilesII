package com.softlabs.bet20.architecture.features.token.domain;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: FirebaseTokenUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/token/domain/FirebaseTokenUseCase;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bTagFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getBTagFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "firebaseTokenFlow", "getFirebaseTokenFlow", "tokenHelperError", "getTokenHelperError", "saveTokenFromFirebase", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBTag", "bTag", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FirebaseTokenUseCase {
    public static final int $stable = 8;
    private final MutableStateFlow<String> bTagFlow;
    private final Context context;
    private final MutableStateFlow<String> firebaseTokenFlow;
    private final MutableStateFlow<String> tokenHelperError;

    public FirebaseTokenUseCase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.bTagFlow = StateFlowKt.MutableStateFlow("");
        this.firebaseTokenFlow = StateFlowKt.MutableStateFlow("");
        this.tokenHelperError = StateFlowKt.MutableStateFlow(null);
    }

    public final MutableStateFlow<String> getBTagFlow() {
        return this.bTagFlow;
    }

    public final MutableStateFlow<String> getFirebaseTokenFlow() {
        return this.firebaseTokenFlow;
    }

    public final MutableStateFlow<String> getTokenHelperError() {
        return this.tokenHelperError;
    }

    public final Object saveTokenFromFirebase(Continuation<? super Unit> continuation) {
        Flow retry$default;
        retry$default = FlowKt__ErrorsKt.retry$default(FlowKt.flow(new FirebaseTokenUseCase$saveTokenFromFirebase$2(this, null)), 0L, new FirebaseTokenUseCase$saveTokenFromFirebase$3(null), 1, null);
        Object collect = FlowKt.collect(retry$default, continuation);
        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }

    public final void setBTag(String bTag) {
        Intrinsics.checkNotNullParameter(bTag, "bTag");
        this.bTagFlow.setValue(bTag);
    }
}

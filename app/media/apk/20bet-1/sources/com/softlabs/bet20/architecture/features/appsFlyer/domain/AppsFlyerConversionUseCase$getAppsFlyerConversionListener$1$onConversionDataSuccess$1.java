package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: AppsFlyerConversionUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.appsFlyer.domain.AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1", f = "AppsFlyerConversionUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppsFlyerStorageModel $combinedData;
    int label;
    final /* synthetic */ AppsFlyerConversionUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1(AppsFlyerConversionUseCase appsFlyerConversionUseCase, AppsFlyerStorageModel appsFlyerStorageModel, Continuation<? super AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = appsFlyerConversionUseCase;
        this.$combinedData = appsFlyerStorageModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1(this.this$0, this.$combinedData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppsFlyerConversionUseCase$getAppsFlyerConversionListener$1$onConversionDataSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.loadBtag(this.$combinedData);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

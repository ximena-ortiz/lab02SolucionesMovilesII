package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppsFlyerConversionUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.appsFlyer.domain.AppsFlyerConversionUseCase$loadBtag$1", f = "AppsFlyerConversionUseCase.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AppsFlyerConversionUseCase$loadBtag$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppsFlyerStorageModel $properties;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppsFlyerConversionUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerConversionUseCase$loadBtag$1(AppsFlyerConversionUseCase appsFlyerConversionUseCase, AppsFlyerStorageModel appsFlyerStorageModel, Continuation<? super AppsFlyerConversionUseCase$loadBtag$1> continuation) {
        super(2, continuation);
        this.this$0 = appsFlyerConversionUseCase;
        this.$properties = appsFlyerStorageModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppsFlyerConversionUseCase$loadBtag$1 appsFlyerConversionUseCase$loadBtag$1 = new AppsFlyerConversionUseCase$loadBtag$1(this.this$0, this.$properties, continuation);
        appsFlyerConversionUseCase$loadBtag$1.L$0 = obj;
        return appsFlyerConversionUseCase$loadBtag$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppsFlyerConversionUseCase$loadBtag$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppsFlyerLoadUseCase appsFlyerLoadUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AppsFlyerConversionUseCase appsFlyerConversionUseCase = this.this$0;
                AppsFlyerStorageModel appsFlyerStorageModel = this.$properties;
                Result.Companion companion = Result.Companion;
                appsFlyerLoadUseCase = appsFlyerConversionUseCase.loadUseCase;
                String pid = appsFlyerStorageModel.getPid();
                String bid = appsFlyerStorageModel.getBid();
                String lPid = appsFlyerStorageModel.getLPid();
                this.label = 1;
                obj = appsFlyerLoadUseCase.loadBtag(pid, bid, lPid, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            Result.m7703constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}

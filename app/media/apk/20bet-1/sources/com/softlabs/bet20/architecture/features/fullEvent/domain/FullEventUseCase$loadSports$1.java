package com.softlabs.bet20.architecture.features.fullEvent.domain;

import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRepository;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.bet20.model.common.SportData;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase$loadSports$1", f = "FullEventUseCase.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventUseCase$loadSports$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$loadSports$1(FullEventUseCase fullEventUseCase, Continuation<? super FullEventUseCase$loadSports$1> continuation) {
        super(2, continuation);
        this.this$0 = fullEventUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullEventUseCase$loadSports$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullEventUseCase$loadSports$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FullEventRepository fullEventRepository;
        AppLanguageManager appLanguageManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fullEventRepository = this.this$0.repository;
            appLanguageManager = this.this$0.appLanguageManager;
            this.label = 1;
            obj = fullEventRepository.getSports(appLanguageManager.getCurrentAppLanguageSynchronously().getLang(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (!(apiResult instanceof ApiResult.Success)) {
            if (apiResult instanceof ApiResult.Error) {
                this.this$0.getErrorMessage().setValue(((ApiResult.Error) apiResult).getMessage());
            }
        } else {
            FullEventUseCase fullEventUseCase = this.this$0;
            for (Sport sport : ((SportData) ((ApiResult.Success) apiResult).getValue()).getData()) {
                fullEventUseCase.getSportsFlow().getValue().put(Boxing.boxLong(sport.getId()), sport);
            }
        }
        return Unit.INSTANCE;
    }
}

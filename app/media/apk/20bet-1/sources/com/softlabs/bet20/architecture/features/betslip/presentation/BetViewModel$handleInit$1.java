package com.softlabs.bet20.architecture.features.betslip.presentation;

import com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl;
import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import com.softlabs.domain.userConfiguration.UserConfigurationManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$handleInit$1", f = "BetViewModel.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetViewModel$handleInit$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetViewModel$handleInit$1(BetViewModel betViewModel, Continuation<? super BetViewModel$handleInit$1> continuation) {
        super(1, continuation);
        this.this$0 = betViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BetViewModel$handleInit$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BetViewModel$handleInit$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        UserConfigurationManager userConfigurationManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BetViewModel betViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                userConfigurationManager = betViewModel.userConfigurationManager;
                this.label = 1;
                obj = userConfigurationManager.getUserConfiguration(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            if (!((UserConfigurationEntity) obj).isBetSharingEnabled() || !FeaturesControl.Companion.getBetShareFutureEnabled()) {
                z = false;
            }
            m7703constructorimpl = Result.m7703constructorimpl(Boxing.boxBoolean(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        BetViewModel betViewModel2 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            betViewModel2.getBetSharingEnabledLiveData().postValue(Boxing.boxBoolean(((Boolean) m7703constructorimpl).booleanValue()));
        }
        BetViewModel betViewModel3 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            betViewModel3.getBetSharingEnabledLiveData().postValue(Boxing.boxBoolean(FeaturesControl.Companion.getBetShareFutureEnabled()));
            Timber.Forest.e(m7706exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}

package com.softlabs.bet20.architecture.features.my_bets.presentation;

import com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsContract;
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
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MyBetsComposeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsComposeViewModel$handleInit$1", f = "MyBetsComposeViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MyBetsComposeViewModel$handleInit$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MyBetsComposeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBetsComposeViewModel$handleInit$1(MyBetsComposeViewModel myBetsComposeViewModel, Continuation<? super MyBetsComposeViewModel$handleInit$1> continuation) {
        super(1, continuation);
        this.this$0 = myBetsComposeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MyBetsComposeViewModel$handleInit$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MyBetsComposeViewModel$handleInit$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MyBetsComposeViewModel myBetsComposeViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                userConfigurationManager = myBetsComposeViewModel.userConfigurationManager;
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
        MyBetsComposeViewModel myBetsComposeViewModel2 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            final boolean booleanValue = ((Boolean) m7703constructorimpl).booleanValue();
            myBetsComposeViewModel2.setState(new Function1<MyBetsContract.State, MyBetsContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsComposeViewModel$handleInit$1$2$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final MyBetsContract.State invoke(MyBetsContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return MyBetsContract.State.copy$default(setState, false, null, 0, null, false, booleanValue, 31, null);
                }
            });
        }
        MyBetsComposeViewModel myBetsComposeViewModel3 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            myBetsComposeViewModel3.setState(new Function1<MyBetsContract.State, MyBetsContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsComposeViewModel$handleInit$1$3$1
                @Override // kotlin.jvm.functions.Function1
                public final MyBetsContract.State invoke(MyBetsContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return MyBetsContract.State.copy$default(setState, false, null, 0, null, false, FeaturesControl.Companion.getBetShareFutureEnabled(), 31, null);
                }
            });
            Timber.Forest.e(m7706exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}

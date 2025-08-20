package com.softlabs.bet20.architecture.core.common.base;

import android.view.ViewGroup;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.common.base.BaseActivity$initWarningBalloonSnack$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BaseActivity$initWarningBalloonSnack$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BalloonSnack.LengthOfBalloonSnack $duration;
    final /* synthetic */ BalloonSnack.BalloonIcon $icon;
    final /* synthetic */ BalloonSnack.MessageResourceType $message;
    int label;
    final /* synthetic */ BaseActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActivity$initWarningBalloonSnack$1(BaseActivity baseActivity, BalloonSnack.MessageResourceType messageResourceType, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, Continuation<? super BaseActivity$initWarningBalloonSnack$1> continuation) {
        super(2, continuation);
        this.this$0 = baseActivity;
        this.$message = messageResourceType;
        this.$duration = lengthOfBalloonSnack;
        this.$icon = balloonIcon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseActivity$initWarningBalloonSnack$1(this.this$0, this.$message, this.$duration, this.$icon, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseActivity$initWarningBalloonSnack$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BalloonSnack balloonSnack;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            balloonSnack = this.this$0.getBalloonSnack();
            BalloonSnack.MessageResourceType messageResourceType = this.$message;
            BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack = this.$duration;
            ViewGroup mainSnackHolder = this.this$0.getMainSnackHolder();
            if (mainSnackHolder == null) {
                return Unit.INSTANCE;
            }
            balloonSnack.createBalloonWarningSnack(messageResourceType, lengthOfBalloonSnack, mainSnackHolder, this.$icon);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

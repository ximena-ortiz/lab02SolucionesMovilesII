package com.softlabs.core_ui.presentation.components.text;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FlyingText.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$1$1", f = "FlyingText.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FlyingTextKt$FlyingText$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $scaleTime;
    final /* synthetic */ MutableState<FlyingTextState> $state;
    final /* synthetic */ MutableState<Float> $stateScale;
    int label;

    /* compiled from: FlyingText.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlyingTextState.values().length];
            try {
                iArr[FlyingTextState.Show.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlyingTextState.Hide.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyingTextKt$FlyingText$1$1(MutableState<FlyingTextState> mutableState, MutableState<Float> mutableState2, int i, Continuation<? super FlyingTextKt$FlyingText$1$1> continuation) {
        super(2, continuation);
        this.$state = mutableState;
        this.$stateScale = mutableState2;
        this.$scaleTime = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlyingTextKt$FlyingText$1$1(this.$state, this.$stateScale, this.$scaleTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FlyingTextKt$FlyingText$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlyingTextState flyingTextState;
        Object FlyingText_6a0pyJM$scaleStates;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<FlyingTextState> mutableState = this.$state;
            int i2 = WhenMappings.$EnumSwitchMapping$0[mutableState.getValue().ordinal()];
            if (i2 == 1) {
                flyingTextState = FlyingTextState.Hide;
            } else if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            } else {
                flyingTextState = FlyingTextState.Show;
            }
            mutableState.setValue(flyingTextState);
            this.label = 1;
            FlyingText_6a0pyJM$scaleStates = FlyingTextKt.FlyingText_6a0pyJM$scaleStates(this.$stateScale, this.$scaleTime, this);
            if (FlyingText_6a0pyJM$scaleStates == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

package com.softlabs.bet20.architecture.features.risk_free_bet;

import android.app.Dialog;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RiskFreeBetRulesDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.risk_free_bet.RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1", f = "RiskFreeBetRulesDialog.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Float> $offsetY$delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RiskFreeBetRulesDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1(RiskFreeBetRulesDialog riskFreeBetRulesDialog, MutableState<Float> mutableState, Continuation<? super RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1> continuation) {
        super(2, continuation);
        this.this$0 = riskFreeBetRulesDialog;
        this.$offsetY$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1 riskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1 = new RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1(this.this$0, this.$offsetY$delegate, continuation);
        riskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1.L$0 = obj;
        return riskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final RiskFreeBetRulesDialog riskFreeBetRulesDialog = this.this$0;
            final MutableState<Float> mutableState = this.$offsetY$delegate;
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures$default((PointerInputScope) this.L$0, null, null, null, new Function2<PointerInputChange, Offset, Unit>() { // from class: com.softlabs.bet20.architecture.features.risk_free_bet.RiskFreeBetRulesDialog$RiskFreeBetRulesContent$1$dragHandler$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Offset offset) {
                    m7043invokeUv8p0NA(pointerInputChange, offset.m2804unboximpl());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-Uv8p0NA  reason: not valid java name */
                public final void m7043invokeUv8p0NA(PointerInputChange change, long j) {
                    float RiskFreeBetRulesContent$lambda$8$lambda$2;
                    Dialog dialog;
                    Intrinsics.checkNotNullParameter(change, "change");
                    change.consume();
                    if (Offset.m2795getYimpl(j) > 20.0f && (dialog = RiskFreeBetRulesDialog.this.getDialog()) != null) {
                        dialog.dismiss();
                    }
                    MutableState<Float> mutableState2 = mutableState;
                    RiskFreeBetRulesContent$lambda$8$lambda$2 = RiskFreeBetRulesDialog.RiskFreeBetRulesContent$lambda$8$lambda$2(mutableState2);
                    RiskFreeBetRulesDialog.RiskFreeBetRulesContent$lambda$8$lambda$3(mutableState2, RiskFreeBetRulesContent$lambda$8$lambda$2 + Offset.m2795getYimpl(j));
                }
            }, this, 7, null) == coroutine_suspended) {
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

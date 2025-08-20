package com.softlabs.bet20.architecture.features.bet_share;

import android.app.Dialog;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.bet_share.BetShareContract;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
/* compiled from: BetShareDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$1", f = "BetShareDialog.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class BetShareDialog$onCreateView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BetShareDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetShareDialog$onCreateView$1(BetShareDialog betShareDialog, Continuation<? super BetShareDialog$onCreateView$1> continuation) {
        super(2, continuation);
        this.this$0 = betShareDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BetShareDialog$onCreateView$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetShareDialog$onCreateView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BetShareViewModel viewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            viewModel = this.this$0.getViewModel();
            Flow<BetShareContract.Effect> effect = viewModel.getEffect();
            final BetShareDialog betShareDialog = this.this$0;
            this.label = 1;
            if (effect.collect(new FlowCollector<BetShareContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(BetShareContract.Effect effect2, Continuation continuation) {
                    return emit2(effect2, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(BetShareContract.Effect effect2, Continuation<? super Unit> continuation) {
                    AmplitudeUtils amplitudeUtils;
                    NavigationUtil navigationUtil;
                    AmplitudeUtils amplitudeUtils2;
                    AmplitudeUtils amplitudeUtils3;
                    if (Intrinsics.areEqual(effect2, BetShareContract.Effect.Close.INSTANCE)) {
                        Dialog dialog = BetShareDialog.this.getDialog();
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    } else if (effect2 instanceof BetShareContract.Effect.CopyCode) {
                        amplitudeUtils3 = BetShareDialog.this.getAmplitudeUtils();
                        amplitudeUtils3.betShareMenuCopyCodeChooseEvent();
                        BetShareDialog.this.copyCode(((BetShareContract.Effect.CopyCode) effect2).getCode());
                        Dialog dialog2 = BetShareDialog.this.getDialog();
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                    } else if (effect2 instanceof BetShareContract.Effect.ShareLink) {
                        amplitudeUtils2 = BetShareDialog.this.getAmplitudeUtils();
                        amplitudeUtils2.betShareMenuShareLinkChooseEvent();
                        BetShareDialog.this.shareCode(((BetShareContract.Effect.ShareLink) effect2).getLink());
                        Dialog dialog3 = BetShareDialog.this.getDialog();
                        if (dialog3 != null) {
                            dialog3.dismiss();
                        }
                    } else if (effect2 instanceof BetShareContract.Effect.Error) {
                        String message = ((BetShareContract.Effect.Error) effect2).getMessage();
                        BetShareDialog betShareDialog2 = BetShareDialog.this;
                        if (StringsKt.isBlank(message)) {
                            message = betShareDialog2.getString(R.string.wrongData1);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        BetShareDialog.this.showError(message);
                        Dialog dialog4 = BetShareDialog.this.getDialog();
                        if (dialog4 != null) {
                            dialog4.dismiss();
                        }
                    } else if (Intrinsics.areEqual(effect2, BetShareContract.Effect.EnterCode.INSTANCE)) {
                        amplitudeUtils = BetShareDialog.this.getAmplitudeUtils();
                        amplitudeUtils.betShareMenuEnterCodeChooseEvent();
                        navigationUtil = BetShareDialog.this.getNavigationUtil();
                        navigationUtil.navigateToShareCodeInputDialog();
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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

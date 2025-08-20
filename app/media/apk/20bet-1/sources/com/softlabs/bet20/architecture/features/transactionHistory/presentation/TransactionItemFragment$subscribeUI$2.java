package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.TransactionHistoryEpoxyController;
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
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransactionItemFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$subscribeUI$2", f = "TransactionItemFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TransactionItemFragment$subscribeUI$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TransactionItemFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionItemFragment$subscribeUI$2(TransactionItemFragment transactionItemFragment, Continuation<? super TransactionItemFragment$subscribeUI$2> continuation) {
        super(2, continuation);
        this.this$0 = transactionItemFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransactionItemFragment$subscribeUI$2 transactionItemFragment$subscribeUI$2 = new TransactionItemFragment$subscribeUI$2(this.this$0, continuation);
        transactionItemFragment$subscribeUI$2.L$0 = obj;
        return transactionItemFragment$subscribeUI$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((TransactionItemFragment$subscribeUI$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransactionHistoryEpoxyController transactionHistoryEpoxyController;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorMessageResourceType errorMessageResourceType = (ErrorMessageResourceType) this.L$0;
            transactionHistoryEpoxyController = this.this$0.epoxyController;
            if (transactionHistoryEpoxyController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
                transactionHistoryEpoxyController = null;
            }
            transactionHistoryEpoxyController.requestModelBuild();
            if (Intrinsics.areEqual(errorMessageResourceType.getText(), "406")) {
                BaseFragment.showWarningBalloonSnack$default(this.this$0, (int) R.string.statusChanged, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            } else if (Intrinsics.areEqual(errorMessageResourceType.getText(), "404")) {
                TransactionItemFragment transactionItemFragment = this.this$0;
                BaseFragment.showErrorBalloonSnack$default(transactionItemFragment, transactionItemFragment.getString(R.string.paymentNotFound), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            } else if (StringsKt.contains$default((CharSequence) errorMessageResourceType.getText(), (CharSequence) "403", false, 2, (Object) null)) {
                BaseFragment.openBanDialog$default(this.this$0, 4, false, 2, null);
            } else {
                BaseFragment.showErrorBalloonSnack$default(this.this$0, errorMessageResourceType.getText(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

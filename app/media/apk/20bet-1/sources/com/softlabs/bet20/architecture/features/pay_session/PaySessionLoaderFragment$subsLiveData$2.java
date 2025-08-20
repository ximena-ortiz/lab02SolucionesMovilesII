package com.softlabs.bet20.architecture.features.pay_session;

import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.databinding.FragmentPaySessionBinding;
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
/* compiled from: PaySessionLoaderFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$subsLiveData$2", f = "PaySessionLoaderFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PaySessionLoaderFragment$subsLiveData$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PaySessionLoaderFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaySessionLoaderFragment$subsLiveData$2(PaySessionLoaderFragment paySessionLoaderFragment, Continuation<? super PaySessionLoaderFragment$subsLiveData$2> continuation) {
        super(2, continuation);
        this.this$0 = paySessionLoaderFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaySessionLoaderFragment$subsLiveData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((PaySessionLoaderFragment$subsLiveData$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentPaySessionBinding fragmentPaySessionBinding;
        FragmentPaySessionBinding fragmentPaySessionBinding2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            fragmentPaySessionBinding = this.this$0.binding;
            FragmentPaySessionBinding fragmentPaySessionBinding3 = null;
            if (fragmentPaySessionBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPaySessionBinding = null;
            }
            fragmentPaySessionBinding.errorView.hideActionButton();
            fragmentPaySessionBinding2 = this.this$0.binding;
            if (fragmentPaySessionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentPaySessionBinding3 = fragmentPaySessionBinding2;
            }
            fragmentPaySessionBinding3.errorView.setVisibility(0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

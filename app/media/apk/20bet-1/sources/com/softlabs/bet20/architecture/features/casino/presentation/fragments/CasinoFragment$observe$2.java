package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import android.content.Context;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.view.utils.NetworkUtil;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CasinoController;
import com.softlabs.bet20.databinding.FragmentCasinoBinding;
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
/* compiled from: CasinoFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$observe$2", f = "CasinoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CasinoFragment$observe$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CasinoFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoFragment$observe$2(CasinoFragment casinoFragment, Continuation<? super CasinoFragment$observe$2> continuation) {
        super(2, continuation);
        this.this$0 = casinoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CasinoFragment$observe$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((CasinoFragment$observe$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CasinoController casinoController;
        FragmentCasinoBinding binding;
        FragmentCasinoBinding binding2;
        CasinoController casinoController2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NetworkUtil networkUtil = NetworkUtil.INSTANCE;
        Context requireContext = this.this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean isInternetAvailable = networkUtil.isInternetAvailable(requireContext);
        CasinoController casinoController3 = null;
        if (isInternetAvailable) {
            casinoController2 = this.this$0.casinoController;
            if (casinoController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("casinoController");
            } else {
                casinoController3 = casinoController2;
            }
            casinoController3.setError(true);
        } else {
            casinoController = this.this$0.casinoController;
            if (casinoController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("casinoController");
            } else {
                casinoController3 = casinoController;
            }
            casinoController3.setNetworkError(true);
        }
        binding = this.this$0.getBinding();
        binding.searchProvidersModel.onError();
        binding2 = this.this$0.getBinding();
        binding2.fadeBackgroundView.hide();
        return Unit.INSTANCE;
    }
}

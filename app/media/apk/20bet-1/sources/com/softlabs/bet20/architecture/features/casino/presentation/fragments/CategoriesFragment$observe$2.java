package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import android.content.Context;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.view.utils.NetworkUtil;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CategoriesController;
import com.softlabs.bet20.databinding.FragmentCasinoCategoriesBinding;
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
/* compiled from: CategoriesFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoriesFragment$observe$2", f = "CategoriesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CategoriesFragment$observe$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CategoriesFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesFragment$observe$2(CategoriesFragment categoriesFragment, Continuation<? super CategoriesFragment$observe$2> continuation) {
        super(2, continuation);
        this.this$0 = categoriesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoriesFragment$observe$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((CategoriesFragment$observe$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CategoriesController categoriesController;
        FragmentCasinoCategoriesBinding binding;
        FragmentCasinoCategoriesBinding binding2;
        CategoriesController categoriesController2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NetworkUtil networkUtil = NetworkUtil.INSTANCE;
        Context requireContext = this.this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        boolean isInternetAvailable = networkUtil.isInternetAvailable(requireContext);
        CategoriesController categoriesController3 = null;
        if (isInternetAvailable) {
            categoriesController2 = this.this$0.categoriesEpoxyController;
            if (categoriesController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesEpoxyController");
            } else {
                categoriesController3 = categoriesController2;
            }
            categoriesController3.setError(true);
        } else {
            categoriesController = this.this$0.categoriesEpoxyController;
            if (categoriesController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesEpoxyController");
            } else {
                categoriesController3 = categoriesController;
            }
            categoriesController3.setNetworkError(true);
        }
        binding = this.this$0.getBinding();
        binding.searchProvidersModel.onError();
        binding2 = this.this$0.getBinding();
        binding2.fadeBackgroundView.hide();
        return Unit.INSTANCE;
    }
}

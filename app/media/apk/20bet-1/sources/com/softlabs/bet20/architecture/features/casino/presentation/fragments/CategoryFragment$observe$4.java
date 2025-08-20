package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CategoryController;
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
/* compiled from: CategoryFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "networkState", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$observe$4", f = "CategoryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CategoryFragment$observe$4 extends SuspendLambda implements Function2<NetworkManager.NetworkState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CategoryFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryFragment$observe$4(CategoryFragment categoryFragment, Continuation<? super CategoryFragment$observe$4> continuation) {
        super(2, continuation);
        this.this$0 = categoryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CategoryFragment$observe$4 categoryFragment$observe$4 = new CategoryFragment$observe$4(this.this$0, continuation);
        categoryFragment$observe$4.L$0 = obj;
        return categoryFragment$observe$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
        return ((CategoryFragment$observe$4) create(networkState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CategoryController categoryController;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((NetworkManager.NetworkState) this.L$0) == NetworkManager.NetworkState.DEACTIVATED) {
            categoryController = this.this$0.gamesEpoxyController;
            if (categoryController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
                categoryController = null;
            }
            categoryController.setNetworkError(true);
        }
        return Unit.INSTANCE;
    }
}

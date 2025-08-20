package com.softlabs.bet20.architecture.features.home.presentation;

import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.architecture.features.deep_links.DeepLinkAction;
import com.softlabs.bet20.architecture.features.deep_links.HandleDeepLinkUseCase;
import com.softlabs.core.dispatchers.AppDispatchers;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handlePendingDeepLink$1", f = "HomeViewModel.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$handlePendingDeepLink$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<DeepLinkAction, Unit> $onSuccess;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeViewModel$handlePendingDeepLink$1(HomeViewModel homeViewModel, Function1<? super DeepLinkAction, Unit> function1, Continuation<? super HomeViewModel$handlePendingDeepLink$1> continuation) {
        super(1, continuation);
        this.this$0 = homeViewModel;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HomeViewModel$handlePendingDeepLink$1(this.this$0, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HomeViewModel$handlePendingDeepLink$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HandleDeepLinkUseCase handleDeepLinkUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            handleDeepLinkUseCase = this.this$0.handleDeepLinkUseCase;
            this.label = 1;
            obj = handleDeepLinkUseCase.execute((HandleDeepLinkUseCase) Unit.INSTANCE, (Continuation) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        final DeepLinkAction deepLinkAction = (DeepLinkAction) obj;
        if (deepLinkAction instanceof DeepLinkAction.ReplaceCoupon) {
            HomeViewModel homeViewModel = this.this$0;
            String code = ((DeepLinkAction.ReplaceCoupon) deepLinkAction).getCode();
            final HomeViewModel homeViewModel2 = this.this$0;
            final Function1<DeepLinkAction, Unit> function1 = this.$onSuccess;
            homeViewModel.handleVerifyCode(code, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handlePendingDeepLink$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: HomeViewModel.kt */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                @DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handlePendingDeepLink$1$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handlePendingDeepLink$1$1$1  reason: invalid class name and collision with other inner class name */
                /* loaded from: classes5.dex */
                public static final class C01141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ DeepLinkAction $action;
                    final /* synthetic */ Function1<DeepLinkAction, Unit> $onSuccess;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C01141(Function1<? super DeepLinkAction, Unit> function1, DeepLinkAction deepLinkAction, Continuation<? super C01141> continuation) {
                        super(2, continuation);
                        this.$onSuccess = function1;
                        this.$action = deepLinkAction;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C01141(this.$onSuccess, this.$action, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C01141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.$onSuccess.invoke(this.$action);
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppDispatchers appDispatchers;
                    CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(HomeViewModel.this);
                    appDispatchers = HomeViewModel.this.dispatchers;
                    BuildersKt__Builders_commonKt.launch$default(viewModelScope, appDispatchers.getMain(), null, new C01141(function1, deepLinkAction, null), 2, null);
                }
            });
        } else {
            Intrinsics.areEqual(deepLinkAction, DeepLinkAction.Nothing.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}

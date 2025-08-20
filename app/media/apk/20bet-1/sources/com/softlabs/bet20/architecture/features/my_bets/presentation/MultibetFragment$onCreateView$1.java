package com.softlabs.bet20.architecture.features.my_bets.presentation;

import androidx.fragment.app.FragmentActivity;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.my_bets.data.models.CashoutResult;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetContract;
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
/* compiled from: MultibetFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.presentation.MultibetFragment$onCreateView$1", f = "MultibetFragment.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MultibetFragment$onCreateView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MultibetFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultibetFragment$onCreateView$1(MultibetFragment multibetFragment, Continuation<? super MultibetFragment$onCreateView$1> continuation) {
        super(2, continuation);
        this.this$0 = multibetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultibetFragment$onCreateView$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MultibetFragment$onCreateView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MultiBetComposeViewModel viewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            viewModel = this.this$0.getViewModel();
            Flow<MultiBetContract.Effect> effect = viewModel.getEffect();
            final MultibetFragment multibetFragment = this.this$0;
            this.label = 1;
            if (effect.collect(new FlowCollector<MultiBetContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultibetFragment$onCreateView$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(MultiBetContract.Effect effect2, Continuation continuation) {
                    return emit2(effect2, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(MultiBetContract.Effect effect2, Continuation<? super Unit> continuation) {
                    NavigationUtil navigationUtil;
                    AmplitudeUtils amplitudeUtils;
                    NavigationUtil navigationUtil2;
                    if (Intrinsics.areEqual(effect2, MultiBetContract.Effect.NavigateBack.INSTANCE)) {
                        navigationUtil2 = MultibetFragment.this.getNavigationUtil();
                        navigationUtil2.popBackStack();
                        FragmentActivity requireActivity = MultibetFragment.this.requireActivity();
                        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
                        if (homeActivity != null) {
                            homeActivity.bottomBarVisibility(true);
                        }
                    } else if (effect2 instanceof MultiBetContract.Effect.NavigateToFullLeague) {
                        navigationUtil = MultibetFragment.this.getNavigationUtil();
                        navigationUtil.navigateToFullLeagueFragment(((MultiBetContract.Effect.NavigateToFullLeague) effect2).getOutrightId());
                        amplitudeUtils = MultibetFragment.this.getAmplitudeUtils();
                        amplitudeUtils.fullLeagueOpened();
                    } else if (effect2 instanceof MultiBetContract.Effect.NavigateToStatistics) {
                        MultiBetContract.Effect.NavigateToStatistics navigateToStatistics = (MultiBetContract.Effect.NavigateToStatistics) effect2;
                        MultibetFragment.this.openStatistics(navigateToStatistics.getVendorEventId(), navigateToStatistics.getLang());
                    } else if (effect2 instanceof MultiBetContract.Effect.NavigateToFullEvent) {
                        MultibetFragment.this.openFullEvent(((MultiBetContract.Effect.NavigateToFullEvent) effect2).getEvent());
                    } else if (effect2 instanceof MultiBetContract.Effect.ShowCashOutResult) {
                        MultiBetContract.Effect.ShowCashOutResult showCashOutResult = (MultiBetContract.Effect.ShowCashOutResult) effect2;
                        CashoutResult cashOutResult = showCashOutResult.getCashOutResult();
                        if (cashOutResult instanceof CashoutResult.Successful) {
                            MultibetFragment.showCustomSnackBar$default(MultibetFragment.this, null, ((CashoutResult.Successful) showCashOutResult.getCashOutResult()).isSuccessful(), 1, null);
                        } else if (cashOutResult instanceof CashoutResult.Error) {
                            String message = ((CashoutResult.Error) showCashOutResult.getCashOutResult()).getMessage();
                            MultibetFragment multibetFragment2 = MultibetFragment.this;
                            String str = message;
                            if (StringsKt.isBlank(str)) {
                                str = multibetFragment2.getString(R.string.wrongData1);
                                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                            }
                            MultibetFragment.showCustomSnackBar$default(multibetFragment2, str, false, 2, null);
                        }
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

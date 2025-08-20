package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$subscribeOddListener$1", f = "HomeViewModel.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$subscribeOddListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$subscribeOddListener$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$subscribeOddListener$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$subscribeOddListener$1 homeViewModel$subscribeOddListener$1 = new HomeViewModel$subscribeOddListener$1(this.this$0, continuation);
        homeViewModel$subscribeOddListener$1.L$0 = obj;
        return homeViewModel$subscribeOddListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$subscribeOddListener$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        ComboBoostOddManager comboBoostOddManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final HomeViewModel homeViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                comboBoostOddManager = homeViewModel.comboBoostManager;
                this.label = 1;
                if (comboBoostOddManager.getOddFlow().collect(new FlowCollector<ComboBoostOddManager.ComboBoostOdd>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$subscribeOddListener$1$1$1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(ComboBoostOddManager.ComboBoostOdd comboBoostOdd, Continuation continuation) {
                        return emit2(comboBoostOdd, (Continuation<? super Unit>) continuation);
                    }

                    /* renamed from: emit  reason: avoid collision after fix types in other method */
                    public final Object emit2(ComboBoostOddManager.ComboBoostOdd comboBoostOdd, Continuation<? super Unit> continuation) {
                        List<ComboBoostOddManager.ComboBoostOdd> value = HomeViewModel.this.getComboBoostOdds().getValue();
                        if (value == null) {
                            value = CollectionsKt.emptyList();
                        }
                        List mutableList = CollectionsKt.toMutableList((Collection) value);
                        mutableList.add(comboBoostOdd);
                        Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new HomeViewModel$subscribeOddListener$1$1$1$emit$2(HomeViewModel.this, mutableList, null), continuation);
                        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            m7703constructorimpl = Result.m7703constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            m7706exceptionOrNullimpl.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}

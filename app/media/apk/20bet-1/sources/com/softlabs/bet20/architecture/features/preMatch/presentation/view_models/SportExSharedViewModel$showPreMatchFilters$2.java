package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import com.softlabs.bet20.architecture.features.preMatch.presentation.data.PreMatchFiltersPresentationModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SportExSharedViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/PreMatchFiltersPresentationModel;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$2", f = "SportExSharedViewModel.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SportExSharedViewModel$showPreMatchFilters$2 extends SuspendLambda implements Function2<PreMatchFiltersPresentationModel, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportExSharedViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExSharedViewModel$showPreMatchFilters$2(SportExSharedViewModel sportExSharedViewModel, Continuation<? super SportExSharedViewModel$showPreMatchFilters$2> continuation) {
        super(2, continuation);
        this.this$0 = sportExSharedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportExSharedViewModel$showPreMatchFilters$2 sportExSharedViewModel$showPreMatchFilters$2 = new SportExSharedViewModel$showPreMatchFilters$2(this.this$0, continuation);
        sportExSharedViewModel$showPreMatchFilters$2.L$0 = obj;
        return sportExSharedViewModel$showPreMatchFilters$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PreMatchFiltersPresentationModel preMatchFiltersPresentationModel, Continuation<? super Unit> continuation) {
        return ((SportExSharedViewModel$showPreMatchFilters$2) create(preMatchFiltersPresentationModel, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SportExSharedViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$2$1", f = "SportExSharedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$2$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PreMatchFiltersPresentationModel $it;
        int label;
        final /* synthetic */ SportExSharedViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SportExSharedViewModel sportExSharedViewModel, PreMatchFiltersPresentationModel preMatchFiltersPresentationModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sportExSharedViewModel;
            this.$it = preMatchFiltersPresentationModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.getFiltersLiveData().setValue(this.$it);
            this.this$0.getPreMatchModeLiveData().setValue(this.this$0.getPreMatchModeFilter());
            this.this$0.changeSelectedFilter();
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportExSharedViewModel sportExSharedViewModel = this.this$0;
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(sportExSharedViewModel, (PreMatchFiltersPresentationModel) this.L$0, null), this) == coroutine_suspended) {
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

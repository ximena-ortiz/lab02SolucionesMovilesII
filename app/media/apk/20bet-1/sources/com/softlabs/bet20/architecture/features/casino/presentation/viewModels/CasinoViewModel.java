package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCase;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesByCategoriesUseCase;
import com.softlabs.network.model.response.casino.CasinoCategory;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: CasinoViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001f\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\"J\u0011\u0010#\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010$J\u001f\u0010%\u001a\u00020\u001e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010&R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "getCategoriesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCase;", "getGamesByCategoriesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesByCategoriesUseCase;", "networkManager", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "(Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCase;Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesByCategoriesUseCase;Lcom/softlabs/bet20/architecture/core/network/NetworkManager;)V", "_networkStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "categoriesTop", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "getCategoriesTop", "()Landroidx/lifecycle/MutableLiveData;", "categoriesTop$delegate", "Lkotlin/Lazy;", "networkStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "popularString", "", "providerId", "", "Ljava/lang/Integer;", "getGamesByCategories", "", "categories", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getState", "Lkotlinx/coroutines/flow/Flow;", "getTopCategories", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchInitialLoad", "(Ljava/lang/Integer;Ljava/lang/String;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<NetworkManager.NetworkState> _networkStateFlow;
    private final Lazy categoriesTop$delegate;
    private final GetCasinoCategoriesUseCase getCategoriesUseCase;
    private final GetCasinoGamesByCategoriesUseCase getGamesByCategoriesUseCase;
    private final NetworkManager networkManager;
    private final StateFlow<NetworkManager.NetworkState> networkStateFlow;
    private String popularString;
    private Integer providerId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoViewModel(GetCasinoCategoriesUseCase getCategoriesUseCase, GetCasinoGamesByCategoriesUseCase getGamesByCategoriesUseCase, NetworkManager networkManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(getCategoriesUseCase, "getCategoriesUseCase");
        Intrinsics.checkNotNullParameter(getGamesByCategoriesUseCase, "getGamesByCategoriesUseCase");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.getCategoriesUseCase = getCategoriesUseCase;
        this.getGamesByCategoriesUseCase = getGamesByCategoriesUseCase;
        this.networkManager = networkManager;
        this.popularString = "";
        this.categoriesTop$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends CasinoCategory>>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends CasinoCategory>> invoke() {
                return new MutableLiveData<>();
            }
        });
        MutableStateFlow<NetworkManager.NetworkState> MutableStateFlow = StateFlowKt.MutableStateFlow(NetworkManager.NetworkState.DEFAULT);
        this._networkStateFlow = MutableStateFlow;
        this.networkStateFlow = MutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final MutableLiveData<List<CasinoCategory>> getCategoriesTop() {
        return (MutableLiveData) this.categoriesTop$delegate.getValue();
    }

    public final StateFlow<NetworkManager.NetworkState> getNetworkStateFlow() {
        return this.networkStateFlow;
    }

    /* compiled from: CasinoViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$1", f = "CasinoViewModel.kt", i = {}, l = {32, 32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.stateIn(CasinoViewModel.this.networkManager.getNetworkStateFlow(), CasinoViewModel.this.getCoroutineScope(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            } else {
                ResultKt.throwOnFailure(obj);
            }
            final CasinoViewModel casinoViewModel = CasinoViewModel.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<NetworkManager.NetworkState>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(NetworkManager.NetworkState networkState, Continuation continuation) {
                    return emit2(networkState, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
                    Object emit = CasinoViewModel.this._networkStateFlow.emit(networkState, continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public final Flow<NetworkManager.NetworkState> getState() {
        return this.networkManager.getNetworkStateFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002e, B:30:0x0098, B:31:0x00a1, B:33:0x00a7, B:35:0x00bd, B:36:0x00c1, B:37:0x00c5), top: B:47:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGamesByCategories(java.util.List<com.softlabs.network.model.response.casino.CasinoCategory> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel.getGamesByCategories(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTopCategories(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$getTopCategories$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$getTopCategories$1 r0 = (com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$getTopCategories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$getTopCategories$1 r0 = new com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel$getTopCategories$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L60
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel r2 = (com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCase r6 = r5.getCategoriesUseCase
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.execute(r2, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r2 = r5
        L52:
            java.util.List r6 = (java.util.List) r6
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r2.getGamesByCategories(r6, r0)
            if (r6 != r1) goto L60
            return r1
        L60:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel.getTopCategories(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void launchInitialLoad$default(CasinoViewModel casinoViewModel, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        casinoViewModel.launchInitialLoad(num, str);
    }

    public final void launchInitialLoad(Integer num, String popularString) {
        Intrinsics.checkNotNullParameter(popularString, "popularString");
        this.providerId = num;
        this.popularString = popularString;
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new CasinoViewModel$launchInitialLoad$1(this, null), 2, null);
    }
}

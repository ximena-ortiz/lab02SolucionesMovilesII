package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCase;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCase;
import com.softlabs.network.model.response.casino.CasinoCategory;
import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.userinfo.domain.user.domain.UserBalanceAmount;
import com.softlabs.userinfo.domain.user.domain.UserDisableStatusCode;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: CasinoCategoriesViewModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0011\u00104\u001a\u000205H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106J\u001f\u00107\u001a\b\u0012\u0004\u0012\u00020&0\u00112\u0006\u00108\u001a\u000201H\u0082@ø\u0001\u0000¢\u0006\u0002\u00109J\u0006\u0010:\u001a\u000205J\b\u0010;\u001a\u00020-H\u0002R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R \u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R!\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b.\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b2\u0010\u001eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoCategoriesViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "getPopularGamesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoPopularGamesUseCase;", "getCategoriesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCase;", "userBalanceAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "networkManager", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "(Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoPopularGamesUseCase;Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCase;Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/bet20/architecture/core/network/NetworkManager;)V", "_networkStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "categories", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "categoriesLive", "getCategoriesLive", "setCategoriesLive", "disableStatusCodeLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getDisableStatusCodeLiveData", "()Landroidx/lifecycle/MutableLiveData;", "disableStatusCodeLiveData$delegate", "Lkotlin/Lazy;", "networkStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", CasinoConstantsKt.DEV_ID_POPULAR, "Lcom/softlabs/network/model/response/casino/CasinoGame;", "getPopular", "setPopular", "popularLive", "getPopularLive", "setPopularLive", "successfulLoad", "", "getSuccessfulLoad", "successfulLoad$delegate", "userBalanceLiveData", "", "getUserBalanceLiveData", "userBalanceLiveData$delegate", "getAllCategories", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPopularGames", "devId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCategories", "loadSuccessful", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoCategoriesViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<NetworkManager.NetworkState> _networkStateFlow;
    private List<CasinoCategory> categories;
    private List<CasinoCategory> categoriesLive;
    private final Lazy disableStatusCodeLiveData$delegate;
    private final GetCasinoCategoriesUseCase getCategoriesUseCase;
    private final GetCasinoPopularGamesUseCase getPopularGamesUseCase;
    private final NetworkManager networkManager;
    private final StateFlow<NetworkManager.NetworkState> networkStateFlow;
    private List<CasinoGame> popular;
    private List<CasinoGame> popularLive;
    private final Lazy successfulLoad$delegate;
    private final UserBalanceAmountManager userBalanceAmountManager;
    private final Lazy userBalanceLiveData$delegate;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoCategoriesViewModel(GetCasinoPopularGamesUseCase getPopularGamesUseCase, GetCasinoCategoriesUseCase getCategoriesUseCase, UserBalanceAmountManager userBalanceAmountManager, UserDisableStatusCodeManager userDisableStatusCodeManager, NetworkManager networkManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(getPopularGamesUseCase, "getPopularGamesUseCase");
        Intrinsics.checkNotNullParameter(getCategoriesUseCase, "getCategoriesUseCase");
        Intrinsics.checkNotNullParameter(userBalanceAmountManager, "userBalanceAmountManager");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.getPopularGamesUseCase = getPopularGamesUseCase;
        this.getCategoriesUseCase = getCategoriesUseCase;
        this.userBalanceAmountManager = userBalanceAmountManager;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.networkManager = networkManager;
        this.popularLive = CollectionsKt.emptyList();
        this.popular = CollectionsKt.emptyList();
        this.categoriesLive = CollectionsKt.emptyList();
        this.categories = CollectionsKt.emptyList();
        this.successfulLoad$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.userBalanceLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.disableStatusCodeLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        MutableStateFlow<NetworkManager.NetworkState> MutableStateFlow = StateFlowKt.MutableStateFlow(NetworkManager.NetworkState.DEFAULT);
        this._networkStateFlow = MutableStateFlow;
        this.networkStateFlow = MutableStateFlow;
        FlowKt.launchIn(FlowKt.onEach(userBalanceAmountManager.getBalanceFlow(), new AnonymousClass1(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(userDisableStatusCodeManager.getDisableStatusCodeFlow(), new AnonymousClass2(null)), getCoroutineScope());
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass3(null), 3, null);
    }

    public final List<CasinoGame> getPopularLive() {
        return this.popularLive;
    }

    public final void setPopularLive(List<CasinoGame> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.popularLive = list;
    }

    public final List<CasinoGame> getPopular() {
        return this.popular;
    }

    public final void setPopular(List<CasinoGame> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.popular = list;
    }

    public final List<CasinoCategory> getCategoriesLive() {
        return this.categoriesLive;
    }

    public final void setCategoriesLive(List<CasinoCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categoriesLive = list;
    }

    public final List<CasinoCategory> getCategories() {
        return this.categories;
    }

    public final void setCategories(List<CasinoCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final MutableLiveData<Boolean> getSuccessfulLoad() {
        return (MutableLiveData) this.successfulLoad$delegate.getValue();
    }

    public final MutableLiveData<String> getUserBalanceLiveData() {
        return (MutableLiveData) this.userBalanceLiveData$delegate.getValue();
    }

    public final MutableLiveData<Integer> getDisableStatusCodeLiveData() {
        return (MutableLiveData) this.disableStatusCodeLiveData$delegate.getValue();
    }

    public final StateFlow<NetworkManager.NetworkState> getNetworkStateFlow() {
        return this.networkStateFlow;
    }

    /* compiled from: CasinoCategoriesViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$1", f = "CasinoCategoriesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UserBalanceAmount, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UserBalanceAmount userBalanceAmount, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(userBalanceAmount, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CasinoCategoriesViewModel.this.getUserBalanceLiveData().postValue(((UserBalanceAmount) this.L$0).getBalance());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CasinoCategoriesViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserDisableStatusCode;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$2", f = "CasinoCategoriesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UserDisableStatusCode, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UserDisableStatusCode userDisableStatusCode, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(userDisableStatusCode, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CasinoCategoriesViewModel.this.getDisableStatusCodeLiveData().postValue(Boxing.boxInt(((UserDisableStatusCode) this.L$0).getDisableStatusCode()));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CasinoCategoriesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$3", f = "CasinoCategoriesViewModel.kt", i = {}, l = {51, 51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.stateIn(CasinoCategoriesViewModel.this.networkManager.getNetworkStateFlow(), CasinoCategoriesViewModel.this.getCoroutineScope(), this);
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
            final CasinoCategoriesViewModel casinoCategoriesViewModel = CasinoCategoriesViewModel.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<NetworkManager.NetworkState>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel.3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(NetworkManager.NetworkState networkState, Continuation continuation) {
                    return emit2(networkState, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
                    Object emit = CasinoCategoriesViewModel.this._networkStateFlow.emit(networkState, continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPopularGames(String str, Continuation<? super List<CasinoGame>> continuation) {
        return this.getPopularGamesUseCase.execute(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(17:1|(2:3|(15:5|6|7|(1:(2:10|11)(2:42|43))(3:44|45|(1:47)(1:48))|12|(4:15|(3:17|18|19)(1:21)|20|13)|22|23|(4:26|(3:28|29|30)(1:32)|31|24)|33|34|35|(1:37)|38|39))|51|6|7|(0)(0)|12|(1:13)|22|23|(1:24)|33|34|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ad, code lost:
        r0 = kotlin.Result.Companion;
        r7 = kotlin.Result.m7703constructorimpl(kotlin.ResultKt.createFailure(r7));
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:12:0x002a, B:21:0x0051, B:22:0x0061, B:24:0x0067, B:26:0x0074, B:27:0x0078, B:28:0x0089, B:30:0x008f, B:32:0x009d, B:33:0x00a1, B:17:0x0039), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[Catch: all -> 0x00ac, TryCatch #0 {all -> 0x00ac, blocks: (B:12:0x002a, B:21:0x0051, B:22:0x0061, B:24:0x0067, B:26:0x0074, B:27:0x0078, B:28:0x0089, B:30:0x008f, B:32:0x009d, B:33:0x00a1, B:17:0x0039), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAllCategories(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$getAllCategories$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$getAllCategories$1 r0 = (com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$getAllCategories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$getAllCategories$1 r0 = new com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$getAllCategories$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel r0 = (com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> Lac
            goto L51
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> Lac
            r7 = r6
            com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel r7 = (com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel) r7     // Catch: java.lang.Throwable -> Lac
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCase r7 = r6.getCategoriesUseCase     // Catch: java.lang.Throwable -> Lac
            r2 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)     // Catch: java.lang.Throwable -> Lac
            r0.L$0 = r6     // Catch: java.lang.Throwable -> Lac
            r0.label = r3     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r7 = r7.execute(r2, r0)     // Catch: java.lang.Throwable -> Lac
            if (r7 != r1) goto L50
            return r1
        L50:
            r0 = r6
        L51:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> Lac
            r1 = r7
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> Lac
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lac
            r2.<init>()     // Catch: java.lang.Throwable -> Lac
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> Lac
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lac
        L61:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> Lac
            if (r4 == 0) goto L78
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> Lac
            r5 = r4
            com.softlabs.network.model.response.casino.CasinoCategory r5 = (com.softlabs.network.model.response.casino.CasinoCategory) r5     // Catch: java.lang.Throwable -> Lac
            boolean r5 = r5.isLive()     // Catch: java.lang.Throwable -> Lac
            if (r5 == 0) goto L61
            r2.add(r4)     // Catch: java.lang.Throwable -> Lac
            goto L61
        L78:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> Lac
            r0.categoriesLive = r2     // Catch: java.lang.Throwable -> Lac
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> Lac
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lac
            r1.<init>()     // Catch: java.lang.Throwable -> Lac
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> Lac
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> Lac
        L89:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto La1
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> Lac
            r4 = r2
            com.softlabs.network.model.response.casino.CasinoCategory r4 = (com.softlabs.network.model.response.casino.CasinoCategory) r4     // Catch: java.lang.Throwable -> Lac
            boolean r4 = r4.isLive()     // Catch: java.lang.Throwable -> Lac
            r4 = r4 ^ r3
            if (r4 == 0) goto L89
            r1.add(r2)     // Catch: java.lang.Throwable -> Lac
            goto L89
        La1:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lac
            r0.categories = r1     // Catch: java.lang.Throwable -> Lac
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)     // Catch: java.lang.Throwable -> Lac
            goto Lb7
        Lac:
            r7 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)
        Lb7:
            java.lang.Throwable r7 = kotlin.Result.m7706exceptionOrNullimpl(r7)
            if (r7 == 0) goto Lc2
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r7)
        Lc2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel.getAllCategories(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void loadCategories() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new CasinoCategoriesViewModel$loadCategories$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean loadSuccessful() {
        return (this.categoriesLive.isEmpty() ^ true) && (this.categories.isEmpty() ^ true);
    }
}

package com.softlabs.bet20.architecture.features.promotions.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData.LoadPromotionsDataUseCase;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionTypeData;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsDomainData;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsScreenState;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsState;
import com.softlabs.core.domain.enums.PromotionsType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: PromotionsViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0010\u0010(\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0010\u0010)\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020%2\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0016\u0010,\u001a\u00020\u00142\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u001bH\u0002R)\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR)\u0010\r\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0010\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\nR)\u0010\u0013\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00140\u00140\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0015\u0010\nR)\u0010\u0017\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0018\u0010\nR \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R)\u0010!\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b\"\u0010\n¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionsViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "loadPromotionsDataUseCase", "Lcom/softlabs/bet20/architecture/features/promotions/domain/loadPromotionsData/LoadPromotionsDataUseCase;", "(Lcom/softlabs/bet20/architecture/features/promotions/domain/loadPromotionsData/LoadPromotionsDataUseCase;)V", "allPromotionsLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "kotlin.jvm.PlatformType", "getAllPromotionsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "allPromotionsLiveData$delegate", "Lkotlin/Lazy;", "casinoPromotionsLiveData", "getCasinoPromotionsLiveData", "casinoPromotionsLiveData$delegate", "otherPromotionsLiveData", "getOtherPromotionsLiveData", "otherPromotionsLiveData$delegate", "promotionScreenState", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState;", "getPromotionScreenState", "promotionScreenState$delegate", "sportPromotionsLiveData", "getSportPromotionsLiveData", "sportPromotionsLiveData$delegate", "tabLabels", "", "", "getTabLabels", "()Ljava/util/List;", "setTabLabels", "(Ljava/util/List;)V", "vipPromotionsLiveData", "getVipPromotionsLiveData", "vipPromotionsLiveData$delegate", "getAllPromotionsData", "", "getFilteredCasinoPromotionsList", "state", "getFilteredOtherPromotionsList", "getFilteredSportPromotionsList", "getFilteredVipPromotionsList", "promotions", "makePromotionsScreenState", "currentPromotionsTypes", "Lcom/softlabs/core/domain/enums/PromotionsType;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionsViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy allPromotionsLiveData$delegate;
    private final Lazy casinoPromotionsLiveData$delegate;
    private final LoadPromotionsDataUseCase loadPromotionsDataUseCase;
    private final Lazy otherPromotionsLiveData$delegate;
    private final Lazy promotionScreenState$delegate;
    private final Lazy sportPromotionsLiveData$delegate;
    private List<Integer> tabLabels;
    private final Lazy vipPromotionsLiveData$delegate;

    /* compiled from: PromotionsViewModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PromotionsType.values().length];
            try {
                iArr[PromotionsType.SPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromotionsType.CASINO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromotionsType.VIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromotionsType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionsViewModel(LoadPromotionsDataUseCase loadPromotionsDataUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(loadPromotionsDataUseCase, "loadPromotionsDataUseCase");
        this.loadPromotionsDataUseCase = loadPromotionsDataUseCase;
        this.tabLabels = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) R.string.all), Integer.valueOf((int) R.string.sport), Integer.valueOf((int) R.string.casino), Integer.valueOf((int) R.string.vip), Integer.valueOf((int) R.string.other)});
        final PromotionsState.Loading loading = PromotionsState.Loading.INSTANCE;
        this.allPromotionsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsState> invoke() {
                return new MutableLiveData<>(loading);
            }
        });
        final PromotionsState.Loading loading2 = PromotionsState.Loading.INSTANCE;
        this.sportPromotionsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsState> invoke() {
                return new MutableLiveData<>(loading2);
            }
        });
        final PromotionsState.Loading loading3 = PromotionsState.Loading.INSTANCE;
        this.casinoPromotionsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsState> invoke() {
                return new MutableLiveData<>(loading3);
            }
        });
        final PromotionsState.Loading loading4 = PromotionsState.Loading.INSTANCE;
        this.vipPromotionsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsState> invoke() {
                return new MutableLiveData<>(loading4);
            }
        });
        final PromotionsState.Loading loading5 = PromotionsState.Loading.INSTANCE;
        this.otherPromotionsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsState> invoke() {
                return new MutableLiveData<>(loading5);
            }
        });
        final PromotionsScreenState.Loading loading6 = PromotionsScreenState.Loading.INSTANCE;
        this.promotionScreenState$delegate = LazyKt.lazy(new Function0<MutableLiveData<PromotionsScreenState>>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$special$$inlined$lazyLiveData$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PromotionsScreenState> invoke() {
                return new MutableLiveData<>(loading6);
            }
        });
        FlowKt.launchIn(FlowKt.onEach(loadPromotionsDataUseCase.getAllPromotionsDataFlow(), new AnonymousClass1(null)), getCoroutineScope());
    }

    public final List<Integer> getTabLabels() {
        return this.tabLabels;
    }

    public final void setTabLabels(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tabLabels = list;
    }

    public final MutableLiveData<PromotionsState> getAllPromotionsLiveData() {
        return (MutableLiveData) this.allPromotionsLiveData$delegate.getValue();
    }

    public final MutableLiveData<PromotionsState> getSportPromotionsLiveData() {
        return (MutableLiveData) this.sportPromotionsLiveData$delegate.getValue();
    }

    public final MutableLiveData<PromotionsState> getCasinoPromotionsLiveData() {
        return (MutableLiveData) this.casinoPromotionsLiveData$delegate.getValue();
    }

    public final MutableLiveData<PromotionsState> getVipPromotionsLiveData() {
        return (MutableLiveData) this.vipPromotionsLiveData$delegate.getValue();
    }

    public final MutableLiveData<PromotionsState> getOtherPromotionsLiveData() {
        return (MutableLiveData) this.otherPromotionsLiveData$delegate.getValue();
    }

    public final MutableLiveData<PromotionsScreenState> getPromotionScreenState() {
        return (MutableLiveData) this.promotionScreenState$delegate.getValue();
    }

    /* compiled from: PromotionsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "promotions", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$1", f = "PromotionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<PromotionsState, Continuation<? super Unit>, Object> {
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
        public final Object invoke(PromotionsState promotionsState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(promotionsState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PromotionsState promotionsState = (PromotionsState) this.L$0;
            PromotionsViewModel.this.getAllPromotionsLiveData().postValue(promotionsState);
            PromotionsViewModel.this.getFilteredSportPromotionsList(promotionsState);
            PromotionsViewModel.this.getFilteredCasinoPromotionsList(promotionsState);
            PromotionsViewModel.this.getFilteredVipPromotionsList(promotionsState);
            PromotionsViewModel.this.getFilteredOtherPromotionsList(promotionsState);
            PromotionsViewModel.this.getPromotionScreenState(promotionsState);
            return Unit.INSTANCE;
        }
    }

    private final PromotionsScreenState makePromotionsScreenState(List<? extends PromotionsType> list) {
        List mutableListOf = CollectionsKt.mutableListOf(Integer.valueOf((int) R.string.all));
        List mutableListOf2 = CollectionsKt.mutableListOf(PromotionItemFragment.Companion.newInstance(PromotionsType.ALL.getId()));
        for (PromotionsType promotionsType : list) {
            int i = WhenMappings.$EnumSwitchMapping$0[promotionsType.ordinal()];
            if (i == 1) {
                mutableListOf.add(Integer.valueOf((int) R.string.sport));
                mutableListOf2.add(PromotionItemFragment.Companion.newInstance(PromotionsType.SPORT.getId()));
            } else if (i == 2) {
                mutableListOf.add(Integer.valueOf((int) R.string.casino));
                mutableListOf2.add(PromotionItemFragment.Companion.newInstance(PromotionsType.CASINO.getId()));
            } else if (i == 3) {
                mutableListOf.add(Integer.valueOf((int) R.string.vip));
                mutableListOf2.add(PromotionItemFragment.Companion.newInstance(PromotionsType.VIP.getId()));
            } else if (i == 4) {
                mutableListOf.add(Integer.valueOf((int) R.string.other));
                mutableListOf2.add(PromotionItemFragment.Companion.newInstance(PromotionsType.OTHER.getId()));
            }
        }
        return new PromotionsScreenState.Success(mutableListOf, mutableListOf2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPromotionScreenState(PromotionsState promotionsState) {
        PromotionsScreenState.Loading loading;
        MutableLiveData<PromotionsScreenState> promotionScreenState = getPromotionScreenState();
        if (promotionsState instanceof PromotionsState.Success) {
            List<PromotionsType> currentPromotionsTypesList = ((PromotionsState.Success) promotionsState).getCurrentPromotionsTypesList();
            loading = currentPromotionsTypesList != null ? makePromotionsScreenState(currentPromotionsTypesList) : null;
        } else if (promotionsState instanceof PromotionsState.Error) {
            loading = PromotionsScreenState.Error.INSTANCE;
        } else if (promotionsState instanceof PromotionsState.Loading) {
            loading = PromotionsScreenState.Loading.INSTANCE;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        promotionScreenState.postValue(loading);
    }

    public final void getAllPromotionsData() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new PromotionsViewModel$getAllPromotionsData$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFilteredSportPromotionsList(PromotionsState promotionsState) {
        MutableLiveData<PromotionsState> sportPromotionsLiveData = getSportPromotionsLiveData();
        if (promotionsState instanceof PromotionsState.Success) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ((PromotionsState.Success) promotionsState).getPromotionsDomainDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PromotionTypeData typeData = ((PromotionsDomainData) next).getTypeData();
                if ((typeData != null ? typeData.getType() : null) == PromotionsType.SPORT) {
                    arrayList.add(next);
                }
            }
            promotionsState = new PromotionsState.Success(arrayList, null, 2, null);
        }
        sportPromotionsLiveData.postValue(promotionsState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFilteredCasinoPromotionsList(PromotionsState promotionsState) {
        MutableLiveData<PromotionsState> casinoPromotionsLiveData = getCasinoPromotionsLiveData();
        if (promotionsState instanceof PromotionsState.Success) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ((PromotionsState.Success) promotionsState).getPromotionsDomainDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PromotionTypeData typeData = ((PromotionsDomainData) next).getTypeData();
                if ((typeData != null ? typeData.getType() : null) == PromotionsType.CASINO) {
                    arrayList.add(next);
                }
            }
            promotionsState = new PromotionsState.Success(arrayList, null, 2, null);
        }
        casinoPromotionsLiveData.postValue(promotionsState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFilteredVipPromotionsList(PromotionsState promotionsState) {
        MutableLiveData<PromotionsState> vipPromotionsLiveData = getVipPromotionsLiveData();
        if (promotionsState instanceof PromotionsState.Success) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ((PromotionsState.Success) promotionsState).getPromotionsDomainDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PromotionTypeData typeData = ((PromotionsDomainData) next).getTypeData();
                if ((typeData != null ? typeData.getType() : null) == PromotionsType.VIP) {
                    arrayList.add(next);
                }
            }
            promotionsState = new PromotionsState.Success(arrayList, null, 2, null);
        }
        vipPromotionsLiveData.postValue(promotionsState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFilteredOtherPromotionsList(PromotionsState promotionsState) {
        MutableLiveData<PromotionsState> otherPromotionsLiveData = getOtherPromotionsLiveData();
        if (promotionsState instanceof PromotionsState.Success) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ((PromotionsState.Success) promotionsState).getPromotionsDomainDataList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PromotionTypeData typeData = ((PromotionsDomainData) next).getTypeData();
                if ((typeData != null ? typeData.getType() : null) == PromotionsType.OTHER) {
                    arrayList.add(next);
                }
            }
            promotionsState = new PromotionsState.Success(arrayList, null, 2, null);
        }
        otherPromotionsLiveData.postValue(promotionsState);
    }
}

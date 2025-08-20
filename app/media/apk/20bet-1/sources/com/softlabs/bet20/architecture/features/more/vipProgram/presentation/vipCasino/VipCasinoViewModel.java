package com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager;
import com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipCasinoWidgetData;
import com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCase;
import com.softlabs.userinfo.domain.user.domain.UserComPointsData;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: VipCasinoViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0014\u001a\u00020\u0015R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/presentation/vipCasino/VipCasinoViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "userComPointsDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;", "getVipCasinoUseCase", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipCasinoUseCase;", "vipWidgetManager", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;", "(Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipCasinoUseCase;Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;)V", "comPointCasinoAmountLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getComPointCasinoAmountLiveData", "()Landroidx/lifecycle/MutableLiveData;", "comPointCasinoAmountLiveData$delegate", "Lkotlin/Lazy;", "vipCasinoLiveData", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipCasinoWidgetData;", "getVipCasinoLiveData", "vipCasinoLiveData$delegate", "getVipCasinoWidgetData", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipCasinoViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy comPointCasinoAmountLiveData$delegate;
    private final GetVipCasinoUseCase getVipCasinoUseCase;
    private final UserComPointsDataManager userComPointsDataManager;
    private final Lazy vipCasinoLiveData$delegate;
    private final VipWidgetManager vipWidgetManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipCasinoViewModel(UserComPointsDataManager userComPointsDataManager, GetVipCasinoUseCase getVipCasinoUseCase, VipWidgetManager vipWidgetManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(userComPointsDataManager, "userComPointsDataManager");
        Intrinsics.checkNotNullParameter(getVipCasinoUseCase, "getVipCasinoUseCase");
        Intrinsics.checkNotNullParameter(vipWidgetManager, "vipWidgetManager");
        this.userComPointsDataManager = userComPointsDataManager;
        this.getVipCasinoUseCase = getVipCasinoUseCase;
        this.vipWidgetManager = vipWidgetManager;
        this.comPointCasinoAmountLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.vipCasinoLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<VipCasinoWidgetData>>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<VipCasinoWidgetData> invoke() {
                return new MutableLiveData<>();
            }
        });
        FlowKt.launchIn(FlowKt.onEach(userComPointsDataManager.getUserComPointsDataFlow(), new AnonymousClass1(null)), getCoroutineScope());
    }

    public final MutableLiveData<Integer> getComPointCasinoAmountLiveData() {
        return (MutableLiveData) this.comPointCasinoAmountLiveData$delegate.getValue();
    }

    public final MutableLiveData<VipCasinoWidgetData> getVipCasinoLiveData() {
        return (MutableLiveData) this.vipCasinoLiveData$delegate.getValue();
    }

    /* compiled from: VipCasinoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$1", f = "VipCasinoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UserComPointsData, Continuation<? super Unit>, Object> {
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
        public final Object invoke(UserComPointsData userComPointsData, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(userComPointsData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VipCasinoViewModel.this.getComPointCasinoAmountLiveData().postValue(Boxing.boxInt(((UserComPointsData) this.L$0).getUserComPointsAmount().getComPointCasinoAmount()));
            return Unit.INSTANCE;
        }
    }

    public final void getVipCasinoWidgetData() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new VipCasinoViewModel$getVipCasinoWidgetData$1(this, null), 3, null);
    }
}

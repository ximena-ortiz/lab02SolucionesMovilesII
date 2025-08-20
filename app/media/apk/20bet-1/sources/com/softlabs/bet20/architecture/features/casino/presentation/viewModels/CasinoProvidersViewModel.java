package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoProducersUseCase;
import com.softlabs.network.model.response.casino.CasinoProvider;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
/* compiled from: CasinoProvidersViewModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR'\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoProvidersViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "getProducersUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoProducersUseCase;", "(Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoProducersUseCase;)V", "liveProviders", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "getLiveProviders", "()Landroidx/lifecycle/MutableLiveData;", "liveProviders$delegate", "Lkotlin/Lazy;", "slotsProviders", "getSlotsProviders", "slotsProviders$delegate", "loadProviders", "", "providedType", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoProvidersViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final GetCasinoProducersUseCase getProducersUseCase;
    private final Lazy liveProviders$delegate;
    private final Lazy slotsProviders$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoProvidersViewModel(GetCasinoProducersUseCase getProducersUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(getProducersUseCase, "getProducersUseCase");
        this.getProducersUseCase = getProducersUseCase;
        this.slotsProviders$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends CasinoProvider>>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends CasinoProvider>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.liveProviders$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends CasinoProvider>>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends CasinoProvider>> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    public final MutableLiveData<List<CasinoProvider>> getSlotsProviders() {
        return (MutableLiveData) this.slotsProviders$delegate.getValue();
    }

    public final MutableLiveData<List<CasinoProvider>> getLiveProviders() {
        return (MutableLiveData) this.liveProviders$delegate.getValue();
    }

    public final void loadProviders(String str) {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new CasinoProvidersViewModel$loadProviders$1(this, str, null), 2, null);
    }
}

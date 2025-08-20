package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.casino.domain.CasinoCreateSessionUseCase;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.request.casino.CasinoSessionRequestData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
/* compiled from: CasinoGameViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoGameViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "createSessionUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/CasinoCreateSessionUseCase;", "(Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/bet20/architecture/features/casino/domain/CasinoCreateSessionUseCase;)V", "casinoExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "gameUrlMobile", "Landroidx/lifecycle/MutableLiveData;", "", "getGameUrlMobile", "()Landroidx/lifecycle/MutableLiveData;", "gameUrlMobile$delegate", "Lkotlin/Lazy;", "startGameSession", "", "gameIdentifier", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoGameViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final CoroutineExceptionHandler casinoExceptionHandler;
    private final CasinoCreateSessionUseCase createSessionUseCase;
    private final Lazy gameUrlMobile$delegate;
    private final UserTokenManager userTokenManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoGameViewModel(UserTokenManager userTokenManager, CasinoCreateSessionUseCase createSessionUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(createSessionUseCase, "createSessionUseCase");
        this.userTokenManager = userTokenManager;
        this.createSessionUseCase = createSessionUseCase;
        this.gameUrlMobile$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.casinoExceptionHandler = new CasinoGameViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    public final MutableLiveData<String> getGameUrlMobile() {
        return (MutableLiveData) this.gameUrlMobile$delegate.getValue();
    }

    public final void startGameSession(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(this.casinoExceptionHandler), null, new CasinoGameViewModel$startGameSession$1(this, new CasinoSessionRequest(new CasinoSessionRequestData(str, GlobalKt.PROTOCOL + GlobalKt.getCASINO_DEEP_LINK(), GlobalKt.PROTOCOL + GlobalKt.getDEPOSIT_DEEP_LINK_CASINO(), true)), null), 2, null);
    }
}

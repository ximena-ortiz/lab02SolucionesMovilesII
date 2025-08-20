package com.softlabs.bet20.architecture.features.pay_session;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.bet20.architecture.features.web.domain.PaymentSessionStatus;
import com.softlabs.bet20.architecture.features.web.domain.WebContentUseCase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
/* compiled from: PaySessionLoaderViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/pay_session/PaySessionLoaderViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "webContentUseCase", "Lcom/softlabs/bet20/architecture/features/web/domain/WebContentUseCase;", "(Lcom/softlabs/bet20/architecture/features/web/domain/WebContentUseCase;)V", "cashUrlLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/bet20/architecture/features/web/domain/PaymentSessionStatus;", "getCashUrlLiveData", "()Landroidx/lifecycle/MutableLiveData;", "cashUrlLiveData$delegate", "Lkotlin/Lazy;", "getCashInfo", "", "paymentType", "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PaySessionLoaderViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy cashUrlLiveData$delegate;
    private final WebContentUseCase webContentUseCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaySessionLoaderViewModel(WebContentUseCase webContentUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(webContentUseCase, "webContentUseCase");
        this.webContentUseCase = webContentUseCase;
        this.cashUrlLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PaymentSessionStatus>>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PaymentSessionStatus> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    public final MutableLiveData<PaymentSessionStatus> getCashUrlLiveData() {
        return (MutableLiveData) this.cashUrlLiveData$delegate.getValue();
    }

    public final void getCashInfo(CashType paymentType) {
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new PaySessionLoaderViewModel$getCashInfo$1(this, paymentType, null), 3, null);
    }
}

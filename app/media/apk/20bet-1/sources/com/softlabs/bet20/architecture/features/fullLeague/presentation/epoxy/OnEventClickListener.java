package com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy;

import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import kotlin.Metadata;
/* compiled from: FullLeagueEpoxyController.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/epoxy/OnEventClickListener;", "", "onAccountSuspended", "", "suspended", "", "onBetClick", "couponAddRequestData", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface OnEventClickListener {
    void onAccountSuspended(boolean z);

    void onBetClick(CouponAddRequestData couponAddRequestData);

    /* compiled from: FullLeagueEpoxyController.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onAccountSuspended$default(OnEventClickListener onEventClickListener, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAccountSuspended");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            onEventClickListener.onAccountSuspended(z);
        }
    }
}

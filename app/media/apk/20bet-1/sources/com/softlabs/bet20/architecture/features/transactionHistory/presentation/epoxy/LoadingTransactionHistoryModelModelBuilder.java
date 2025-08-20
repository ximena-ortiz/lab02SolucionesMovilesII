package com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LoadingTransactionHistoryModelModelBuilder {
    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7093id(long p0);

    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7094id(long p0, long p1);

    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7095id(CharSequence p0);

    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7096id(CharSequence p0, long p1);

    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7097id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoadingTransactionHistoryModelModelBuilder mo7098id(Number... p0);

    LoadingTransactionHistoryModelModelBuilder onBind(OnModelBoundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener);

    LoadingTransactionHistoryModelModelBuilder onUnbind(OnModelUnboundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener);

    LoadingTransactionHistoryModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener);

    LoadingTransactionHistoryModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener);

    /* renamed from: spanSizeOverride */
    LoadingTransactionHistoryModelModelBuilder mo7099spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}

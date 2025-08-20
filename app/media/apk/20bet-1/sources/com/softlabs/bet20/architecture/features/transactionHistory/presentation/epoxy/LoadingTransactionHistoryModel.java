package com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderForListView;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.databinding.ViewLoaderTransactionHistoryBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadingTransactionHistoryModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/epoxy/LoadingTransactionHistoryModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ViewLoaderTransactionHistoryBinding;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadingTransactionHistoryModel extends ConstraintLayout {
    public static final int $stable = 8;
    private final ViewLoaderTransactionHistoryBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingTransactionHistoryModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_loader_transaction_history);
        ViewLoaderTransactionHistoryBinding bind = ViewLoaderTransactionHistoryBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.loaderView.init(6, (int) getResources().getDimension(R.dimen.transactionLoadersHeight));
        LoaderForListView loaderView = bind.loaderView;
        Intrinsics.checkNotNullExpressionValue(loaderView, "loaderView");
        LoaderForListView.showLoaders$default(loaderView, true, 0L, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingTransactionHistoryModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_loader_transaction_history);
        ViewLoaderTransactionHistoryBinding bind = ViewLoaderTransactionHistoryBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.loaderView.init(6, (int) getResources().getDimension(R.dimen.transactionLoadersHeight));
        LoaderForListView loaderView = bind.loaderView;
        Intrinsics.checkNotNullExpressionValue(loaderView, "loaderView");
        LoaderForListView.showLoaders$default(loaderView, true, 0L, 2, null);
    }
}

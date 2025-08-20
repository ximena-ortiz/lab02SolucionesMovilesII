package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderForListView;
/* loaded from: classes6.dex */
public final class ViewLoaderTransactionHistoryBinding implements ViewBinding {
    public final LoaderForListView loaderView;
    private final ConstraintLayout rootView;

    private ViewLoaderTransactionHistoryBinding(ConstraintLayout rootView, LoaderForListView loaderView) {
        this.rootView = rootView;
        this.loaderView = loaderView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewLoaderTransactionHistoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewLoaderTransactionHistoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_loader_transaction_history, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewLoaderTransactionHistoryBinding bind(View rootView) {
        LoaderForListView loaderForListView = (LoaderForListView) ViewBindings.findChildViewById(rootView, R.id.loaderView);
        if (loaderForListView != null) {
            return new ViewLoaderTransactionHistoryBinding((ConstraintLayout) rootView, loaderForListView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.loaderView)));
    }
}

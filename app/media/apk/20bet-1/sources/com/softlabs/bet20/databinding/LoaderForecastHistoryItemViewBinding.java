package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class LoaderForecastHistoryItemViewBinding implements ViewBinding {
    public final LoaderView loaderView1;
    private final LinearLayout rootView;

    private LoaderForecastHistoryItemViewBinding(LinearLayout rootView, LoaderView loaderView1) {
        this.rootView = rootView;
        this.loaderView1 = loaderView1;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LoaderForecastHistoryItemViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LoaderForecastHistoryItemViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.loader_forecast_history_item_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LoaderForecastHistoryItemViewBinding bind(View rootView) {
        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
        if (loaderView != null) {
            return new LoaderForecastHistoryItemViewBinding((LinearLayout) rootView, loaderView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.loaderView1)));
    }
}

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
public final class LoaderForecastActiveItemViewBinding implements ViewBinding {
    public final LoaderView loaderView1;
    public final LoaderView loaderView2;
    public final LoaderView loaderView3;
    public final LoaderView loaderView4;
    public final LoaderView loaderView5;
    public final LoaderView loaderView6;
    public final LoaderView loaderView7;
    private final LinearLayout rootView;

    private LoaderForecastActiveItemViewBinding(LinearLayout rootView, LoaderView loaderView1, LoaderView loaderView2, LoaderView loaderView3, LoaderView loaderView4, LoaderView loaderView5, LoaderView loaderView6, LoaderView loaderView7) {
        this.rootView = rootView;
        this.loaderView1 = loaderView1;
        this.loaderView2 = loaderView2;
        this.loaderView3 = loaderView3;
        this.loaderView4 = loaderView4;
        this.loaderView5 = loaderView5;
        this.loaderView6 = loaderView6;
        this.loaderView7 = loaderView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LoaderForecastActiveItemViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LoaderForecastActiveItemViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.loader_forecast_active_item_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LoaderForecastActiveItemViewBinding bind(View rootView) {
        int i = R.id.loaderView1;
        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
        if (loaderView != null) {
            i = R.id.loaderView2;
            LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView2);
            if (loaderView2 != null) {
                i = R.id.loaderView3;
                LoaderView loaderView3 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView3);
                if (loaderView3 != null) {
                    i = R.id.loaderView4;
                    LoaderView loaderView4 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView4);
                    if (loaderView4 != null) {
                        i = R.id.loaderView5;
                        LoaderView loaderView5 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView5);
                        if (loaderView5 != null) {
                            i = R.id.loaderView6;
                            LoaderView loaderView6 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView6);
                            if (loaderView6 != null) {
                                i = R.id.loaderView7;
                                LoaderView loaderView7 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView7);
                                if (loaderView7 != null) {
                                    return new LoaderForecastActiveItemViewBinding((LinearLayout) rootView, loaderView, loaderView2, loaderView3, loaderView4, loaderView5, loaderView6, loaderView7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

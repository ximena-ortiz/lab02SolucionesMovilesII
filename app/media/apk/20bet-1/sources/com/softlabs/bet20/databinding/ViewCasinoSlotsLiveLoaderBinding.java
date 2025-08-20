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
public final class ViewCasinoSlotsLiveLoaderBinding implements ViewBinding {
    public final LoaderView loaderView1;
    public final LoaderView loaderView2;
    private final LinearLayout rootView;

    private ViewCasinoSlotsLiveLoaderBinding(LinearLayout rootView, LoaderView loaderView1, LoaderView loaderView2) {
        this.rootView = rootView;
        this.loaderView1 = loaderView1;
        this.loaderView2 = loaderView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewCasinoSlotsLiveLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoSlotsLiveLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_slots_live_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoSlotsLiveLoaderBinding bind(View rootView) {
        int i = R.id.loaderView1;
        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
        if (loaderView != null) {
            i = R.id.loaderView2;
            LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView2);
            if (loaderView2 != null) {
                return new ViewCasinoSlotsLiveLoaderBinding((LinearLayout) rootView, loaderView, loaderView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

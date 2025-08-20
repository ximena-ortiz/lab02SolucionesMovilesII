package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ViewCasinoHeaderLoaderBinding implements ViewBinding {
    public final LoaderView loaderView;
    private final LoaderView rootView;

    private ViewCasinoHeaderLoaderBinding(LoaderView rootView, LoaderView loaderView) {
        this.rootView = rootView;
        this.loaderView = loaderView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LoaderView getRoot() {
        return this.rootView;
    }

    public static ViewCasinoHeaderLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoHeaderLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_header_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoHeaderLoaderBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        LoaderView loaderView = (LoaderView) rootView;
        return new ViewCasinoHeaderLoaderBinding(loaderView, loaderView);
    }
}

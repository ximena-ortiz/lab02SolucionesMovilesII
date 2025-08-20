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
public final class ItemCasinoGameBigLoaderBinding implements ViewBinding {
    public final LoaderView imageLoader;
    private final LinearLayout rootView;
    public final LoaderView textLoader;

    private ItemCasinoGameBigLoaderBinding(LinearLayout rootView, LoaderView imageLoader, LoaderView textLoader) {
        this.rootView = rootView;
        this.imageLoader = imageLoader;
        this.textLoader = textLoader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemCasinoGameBigLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCasinoGameBigLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_casino_game_big_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCasinoGameBigLoaderBinding bind(View rootView) {
        int i = R.id.imageLoader;
        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.imageLoader);
        if (loaderView != null) {
            i = R.id.textLoader;
            LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.textLoader);
            if (loaderView2 != null) {
                return new ItemCasinoGameBigLoaderBinding((LinearLayout) rootView, loaderView, loaderView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

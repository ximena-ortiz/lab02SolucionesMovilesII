package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ItemHomelobbyLiveBannerItemBinding implements ViewBinding {
    public final ComposeView liveItemBanner;
    public final LoaderView loader;
    private final ConstraintLayout rootView;

    private ItemHomelobbyLiveBannerItemBinding(ConstraintLayout rootView, ComposeView liveItemBanner, LoaderView loader) {
        this.rootView = rootView;
        this.liveItemBanner = liveItemBanner;
        this.loader = loader;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomelobbyLiveBannerItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemHomelobbyLiveBannerItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_homelobby_live_banner_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemHomelobbyLiveBannerItemBinding bind(View rootView) {
        int i = R.id.liveItemBanner;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(rootView, R.id.liveItemBanner);
        if (composeView != null) {
            i = R.id.loader;
            LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loader);
            if (loaderView != null) {
                return new ItemHomelobbyLiveBannerItemBinding((ConstraintLayout) rootView, composeView, loaderView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

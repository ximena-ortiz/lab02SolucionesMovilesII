package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewCasinoChipGroupLoaderBinding implements ViewBinding {
    public final LinearLayout loaders;
    private final LinearLayout rootView;

    private ViewCasinoChipGroupLoaderBinding(LinearLayout rootView, LinearLayout loaders) {
        this.rootView = rootView;
        this.loaders = loaders;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewCasinoChipGroupLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoChipGroupLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_chip_group_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoChipGroupLoaderBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) rootView;
        return new ViewCasinoChipGroupLoaderBinding(linearLayout, linearLayout);
    }
}

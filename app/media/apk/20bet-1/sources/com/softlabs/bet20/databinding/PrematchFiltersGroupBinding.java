package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class PrematchFiltersGroupBinding implements ViewBinding {
    private final FrameLayout rootView;

    private PrematchFiltersGroupBinding(FrameLayout rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static PrematchFiltersGroupBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static PrematchFiltersGroupBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.prematch_filters_group, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static PrematchFiltersGroupBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new PrematchFiltersGroupBinding((FrameLayout) rootView);
    }
}

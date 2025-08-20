package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewFadeBackgroundBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final FrameLayout view;

    private ViewFadeBackgroundBinding(FrameLayout rootView, FrameLayout view) {
        this.rootView = rootView;
        this.view = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewFadeBackgroundBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewFadeBackgroundBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_fade_background, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewFadeBackgroundBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) rootView;
        return new ViewFadeBackgroundBinding(frameLayout, frameLayout);
    }
}

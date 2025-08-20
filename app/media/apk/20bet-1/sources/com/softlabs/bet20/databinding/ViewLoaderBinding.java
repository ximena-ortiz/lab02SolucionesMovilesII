package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewLoaderBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;
    public final FrameLayout viewHolder;
    public final View viewMask;

    private ViewLoaderBinding(FrameLayout rootView, View viewGradient, FrameLayout viewGradientHolder, FrameLayout viewHolder, View viewMask) {
        this.rootView = rootView;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
        this.viewHolder = viewHolder;
        this.viewMask = viewMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewLoaderBinding bind(View rootView) {
        int i = R.id.viewGradient;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
        if (findChildViewById != null) {
            i = R.id.viewGradientHolder;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
            if (frameLayout != null) {
                FrameLayout frameLayout2 = (FrameLayout) rootView;
                i = R.id.viewMask;
                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.viewMask);
                if (findChildViewById2 != null) {
                    return new ViewLoaderBinding(frameLayout2, findChildViewById, frameLayout, frameLayout2, findChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

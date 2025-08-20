package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class SmartIdLoaderBinding implements ViewBinding {
    public final TextView code;
    private final FrameLayout rootView;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;
    public final FrameLayout viewHolder;
    public final LinearLayout viewMask;

    private SmartIdLoaderBinding(FrameLayout rootView, TextView code, View viewGradient, FrameLayout viewGradientHolder, FrameLayout viewHolder, LinearLayout viewMask) {
        this.rootView = rootView;
        this.code = code;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
        this.viewHolder = viewHolder;
        this.viewMask = viewMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static SmartIdLoaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static SmartIdLoaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.smart_id_loader, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static SmartIdLoaderBinding bind(View rootView) {
        int i = R.id.code;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.code);
        if (textView != null) {
            i = R.id.viewGradient;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
            if (findChildViewById != null) {
                i = R.id.viewGradientHolder;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                if (frameLayout != null) {
                    i = R.id.viewHolder;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewHolder);
                    if (frameLayout2 != null) {
                        i = R.id.viewMask;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.viewMask);
                        if (linearLayout != null) {
                            return new SmartIdLoaderBinding((FrameLayout) rootView, textView, findChildViewById, frameLayout, frameLayout2, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

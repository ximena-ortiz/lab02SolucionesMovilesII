package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutAnimatedLoginButtonBinding implements ViewBinding {
    public final FrameLayout actionButton;
    public final TextView loginButtonText;
    private final FrameLayout rootView;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;
    public final View viewMask;

    private LayoutAnimatedLoginButtonBinding(FrameLayout rootView, FrameLayout actionButton, TextView loginButtonText, View viewGradient, FrameLayout viewGradientHolder, View viewMask) {
        this.rootView = rootView;
        this.actionButton = actionButton;
        this.loginButtonText = loginButtonText;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
        this.viewMask = viewMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static LayoutAnimatedLoginButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutAnimatedLoginButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_animated_login_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutAnimatedLoginButtonBinding bind(View rootView) {
        FrameLayout frameLayout = (FrameLayout) rootView;
        int i = R.id.loginButtonText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.loginButtonText);
        if (textView != null) {
            i = R.id.viewGradient;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
            if (findChildViewById != null) {
                i = R.id.viewGradientHolder;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                if (frameLayout2 != null) {
                    i = R.id.viewMask;
                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.viewMask);
                    if (findChildViewById2 != null) {
                        return new LayoutAnimatedLoginButtonBinding(frameLayout, frameLayout, textView, findChildViewById, frameLayout2, findChildViewById2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

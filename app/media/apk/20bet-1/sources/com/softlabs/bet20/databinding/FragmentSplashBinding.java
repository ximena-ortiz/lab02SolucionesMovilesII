package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentSplashBinding implements ViewBinding {
    public final LottieAnimationView animationView;
    private final FrameLayout rootView;

    private FragmentSplashBinding(FrameLayout rootView, LottieAnimationView animationView) {
        this.rootView = rootView;
        this.animationView = animationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSplashBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSplashBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_splash, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSplashBinding bind(View rootView) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.animationView);
        if (lottieAnimationView != null) {
            return new FragmentSplashBinding((FrameLayout) rootView, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.animationView)));
    }
}

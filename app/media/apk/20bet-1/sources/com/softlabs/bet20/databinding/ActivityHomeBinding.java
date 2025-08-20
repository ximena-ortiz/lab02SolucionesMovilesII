package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.couponView.presentation.CouponView;
/* loaded from: classes6.dex */
public final class ActivityHomeBinding implements ViewBinding {
    public final BottomNavigationView bottomNavigationView;
    public final ConstraintLayout constraintLayout;
    public final FrameLayout contentLayout;
    public final ConstraintLayout couponRoot;
    public final CouponView couponView;
    public final FrameLayout fragmentHover;
    public final ImageView imgMore2;
    public final ConstraintLayout imgMoreLayout;
    public final TextView internetText;
    public final ConstraintLayout mainContainer;
    public final FragmentContainerView navHostFragment;
    private final ConstraintLayout rootView;
    public final Space snackAnchor;
    public final FrameLayout topSnackHolder;

    private ActivityHomeBinding(ConstraintLayout rootView, BottomNavigationView bottomNavigationView, ConstraintLayout constraintLayout, FrameLayout contentLayout, ConstraintLayout couponRoot, CouponView couponView, FrameLayout fragmentHover, ImageView imgMore2, ConstraintLayout imgMoreLayout, TextView internetText, ConstraintLayout mainContainer, FragmentContainerView navHostFragment, Space snackAnchor, FrameLayout topSnackHolder) {
        this.rootView = rootView;
        this.bottomNavigationView = bottomNavigationView;
        this.constraintLayout = constraintLayout;
        this.contentLayout = contentLayout;
        this.couponRoot = couponRoot;
        this.couponView = couponView;
        this.fragmentHover = fragmentHover;
        this.imgMore2 = imgMore2;
        this.imgMoreLayout = imgMoreLayout;
        this.internetText = internetText;
        this.mainContainer = mainContainer;
        this.navHostFragment = navHostFragment;
        this.snackAnchor = snackAnchor;
        this.topSnackHolder = topSnackHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityHomeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityHomeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_home, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityHomeBinding bind(View rootView) {
        int i = R.id.bottomNavigationView;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) ViewBindings.findChildViewById(rootView, R.id.bottomNavigationView);
        if (bottomNavigationView != null) {
            i = R.id.constraintLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.constraintLayout);
            if (constraintLayout != null) {
                i = R.id.contentLayout;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.contentLayout);
                if (frameLayout != null) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) rootView;
                    i = R.id.couponView;
                    CouponView couponView = (CouponView) ViewBindings.findChildViewById(rootView, R.id.couponView);
                    if (couponView != null) {
                        i = R.id.fragmentHover;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.fragmentHover);
                        if (frameLayout2 != null) {
                            i = R.id.imgMore2;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imgMore2);
                            if (imageView != null) {
                                i = R.id.imgMoreLayout;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.imgMoreLayout);
                                if (constraintLayout3 != null) {
                                    i = R.id.internetText;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                                    if (textView != null) {
                                        i = R.id.main_container;
                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.main_container);
                                        if (constraintLayout4 != null) {
                                            i = R.id.navHostFragment;
                                            FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, R.id.navHostFragment);
                                            if (fragmentContainerView != null) {
                                                i = R.id.snackAnchor;
                                                Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.snackAnchor);
                                                if (space != null) {
                                                    i = R.id.topSnackHolder;
                                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.topSnackHolder);
                                                    if (frameLayout3 != null) {
                                                        return new ActivityHomeBinding(constraintLayout2, bottomNavigationView, constraintLayout, frameLayout, constraintLayout2, couponView, frameLayout2, imageView, constraintLayout3, textView, constraintLayout4, fragmentContainerView, space, frameLayout3);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

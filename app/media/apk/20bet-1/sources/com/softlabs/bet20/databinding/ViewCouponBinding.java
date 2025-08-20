package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ShadowLayout;
/* loaded from: classes6.dex */
public final class ViewCouponBinding implements ViewBinding {
    public final View bottomView;
    public final TextView coefTextView;
    public final ComposeView comboBoostFlyingView;
    public final TextView countTextView;
    public final LinearLayout couponLayout;
    public final ConstraintLayout couponRoot;
    public final ShadowLayout couponShadowLayout;
    public final ImageView imageView;
    private final ConstraintLayout rootView;

    private ViewCouponBinding(ConstraintLayout rootView, View bottomView, TextView coefTextView, ComposeView comboBoostFlyingView, TextView countTextView, LinearLayout couponLayout, ConstraintLayout couponRoot, ShadowLayout couponShadowLayout, ImageView imageView) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.coefTextView = coefTextView;
        this.comboBoostFlyingView = comboBoostFlyingView;
        this.countTextView = countTextView;
        this.couponLayout = couponLayout;
        this.couponRoot = couponRoot;
        this.couponShadowLayout = couponShadowLayout;
        this.imageView = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewCouponBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCouponBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_coupon, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCouponBinding bind(View rootView) {
        int i = R.id.bottomView;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.bottomView);
        if (findChildViewById != null) {
            i = R.id.coefTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.coefTextView);
            if (textView != null) {
                i = R.id.comboBoostFlyingView;
                ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(rootView, R.id.comboBoostFlyingView);
                if (composeView != null) {
                    i = R.id.countTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.countTextView);
                    if (textView2 != null) {
                        i = R.id.couponLayout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.couponLayout);
                        if (linearLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                            i = R.id.couponShadowLayout;
                            ShadowLayout shadowLayout = (ShadowLayout) ViewBindings.findChildViewById(rootView, R.id.couponShadowLayout);
                            if (shadowLayout != null) {
                                i = R.id.imageView;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageView);
                                if (imageView != null) {
                                    return new ViewCouponBinding(constraintLayout, findChildViewById, textView, composeView, textView2, linearLayout, constraintLayout, shadowLayout, imageView);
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

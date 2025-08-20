package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewEpoxyPlaceHolderBinding implements ViewBinding {
    public final LottieAnimationView errorImage;
    public final LinearLayout eventEmptyLayout;
    public final AppCompatButton gotoButton;
    private final FrameLayout rootView;
    public final AppCompatButton secondaryButton;
    public final TextView subTitle;
    public final TextView title;

    private ViewEpoxyPlaceHolderBinding(FrameLayout rootView, LottieAnimationView errorImage, LinearLayout eventEmptyLayout, AppCompatButton gotoButton, AppCompatButton secondaryButton, TextView subTitle, TextView title) {
        this.rootView = rootView;
        this.errorImage = errorImage;
        this.eventEmptyLayout = eventEmptyLayout;
        this.gotoButton = gotoButton;
        this.secondaryButton = secondaryButton;
        this.subTitle = subTitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewEpoxyPlaceHolderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewEpoxyPlaceHolderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_epoxy_place_holder, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewEpoxyPlaceHolderBinding bind(View rootView) {
        int i = R.id.errorImage;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.errorImage);
        if (lottieAnimationView != null) {
            i = R.id.eventEmptyLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.eventEmptyLayout);
            if (linearLayout != null) {
                i = R.id.gotoButton;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.gotoButton);
                if (appCompatButton != null) {
                    i = R.id.secondaryButton;
                    AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.secondaryButton);
                    if (appCompatButton2 != null) {
                        i = R.id.subTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subTitle);
                        if (textView != null) {
                            i = R.id.title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                            if (textView2 != null) {
                                return new ViewEpoxyPlaceHolderBinding((FrameLayout) rootView, lottieAnimationView, linearLayout, appCompatButton, appCompatButton2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

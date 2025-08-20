package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewEmptyDataBinding implements ViewBinding {
    public final AppCompatButton actionButton;
    public final TextView errorDescription;
    public final LottieAnimationView errorImage;
    public final TextView errorText;
    private final FrameLayout rootView;

    private ViewEmptyDataBinding(FrameLayout rootView, AppCompatButton actionButton, TextView errorDescription, LottieAnimationView errorImage, TextView errorText) {
        this.rootView = rootView;
        this.actionButton = actionButton;
        this.errorDescription = errorDescription;
        this.errorImage = errorImage;
        this.errorText = errorText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewEmptyDataBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewEmptyDataBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_empty_data, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewEmptyDataBinding bind(View rootView) {
        int i = R.id.actionButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.actionButton);
        if (appCompatButton != null) {
            i = R.id.errorDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.errorDescription);
            if (textView != null) {
                i = R.id.errorImage;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.errorImage);
                if (lottieAnimationView != null) {
                    i = R.id.errorText;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.errorText);
                    if (textView2 != null) {
                        return new ViewEmptyDataBinding((FrameLayout) rootView, appCompatButton, textView, lottieAnimationView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

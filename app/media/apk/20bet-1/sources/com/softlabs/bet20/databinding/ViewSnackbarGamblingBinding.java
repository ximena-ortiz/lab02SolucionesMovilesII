package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ProgressButtonView;
/* loaded from: classes6.dex */
public final class ViewSnackbarGamblingBinding implements ViewBinding {
    public final ConstraintLayout gamblingRootView;
    public final TextView hintText;
    public final ProgressButtonView progressButtonView;
    private final ConstraintLayout rootView;
    public final TextView subtitleText;
    public final TextView titleText;

    private ViewSnackbarGamblingBinding(ConstraintLayout rootView, ConstraintLayout gamblingRootView, TextView hintText, ProgressButtonView progressButtonView, TextView subtitleText, TextView titleText) {
        this.rootView = rootView;
        this.gamblingRootView = gamblingRootView;
        this.hintText = hintText;
        this.progressButtonView = progressButtonView;
        this.subtitleText = subtitleText;
        this.titleText = titleText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewSnackbarGamblingBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSnackbarGamblingBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_snackbar_gambling, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSnackbarGamblingBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.hintText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.hintText);
        if (textView != null) {
            i = R.id.progressButtonView;
            ProgressButtonView progressButtonView = (ProgressButtonView) ViewBindings.findChildViewById(rootView, R.id.progressButtonView);
            if (progressButtonView != null) {
                i = R.id.subtitleText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitleText);
                if (textView2 != null) {
                    i = R.id.titleText;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleText);
                    if (textView3 != null) {
                        return new ViewSnackbarGamblingBinding(constraintLayout, constraintLayout, textView, progressButtonView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

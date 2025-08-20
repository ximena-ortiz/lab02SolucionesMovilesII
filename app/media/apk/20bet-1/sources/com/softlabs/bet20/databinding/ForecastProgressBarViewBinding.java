package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ForecastProgressBarViewBinding implements ViewBinding {
    public final TextView countSelectedText;
    public final ProgressBar progressBar;
    private final FrameLayout rootView;
    public final View viewGradient;
    public final View viewMask;

    private ForecastProgressBarViewBinding(FrameLayout rootView, TextView countSelectedText, ProgressBar progressBar, View viewGradient, View viewMask) {
        this.rootView = rootView;
        this.countSelectedText = countSelectedText;
        this.progressBar = progressBar;
        this.viewGradient = viewGradient;
        this.viewMask = viewMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ForecastProgressBarViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ForecastProgressBarViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.forecast_progress_bar_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ForecastProgressBarViewBinding bind(View rootView) {
        int i = R.id.countSelectedText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.countSelectedText);
        if (textView != null) {
            i = R.id.progressBar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
            if (progressBar != null) {
                i = R.id.viewGradient;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                if (findChildViewById != null) {
                    i = R.id.viewMask;
                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.viewMask);
                    if (findChildViewById2 != null) {
                        return new ForecastProgressBarViewBinding((FrameLayout) rootView, textView, progressBar, findChildViewById, findChildViewById2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

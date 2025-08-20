package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.GradientTextView;
/* loaded from: classes6.dex */
public final class ViewOddsTextViewBinding implements ViewBinding {
    public final GradientTextView gradientTextView;
    private final FrameLayout rootView;
    public final TextView textView;

    private ViewOddsTextViewBinding(FrameLayout rootView, GradientTextView gradientTextView, TextView textView) {
        this.rootView = rootView;
        this.gradientTextView = gradientTextView;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewOddsTextViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewOddsTextViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_odds_text_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewOddsTextViewBinding bind(View rootView) {
        int i = R.id.gradientTextView;
        GradientTextView gradientTextView = (GradientTextView) ViewBindings.findChildViewById(rootView, R.id.gradientTextView);
        if (gradientTextView != null) {
            i = R.id.textView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textView);
            if (textView != null) {
                return new ViewOddsTextViewBinding((FrameLayout) rootView, gradientTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

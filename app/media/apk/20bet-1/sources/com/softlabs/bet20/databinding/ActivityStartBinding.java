package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ActivityStartBinding implements ViewBinding {
    public final TextView internetText;
    private final ConstraintLayout rootView;
    public final FrameLayout topSnackHolder;

    private ActivityStartBinding(ConstraintLayout rootView, TextView internetText, FrameLayout topSnackHolder) {
        this.rootView = rootView;
        this.internetText = internetText;
        this.topSnackHolder = topSnackHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStartBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityStartBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_start, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityStartBinding bind(View rootView) {
        int i = R.id.internetText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
        if (textView != null) {
            i = R.id.topSnackHolder;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.topSnackHolder);
            if (frameLayout != null) {
                return new ActivityStartBinding((ConstraintLayout) rootView, textView, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

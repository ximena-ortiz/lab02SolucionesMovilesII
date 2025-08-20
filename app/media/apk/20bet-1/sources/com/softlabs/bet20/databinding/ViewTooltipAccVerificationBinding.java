package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewTooltipAccVerificationBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tooltipText;

    private ViewTooltipAccVerificationBinding(LinearLayout rootView, TextView tooltipText) {
        this.rootView = rootView;
        this.tooltipText = tooltipText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewTooltipAccVerificationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewTooltipAccVerificationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_tooltip_acc_verification, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewTooltipAccVerificationBinding bind(View rootView) {
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tooltipText);
        if (textView != null) {
            return new ViewTooltipAccVerificationBinding((LinearLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.tooltipText)));
    }
}

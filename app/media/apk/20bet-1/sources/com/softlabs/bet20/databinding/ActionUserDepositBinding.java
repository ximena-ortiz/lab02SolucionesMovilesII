package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ActionUserDepositBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView sumText;

    private ActionUserDepositBinding(FrameLayout rootView, TextView sumText) {
        this.rootView = rootView;
        this.sumText = sumText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActionUserDepositBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionUserDepositBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.action_user_deposit, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActionUserDepositBinding bind(View rootView) {
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.sumText);
        if (textView != null) {
            return new ActionUserDepositBinding((FrameLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.sumText)));
    }
}

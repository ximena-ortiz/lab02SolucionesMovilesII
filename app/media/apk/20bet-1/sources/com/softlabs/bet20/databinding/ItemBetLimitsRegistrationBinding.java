package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemBetLimitsRegistrationBinding implements ViewBinding {
    public final ViewInputFieldWithGrayHintBinding betLimitsAmountView;
    public final View borderAroundLimitType;
    public final TextView inputError;
    public final TextView limitTypeLabel;
    public final TextView limitTypeValue;
    private final ConstraintLayout rootView;

    private ItemBetLimitsRegistrationBinding(ConstraintLayout rootView, ViewInputFieldWithGrayHintBinding betLimitsAmountView, View borderAroundLimitType, TextView inputError, TextView limitTypeLabel, TextView limitTypeValue) {
        this.rootView = rootView;
        this.betLimitsAmountView = betLimitsAmountView;
        this.borderAroundLimitType = borderAroundLimitType;
        this.inputError = inputError;
        this.limitTypeLabel = limitTypeLabel;
        this.limitTypeValue = limitTypeValue;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemBetLimitsRegistrationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemBetLimitsRegistrationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_bet_limits_registration, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemBetLimitsRegistrationBinding bind(View rootView) {
        int i = R.id.betLimitsAmountView;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.betLimitsAmountView);
        if (findChildViewById != null) {
            ViewInputFieldWithGrayHintBinding bind = ViewInputFieldWithGrayHintBinding.bind(findChildViewById);
            i = R.id.borderAroundLimitType;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.borderAroundLimitType);
            if (findChildViewById2 != null) {
                i = R.id.inputError;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.inputError);
                if (textView != null) {
                    i = R.id.limitTypeLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.limitTypeLabel);
                    if (textView2 != null) {
                        i = R.id.limitTypeValue;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.limitTypeValue);
                        if (textView3 != null) {
                            return new ItemBetLimitsRegistrationBinding((ConstraintLayout) rootView, bind, findChildViewById2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

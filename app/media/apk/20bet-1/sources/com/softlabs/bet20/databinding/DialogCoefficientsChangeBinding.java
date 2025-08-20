package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class DialogCoefficientsChangeBinding implements ViewBinding {
    public final ConstraintLayout alwaysLayout;
    public final RadioButton alwaysRadioButton;
    public final TextView alwaysTextView;
    public final ConstraintLayout higherLayout;
    public final RadioButton higherRadioButton;
    public final TextView higherTextView;
    public final ConstraintLayout neverLayout;
    public final RadioButton neverRadioButton;
    public final TextView neverTextView;
    public final Button noButton;
    private final LinearLayout rootView;
    public final GreenButtonView yesButton;

    private DialogCoefficientsChangeBinding(LinearLayout rootView, ConstraintLayout alwaysLayout, RadioButton alwaysRadioButton, TextView alwaysTextView, ConstraintLayout higherLayout, RadioButton higherRadioButton, TextView higherTextView, ConstraintLayout neverLayout, RadioButton neverRadioButton, TextView neverTextView, Button noButton, GreenButtonView yesButton) {
        this.rootView = rootView;
        this.alwaysLayout = alwaysLayout;
        this.alwaysRadioButton = alwaysRadioButton;
        this.alwaysTextView = alwaysTextView;
        this.higherLayout = higherLayout;
        this.higherRadioButton = higherRadioButton;
        this.higherTextView = higherTextView;
        this.neverLayout = neverLayout;
        this.neverRadioButton = neverRadioButton;
        this.neverTextView = neverTextView;
        this.noButton = noButton;
        this.yesButton = yesButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogCoefficientsChangeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogCoefficientsChangeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_coefficients_change, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogCoefficientsChangeBinding bind(View rootView) {
        int i = R.id.alwaysLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.alwaysLayout);
        if (constraintLayout != null) {
            i = R.id.alwaysRadioButton;
            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.alwaysRadioButton);
            if (radioButton != null) {
                i = R.id.alwaysTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.alwaysTextView);
                if (textView != null) {
                    i = R.id.higherLayout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.higherLayout);
                    if (constraintLayout2 != null) {
                        i = R.id.higherRadioButton;
                        RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.higherRadioButton);
                        if (radioButton2 != null) {
                            i = R.id.higherTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.higherTextView);
                            if (textView2 != null) {
                                i = R.id.neverLayout;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.neverLayout);
                                if (constraintLayout3 != null) {
                                    i = R.id.neverRadioButton;
                                    RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.neverRadioButton);
                                    if (radioButton3 != null) {
                                        i = R.id.neverTextView;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.neverTextView);
                                        if (textView3 != null) {
                                            i = R.id.noButton;
                                            Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.noButton);
                                            if (button != null) {
                                                i = R.id.yesButton;
                                                GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.yesButton);
                                                if (greenButtonView != null) {
                                                    return new DialogCoefficientsChangeBinding((LinearLayout) rootView, constraintLayout, radioButton, textView, constraintLayout2, radioButton2, textView2, constraintLayout3, radioButton3, textView3, button, greenButtonView);
                                                }
                                            }
                                        }
                                    }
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

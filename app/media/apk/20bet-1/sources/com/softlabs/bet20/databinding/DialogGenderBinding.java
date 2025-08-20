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
public final class DialogGenderBinding implements ViewBinding {
    public final ConstraintLayout femaleLayout;
    public final RadioButton femaleRadioButton;
    public final TextView femaleTextView;
    public final ConstraintLayout maleLayout;
    public final RadioButton maleRadioButton;
    public final TextView maleTextView;
    public final Button noButton;
    private final LinearLayout rootView;
    public final GreenButtonView yesButton;

    private DialogGenderBinding(LinearLayout rootView, ConstraintLayout femaleLayout, RadioButton femaleRadioButton, TextView femaleTextView, ConstraintLayout maleLayout, RadioButton maleRadioButton, TextView maleTextView, Button noButton, GreenButtonView yesButton) {
        this.rootView = rootView;
        this.femaleLayout = femaleLayout;
        this.femaleRadioButton = femaleRadioButton;
        this.femaleTextView = femaleTextView;
        this.maleLayout = maleLayout;
        this.maleRadioButton = maleRadioButton;
        this.maleTextView = maleTextView;
        this.noButton = noButton;
        this.yesButton = yesButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogGenderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogGenderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_gender, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogGenderBinding bind(View rootView) {
        int i = R.id.femaleLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.femaleLayout);
        if (constraintLayout != null) {
            i = R.id.femaleRadioButton;
            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.femaleRadioButton);
            if (radioButton != null) {
                i = R.id.femaleTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.femaleTextView);
                if (textView != null) {
                    i = R.id.maleLayout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.maleLayout);
                    if (constraintLayout2 != null) {
                        i = R.id.maleRadioButton;
                        RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.maleRadioButton);
                        if (radioButton2 != null) {
                            i = R.id.maleTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.maleTextView);
                            if (textView2 != null) {
                                i = R.id.noButton;
                                Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.noButton);
                                if (button != null) {
                                    i = R.id.yesButton;
                                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.yesButton);
                                    if (greenButtonView != null) {
                                        return new DialogGenderBinding((LinearLayout) rootView, constraintLayout, radioButton, textView, constraintLayout2, radioButton2, textView2, button, greenButtonView);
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

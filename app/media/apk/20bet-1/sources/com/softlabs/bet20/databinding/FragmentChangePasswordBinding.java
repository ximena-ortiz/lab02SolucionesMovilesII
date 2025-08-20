package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class FragmentChangePasswordBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final GreenButtonView changeButton;
    public final TextView fifthMust;
    public final TextView firstMust;
    public final TextView fourthMust;
    public final TextInputEditText newPasswordEditText;
    public final TextInputLayout newPasswordInputContainer;
    public final TextInputEditText oldPasswordEditText;
    public final TextInputLayout oldPasswordInputContainer;
    public final TextView oldPasswordInputError;
    public final TextInputEditText repeatPasswordEditText;
    public final TextInputLayout repeatPasswordInputContainer;
    private final LinearLayout rootView;
    public final TextView secondMust;
    public final TextView thirdMust;

    private FragmentChangePasswordBinding(LinearLayout rootView, CustomActionBar actionBar, GreenButtonView changeButton, TextView fifthMust, TextView firstMust, TextView fourthMust, TextInputEditText newPasswordEditText, TextInputLayout newPasswordInputContainer, TextInputEditText oldPasswordEditText, TextInputLayout oldPasswordInputContainer, TextView oldPasswordInputError, TextInputEditText repeatPasswordEditText, TextInputLayout repeatPasswordInputContainer, TextView secondMust, TextView thirdMust) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.changeButton = changeButton;
        this.fifthMust = fifthMust;
        this.firstMust = firstMust;
        this.fourthMust = fourthMust;
        this.newPasswordEditText = newPasswordEditText;
        this.newPasswordInputContainer = newPasswordInputContainer;
        this.oldPasswordEditText = oldPasswordEditText;
        this.oldPasswordInputContainer = oldPasswordInputContainer;
        this.oldPasswordInputError = oldPasswordInputError;
        this.repeatPasswordEditText = repeatPasswordEditText;
        this.repeatPasswordInputContainer = repeatPasswordInputContainer;
        this.secondMust = secondMust;
        this.thirdMust = thirdMust;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentChangePasswordBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentChangePasswordBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_change_password, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentChangePasswordBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.changeButton;
            GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.changeButton);
            if (greenButtonView != null) {
                i = R.id.fifthMust;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.fifthMust);
                if (textView != null) {
                    i = R.id.firstMust;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.firstMust);
                    if (textView2 != null) {
                        i = R.id.fourthMust;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fourthMust);
                        if (textView3 != null) {
                            i = R.id.newPasswordEditText;
                            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.newPasswordEditText);
                            if (textInputEditText != null) {
                                i = R.id.newPasswordInputContainer;
                                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.newPasswordInputContainer);
                                if (textInputLayout != null) {
                                    i = R.id.oldPasswordEditText;
                                    TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.oldPasswordEditText);
                                    if (textInputEditText2 != null) {
                                        i = R.id.oldPasswordInputContainer;
                                        TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.oldPasswordInputContainer);
                                        if (textInputLayout2 != null) {
                                            i = R.id.oldPasswordInputError;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.oldPasswordInputError);
                                            if (textView4 != null) {
                                                i = R.id.repeatPasswordEditText;
                                                TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordEditText);
                                                if (textInputEditText3 != null) {
                                                    i = R.id.repeatPasswordInputContainer;
                                                    TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordInputContainer);
                                                    if (textInputLayout3 != null) {
                                                        i = R.id.secondMust;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.secondMust);
                                                        if (textView5 != null) {
                                                            i = R.id.thirdMust;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.thirdMust);
                                                            if (textView6 != null) {
                                                                return new FragmentChangePasswordBinding((LinearLayout) rootView, customActionBar, greenButtonView, textView, textView2, textView3, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, textView4, textInputEditText3, textInputLayout3, textView5, textView6);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

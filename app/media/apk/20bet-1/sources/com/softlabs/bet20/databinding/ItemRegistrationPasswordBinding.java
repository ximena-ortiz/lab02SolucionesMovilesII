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
/* loaded from: classes6.dex */
public final class ItemRegistrationPasswordBinding implements ViewBinding {
    public final TextView firstMust;
    public final TextView fourthMust;
    public final TextInputEditText newPasswordEditText;
    public final TextInputLayout newPasswordInputContainer;
    public final LinearLayout passwordView;
    public final TextInputEditText repeatPasswordEditText;
    public final TextInputLayout repeatPasswordInputContainer;
    private final LinearLayout rootView;
    public final TextView secondMust;
    public final TextView thirdMust;

    private ItemRegistrationPasswordBinding(LinearLayout rootView, TextView firstMust, TextView fourthMust, TextInputEditText newPasswordEditText, TextInputLayout newPasswordInputContainer, LinearLayout passwordView, TextInputEditText repeatPasswordEditText, TextInputLayout repeatPasswordInputContainer, TextView secondMust, TextView thirdMust) {
        this.rootView = rootView;
        this.firstMust = firstMust;
        this.fourthMust = fourthMust;
        this.newPasswordEditText = newPasswordEditText;
        this.newPasswordInputContainer = newPasswordInputContainer;
        this.passwordView = passwordView;
        this.repeatPasswordEditText = repeatPasswordEditText;
        this.repeatPasswordInputContainer = repeatPasswordInputContainer;
        this.secondMust = secondMust;
        this.thirdMust = thirdMust;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationPasswordBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationPasswordBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_password, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationPasswordBinding bind(View rootView) {
        int i = R.id.firstMust;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.firstMust);
        if (textView != null) {
            i = R.id.fourthMust;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fourthMust);
            if (textView2 != null) {
                i = R.id.newPasswordEditText;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.newPasswordEditText);
                if (textInputEditText != null) {
                    i = R.id.newPasswordInputContainer;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.newPasswordInputContainer);
                    if (textInputLayout != null) {
                        LinearLayout linearLayout = (LinearLayout) rootView;
                        i = R.id.repeatPasswordEditText;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordEditText);
                        if (textInputEditText2 != null) {
                            i = R.id.repeatPasswordInputContainer;
                            TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordInputContainer);
                            if (textInputLayout2 != null) {
                                i = R.id.secondMust;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.secondMust);
                                if (textView3 != null) {
                                    i = R.id.thirdMust;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.thirdMust);
                                    if (textView4 != null) {
                                        return new ItemRegistrationPasswordBinding(linearLayout, textView, textView2, textInputEditText, textInputLayout, linearLayout, textInputEditText2, textInputLayout2, textView3, textView4);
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

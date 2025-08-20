package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.TimerButton;
/* loaded from: classes6.dex */
public final class ViewEmailConfirmFieldBinding implements ViewBinding {
    public final ViewInputFieldBinding emailCodeView;
    public final FrameLayout emailInputContainer;
    public final LinearLayout emailInputHolder;
    public final TextInputLayout emailInputLayout;
    public final TextInputEditText emailInputText;
    public final TextView inputEmailError;
    private final LinearLayout rootView;
    public final TimerButton sendButton;
    public final View spacer;

    private ViewEmailConfirmFieldBinding(LinearLayout rootView, ViewInputFieldBinding emailCodeView, FrameLayout emailInputContainer, LinearLayout emailInputHolder, TextInputLayout emailInputLayout, TextInputEditText emailInputText, TextView inputEmailError, TimerButton sendButton, View spacer) {
        this.rootView = rootView;
        this.emailCodeView = emailCodeView;
        this.emailInputContainer = emailInputContainer;
        this.emailInputHolder = emailInputHolder;
        this.emailInputLayout = emailInputLayout;
        this.emailInputText = emailInputText;
        this.inputEmailError = inputEmailError;
        this.sendButton = sendButton;
        this.spacer = spacer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewEmailConfirmFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewEmailConfirmFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_email_confirm_field, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewEmailConfirmFieldBinding bind(View rootView) {
        int i = R.id.emailCodeView;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.emailCodeView);
        if (findChildViewById != null) {
            ViewInputFieldBinding bind = ViewInputFieldBinding.bind(findChildViewById);
            i = R.id.emailInputContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.emailInputContainer);
            if (frameLayout != null) {
                i = R.id.emailInputHolder;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.emailInputHolder);
                if (linearLayout != null) {
                    i = R.id.emailInputLayout;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.emailInputLayout);
                    if (textInputLayout != null) {
                        i = R.id.emailInputText;
                        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.emailInputText);
                        if (textInputEditText != null) {
                            i = R.id.inputEmailError;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.inputEmailError);
                            if (textView != null) {
                                i = R.id.sendButton;
                                TimerButton timerButton = (TimerButton) ViewBindings.findChildViewById(rootView, R.id.sendButton);
                                if (timerButton != null) {
                                    i = R.id.spacer;
                                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                    if (findChildViewById2 != null) {
                                        return new ViewEmailConfirmFieldBinding((LinearLayout) rootView, bind, frameLayout, linearLayout, textInputLayout, textInputEditText, textView, timerButton, findChildViewById2);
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

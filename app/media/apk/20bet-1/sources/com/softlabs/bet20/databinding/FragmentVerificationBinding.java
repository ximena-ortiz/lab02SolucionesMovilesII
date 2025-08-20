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
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMH;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.TimerButton;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class FragmentVerificationBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final TextView infoTextView;
    public final TextInputEditText inputEditText;
    public final TextView inputError;
    public final TextInputLayout inputLayout;
    public final TimerButton resendButton;
    private final LinearLayout rootView;
    public final GreenButtonView signInButton;
    public final PlaceHolderModelMH suspendedLayout;
    public final LinearLayout verificationHolder;

    private FragmentVerificationBinding(LinearLayout rootView, CustomActionBar actionBar, TextView infoTextView, TextInputEditText inputEditText, TextView inputError, TextInputLayout inputLayout, TimerButton resendButton, GreenButtonView signInButton, PlaceHolderModelMH suspendedLayout, LinearLayout verificationHolder) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.infoTextView = infoTextView;
        this.inputEditText = inputEditText;
        this.inputError = inputError;
        this.inputLayout = inputLayout;
        this.resendButton = resendButton;
        this.signInButton = signInButton;
        this.suspendedLayout = suspendedLayout;
        this.verificationHolder = verificationHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentVerificationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVerificationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_verification, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentVerificationBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.infoTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.infoTextView);
            if (textView != null) {
                i = R.id.inputEditText;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.inputEditText);
                if (textInputEditText != null) {
                    i = R.id.inputError;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.inputError);
                    if (textView2 != null) {
                        i = R.id.inputLayout;
                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.inputLayout);
                        if (textInputLayout != null) {
                            i = R.id.resendButton;
                            TimerButton timerButton = (TimerButton) ViewBindings.findChildViewById(rootView, R.id.resendButton);
                            if (timerButton != null) {
                                i = R.id.signInButton;
                                GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.signInButton);
                                if (greenButtonView != null) {
                                    i = R.id.suspendedLayout;
                                    PlaceHolderModelMH placeHolderModelMH = (PlaceHolderModelMH) ViewBindings.findChildViewById(rootView, R.id.suspendedLayout);
                                    if (placeHolderModelMH != null) {
                                        i = R.id.verificationHolder;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.verificationHolder);
                                        if (linearLayout != null) {
                                            return new FragmentVerificationBinding((LinearLayout) rootView, customActionBar, textView, textInputEditText, textView2, textInputLayout, timerButton, greenButtonView, placeHolderModelMH, linearLayout);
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

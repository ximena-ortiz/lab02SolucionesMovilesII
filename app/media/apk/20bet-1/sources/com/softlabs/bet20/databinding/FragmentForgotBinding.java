package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMH;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel;
/* loaded from: classes6.dex */
public final class FragmentForgotBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final AppCompatButton changeBtn;
    public final TextView confirmationDescription;
    public final TextView confirmationTitle;
    public final RegistrationInputFieldView emailView;
    public final TextView firstMust;
    public final TextView fourthMust;
    public final TextView internetText;
    public final PlaceHolderModelMH linkExpiredView;
    public final FrameLayout messageSentView;
    public final TextInputEditText newPasswordEditText;
    public final TextInputLayout newPasswordInputContainer;
    public final LinearLayout passwordView;
    public final PhoneSectionModel phoneSection;
    public final ProgressBar progressBar;
    public final TextInputEditText repeatPasswordEditText;
    public final TextInputLayout repeatPasswordInputContainer;
    public final GreenButtonView resetBtn;
    public final GreenButtonView restoreBtn;
    public final LinearLayout restoreView;
    private final LinearLayout rootView;
    public final TextView secondMust;
    public final TextView thirdMust;

    private FragmentForgotBinding(LinearLayout rootView, CustomActionBar actionBar, AppCompatButton changeBtn, TextView confirmationDescription, TextView confirmationTitle, RegistrationInputFieldView emailView, TextView firstMust, TextView fourthMust, TextView internetText, PlaceHolderModelMH linkExpiredView, FrameLayout messageSentView, TextInputEditText newPasswordEditText, TextInputLayout newPasswordInputContainer, LinearLayout passwordView, PhoneSectionModel phoneSection, ProgressBar progressBar, TextInputEditText repeatPasswordEditText, TextInputLayout repeatPasswordInputContainer, GreenButtonView resetBtn, GreenButtonView restoreBtn, LinearLayout restoreView, TextView secondMust, TextView thirdMust) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.changeBtn = changeBtn;
        this.confirmationDescription = confirmationDescription;
        this.confirmationTitle = confirmationTitle;
        this.emailView = emailView;
        this.firstMust = firstMust;
        this.fourthMust = fourthMust;
        this.internetText = internetText;
        this.linkExpiredView = linkExpiredView;
        this.messageSentView = messageSentView;
        this.newPasswordEditText = newPasswordEditText;
        this.newPasswordInputContainer = newPasswordInputContainer;
        this.passwordView = passwordView;
        this.phoneSection = phoneSection;
        this.progressBar = progressBar;
        this.repeatPasswordEditText = repeatPasswordEditText;
        this.repeatPasswordInputContainer = repeatPasswordInputContainer;
        this.resetBtn = resetBtn;
        this.restoreBtn = restoreBtn;
        this.restoreView = restoreView;
        this.secondMust = secondMust;
        this.thirdMust = thirdMust;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentForgotBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentForgotBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_forgot, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentForgotBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.changeBtn;
            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.changeBtn);
            if (appCompatButton != null) {
                i = R.id.confirmationDescription;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.confirmationDescription);
                if (textView != null) {
                    i = R.id.confirmationTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.confirmationTitle);
                    if (textView2 != null) {
                        i = R.id.emailView;
                        RegistrationInputFieldView registrationInputFieldView = (RegistrationInputFieldView) ViewBindings.findChildViewById(rootView, R.id.emailView);
                        if (registrationInputFieldView != null) {
                            i = R.id.firstMust;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.firstMust);
                            if (textView3 != null) {
                                i = R.id.fourthMust;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fourthMust);
                                if (textView4 != null) {
                                    i = R.id.internetText;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                                    if (textView5 != null) {
                                        i = R.id.linkExpiredView;
                                        PlaceHolderModelMH placeHolderModelMH = (PlaceHolderModelMH) ViewBindings.findChildViewById(rootView, R.id.linkExpiredView);
                                        if (placeHolderModelMH != null) {
                                            i = R.id.messageSentView;
                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.messageSentView);
                                            if (frameLayout != null) {
                                                i = R.id.newPasswordEditText;
                                                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.newPasswordEditText);
                                                if (textInputEditText != null) {
                                                    i = R.id.newPasswordInputContainer;
                                                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.newPasswordInputContainer);
                                                    if (textInputLayout != null) {
                                                        i = R.id.passwordView;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.passwordView);
                                                        if (linearLayout != null) {
                                                            i = R.id.phoneSection;
                                                            PhoneSectionModel phoneSectionModel = (PhoneSectionModel) ViewBindings.findChildViewById(rootView, R.id.phoneSection);
                                                            if (phoneSectionModel != null) {
                                                                i = R.id.progressBar;
                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                                                                if (progressBar != null) {
                                                                    i = R.id.repeatPasswordEditText;
                                                                    TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordEditText);
                                                                    if (textInputEditText2 != null) {
                                                                        i = R.id.repeatPasswordInputContainer;
                                                                        TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.repeatPasswordInputContainer);
                                                                        if (textInputLayout2 != null) {
                                                                            i = R.id.resetBtn;
                                                                            GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.resetBtn);
                                                                            if (greenButtonView != null) {
                                                                                i = R.id.restoreBtn;
                                                                                GreenButtonView greenButtonView2 = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.restoreBtn);
                                                                                if (greenButtonView2 != null) {
                                                                                    i = R.id.restoreView;
                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.restoreView);
                                                                                    if (linearLayout2 != null) {
                                                                                        i = R.id.secondMust;
                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.secondMust);
                                                                                        if (textView6 != null) {
                                                                                            i = R.id.thirdMust;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.thirdMust);
                                                                                            if (textView7 != null) {
                                                                                                return new FragmentForgotBinding((LinearLayout) rootView, customActionBar, appCompatButton, textView, textView2, registrationInputFieldView, textView3, textView4, textView5, placeHolderModelMH, frameLayout, textInputEditText, textInputLayout, linearLayout, phoneSectionModel, progressBar, textInputEditText2, textInputLayout2, greenButtonView, greenButtonView2, linearLayout2, textView6, textView7);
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

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMH;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdLoaderView;
import com.softlabs.bet20.architecture.features.start.login.presentation.view.AuthTypeTabLayout;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.FieldModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel;
/* loaded from: classes6.dex */
public final class FragmentLoginBinding implements ViewBinding {
    public final AuthTypeTabLayout authTabLayout;
    public final TextView emailError;
    public final TextInputEditText emailInput;
    public final TextInputLayout emailInputContainer;
    public final LinearLayout emailSection;
    public final TextView forgotButton;
    public final Button guestButton;
    public final ImageView imgLogo;
    public final TextView internetText;
    public final PlaceHolderModelMH loginAlert;
    public final GreenButtonView loginButton;
    public final LinearLayout mainView;
    public final TextInputEditText passwordEditText;
    public final TextView passwordError;
    public final TextInputLayout passwordInputContainer;
    public final FieldModel personalIdField;
    public final PhoneSectionModel phoneSection;
    public final ProgressBar progressBar;
    public final AppCompatButton registrationButton;
    private final ConstraintLayout rootView;
    public final SmartIdLoaderView smartIdLoader;
    public final ImageView supportButton;

    private FragmentLoginBinding(ConstraintLayout rootView, AuthTypeTabLayout authTabLayout, TextView emailError, TextInputEditText emailInput, TextInputLayout emailInputContainer, LinearLayout emailSection, TextView forgotButton, Button guestButton, ImageView imgLogo, TextView internetText, PlaceHolderModelMH loginAlert, GreenButtonView loginButton, LinearLayout mainView, TextInputEditText passwordEditText, TextView passwordError, TextInputLayout passwordInputContainer, FieldModel personalIdField, PhoneSectionModel phoneSection, ProgressBar progressBar, AppCompatButton registrationButton, SmartIdLoaderView smartIdLoader, ImageView supportButton) {
        this.rootView = rootView;
        this.authTabLayout = authTabLayout;
        this.emailError = emailError;
        this.emailInput = emailInput;
        this.emailInputContainer = emailInputContainer;
        this.emailSection = emailSection;
        this.forgotButton = forgotButton;
        this.guestButton = guestButton;
        this.imgLogo = imgLogo;
        this.internetText = internetText;
        this.loginAlert = loginAlert;
        this.loginButton = loginButton;
        this.mainView = mainView;
        this.passwordEditText = passwordEditText;
        this.passwordError = passwordError;
        this.passwordInputContainer = passwordInputContainer;
        this.personalIdField = personalIdField;
        this.phoneSection = phoneSection;
        this.progressBar = progressBar;
        this.registrationButton = registrationButton;
        this.smartIdLoader = smartIdLoader;
        this.supportButton = supportButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLoginBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLoginBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_login, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLoginBinding bind(View rootView) {
        int i = R.id.authTabLayout;
        AuthTypeTabLayout authTypeTabLayout = (AuthTypeTabLayout) ViewBindings.findChildViewById(rootView, R.id.authTabLayout);
        if (authTypeTabLayout != null) {
            i = R.id.emailError;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.emailError);
            if (textView != null) {
                i = R.id.emailInput;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.emailInput);
                if (textInputEditText != null) {
                    i = R.id.emailInputContainer;
                    TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.emailInputContainer);
                    if (textInputLayout != null) {
                        i = R.id.emailSection;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.emailSection);
                        if (linearLayout != null) {
                            i = R.id.forgotButton;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.forgotButton);
                            if (textView2 != null) {
                                i = R.id.guestButton;
                                Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.guestButton);
                                if (button != null) {
                                    i = R.id.imgLogo;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imgLogo);
                                    if (imageView != null) {
                                        i = R.id.internetText;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                                        if (textView3 != null) {
                                            i = R.id.loginAlert;
                                            PlaceHolderModelMH placeHolderModelMH = (PlaceHolderModelMH) ViewBindings.findChildViewById(rootView, R.id.loginAlert);
                                            if (placeHolderModelMH != null) {
                                                i = R.id.loginButton;
                                                GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.loginButton);
                                                if (greenButtonView != null) {
                                                    i = R.id.mainView;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.mainView);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.passwordEditText;
                                                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.passwordEditText);
                                                        if (textInputEditText2 != null) {
                                                            i = R.id.passwordError;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.passwordError);
                                                            if (textView4 != null) {
                                                                i = R.id.passwordInputContainer;
                                                                TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.passwordInputContainer);
                                                                if (textInputLayout2 != null) {
                                                                    i = R.id.personalIdField;
                                                                    FieldModel fieldModel = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.personalIdField);
                                                                    if (fieldModel != null) {
                                                                        i = R.id.phoneSection;
                                                                        PhoneSectionModel phoneSectionModel = (PhoneSectionModel) ViewBindings.findChildViewById(rootView, R.id.phoneSection);
                                                                        if (phoneSectionModel != null) {
                                                                            i = R.id.progressBar;
                                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                                                                            if (progressBar != null) {
                                                                                i = R.id.registrationButton;
                                                                                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.registrationButton);
                                                                                if (appCompatButton != null) {
                                                                                    i = R.id.smartIdLoader;
                                                                                    SmartIdLoaderView smartIdLoaderView = (SmartIdLoaderView) ViewBindings.findChildViewById(rootView, R.id.smartIdLoader);
                                                                                    if (smartIdLoaderView != null) {
                                                                                        i = R.id.supportButton;
                                                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.supportButton);
                                                                                        if (imageView2 != null) {
                                                                                            return new FragmentLoginBinding((ConstraintLayout) rootView, authTypeTabLayout, textView, textInputEditText, textInputLayout, linearLayout, textView2, button, imageView, textView3, placeHolderModelMH, greenButtonView, linearLayout2, textInputEditText2, textView4, textInputLayout2, fieldModel, phoneSectionModel, progressBar, appCompatButton, smartIdLoaderView, imageView2);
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

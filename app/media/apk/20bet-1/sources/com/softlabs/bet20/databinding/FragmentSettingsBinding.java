package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentSettingsBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final FrameLayout biometricIconHolder;
    public final SwitchMaterial biometricSwitch;
    public final ConstraintLayout biometricView;
    public final ActionFieldView changePasswordView;
    public final ActionFieldView changePinView;
    public final ActionFieldView deleteAccountView;
    public final FrameLayout emailIconHolder;
    public final SwitchMaterial emailSwitch;
    public final ConstraintLayout emailView;
    public final FrameLayout fastBetIconHolder;
    public final SwitchMaterial fastBetSwitch;
    public final TextView fastBetText;
    public final ConstraintLayout fastBetView;
    public final ActionFieldView formatOfCoefficientsView;
    public final TextView hintFastBet;
    public final ActionFieldView keyboardTypeView;
    public final ActionFieldView languageView;
    public final ActionFieldView logoutView;
    public final FrameLayout notificationsIconHolder;
    public final SwitchMaterial notificationsSwitch;
    public final ConstraintLayout notificationsView;
    private final LinearLayout rootView;
    public final FrameLayout smsIconHolder;
    public final SwitchMaterial smsSwitch;
    public final ConstraintLayout smsView;

    private FragmentSettingsBinding(LinearLayout rootView, CustomActionBar actionBar, FrameLayout biometricIconHolder, SwitchMaterial biometricSwitch, ConstraintLayout biometricView, ActionFieldView changePasswordView, ActionFieldView changePinView, ActionFieldView deleteAccountView, FrameLayout emailIconHolder, SwitchMaterial emailSwitch, ConstraintLayout emailView, FrameLayout fastBetIconHolder, SwitchMaterial fastBetSwitch, TextView fastBetText, ConstraintLayout fastBetView, ActionFieldView formatOfCoefficientsView, TextView hintFastBet, ActionFieldView keyboardTypeView, ActionFieldView languageView, ActionFieldView logoutView, FrameLayout notificationsIconHolder, SwitchMaterial notificationsSwitch, ConstraintLayout notificationsView, FrameLayout smsIconHolder, SwitchMaterial smsSwitch, ConstraintLayout smsView) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.biometricIconHolder = biometricIconHolder;
        this.biometricSwitch = biometricSwitch;
        this.biometricView = biometricView;
        this.changePasswordView = changePasswordView;
        this.changePinView = changePinView;
        this.deleteAccountView = deleteAccountView;
        this.emailIconHolder = emailIconHolder;
        this.emailSwitch = emailSwitch;
        this.emailView = emailView;
        this.fastBetIconHolder = fastBetIconHolder;
        this.fastBetSwitch = fastBetSwitch;
        this.fastBetText = fastBetText;
        this.fastBetView = fastBetView;
        this.formatOfCoefficientsView = formatOfCoefficientsView;
        this.hintFastBet = hintFastBet;
        this.keyboardTypeView = keyboardTypeView;
        this.languageView = languageView;
        this.logoutView = logoutView;
        this.notificationsIconHolder = notificationsIconHolder;
        this.notificationsSwitch = notificationsSwitch;
        this.notificationsView = notificationsView;
        this.smsIconHolder = smsIconHolder;
        this.smsSwitch = smsSwitch;
        this.smsView = smsView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSettingsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSettingsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_settings, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSettingsBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.biometricIconHolder;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.biometricIconHolder);
            if (frameLayout != null) {
                i = R.id.biometricSwitch;
                SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.biometricSwitch);
                if (switchMaterial != null) {
                    i = R.id.biometricView;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.biometricView);
                    if (constraintLayout != null) {
                        i = R.id.changePasswordView;
                        ActionFieldView actionFieldView = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.changePasswordView);
                        if (actionFieldView != null) {
                            i = R.id.changePinView;
                            ActionFieldView actionFieldView2 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.changePinView);
                            if (actionFieldView2 != null) {
                                i = R.id.deleteAccountView;
                                ActionFieldView actionFieldView3 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.deleteAccountView);
                                if (actionFieldView3 != null) {
                                    i = R.id.emailIconHolder;
                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.emailIconHolder);
                                    if (frameLayout2 != null) {
                                        i = R.id.emailSwitch;
                                        SwitchMaterial switchMaterial2 = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.emailSwitch);
                                        if (switchMaterial2 != null) {
                                            i = R.id.emailView;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.emailView);
                                            if (constraintLayout2 != null) {
                                                i = R.id.fastBetIconHolder;
                                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.fastBetIconHolder);
                                                if (frameLayout3 != null) {
                                                    i = R.id.fastBetSwitch;
                                                    SwitchMaterial switchMaterial3 = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.fastBetSwitch);
                                                    if (switchMaterial3 != null) {
                                                        i = R.id.fastBetText;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.fastBetText);
                                                        if (textView != null) {
                                                            i = R.id.fastBetView;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.fastBetView);
                                                            if (constraintLayout3 != null) {
                                                                i = R.id.formatOfCoefficientsView;
                                                                ActionFieldView actionFieldView4 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.formatOfCoefficientsView);
                                                                if (actionFieldView4 != null) {
                                                                    i = R.id.hintFastBet;
                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.hintFastBet);
                                                                    if (textView2 != null) {
                                                                        i = R.id.keyboardTypeView;
                                                                        ActionFieldView actionFieldView5 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.keyboardTypeView);
                                                                        if (actionFieldView5 != null) {
                                                                            i = R.id.languageView;
                                                                            ActionFieldView actionFieldView6 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.languageView);
                                                                            if (actionFieldView6 != null) {
                                                                                i = R.id.logoutView;
                                                                                ActionFieldView actionFieldView7 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.logoutView);
                                                                                if (actionFieldView7 != null) {
                                                                                    i = R.id.notificationsIconHolder;
                                                                                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.notificationsIconHolder);
                                                                                    if (frameLayout4 != null) {
                                                                                        i = R.id.notificationsSwitch;
                                                                                        SwitchMaterial switchMaterial4 = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.notificationsSwitch);
                                                                                        if (switchMaterial4 != null) {
                                                                                            i = R.id.notificationsView;
                                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.notificationsView);
                                                                                            if (constraintLayout4 != null) {
                                                                                                i = R.id.smsIconHolder;
                                                                                                FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.smsIconHolder);
                                                                                                if (frameLayout5 != null) {
                                                                                                    i = R.id.smsSwitch;
                                                                                                    SwitchMaterial switchMaterial5 = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.smsSwitch);
                                                                                                    if (switchMaterial5 != null) {
                                                                                                        i = R.id.smsView;
                                                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.smsView);
                                                                                                        if (constraintLayout5 != null) {
                                                                                                            return new FragmentSettingsBinding((LinearLayout) rootView, customActionBar, frameLayout, switchMaterial, constraintLayout, actionFieldView, actionFieldView2, actionFieldView3, frameLayout2, switchMaterial2, constraintLayout2, frameLayout3, switchMaterial3, textView, constraintLayout3, actionFieldView4, textView2, actionFieldView5, actionFieldView6, actionFieldView7, frameLayout4, switchMaterial4, constraintLayout4, frameLayout5, switchMaterial5, constraintLayout5);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

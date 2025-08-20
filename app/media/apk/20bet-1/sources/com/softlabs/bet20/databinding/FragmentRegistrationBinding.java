package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdLoaderView;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.EmailModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.FieldModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.RegistrationInfoModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.SwitchModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.views.BetLimitsSectionModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.views.StepView;
/* loaded from: classes6.dex */
public final class FragmentRegistrationBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final FieldModel birthField;
    public final RecyclerView bonusesView;
    public final FieldModel cityField;
    public final GreenButtonView continueButton;
    public final FieldModel countryField;
    public final FieldModel currencyField;
    public final EmailModel emailField;
    public final FieldModel genderField;
    public final LinearLayout holder;
    public final FieldModel iban;
    public final FieldModel idNumberField;
    public final FieldModel latvianPersonalId;
    public final BetLimitsSectionModel limitsSection;
    public final LoaderModel loader;
    public final FieldModel nameField;
    public final IdSwitchModel nationalitySwitch;
    public final PasswordModel passwordFields;
    public final PhoneSectionModel phoneSection;
    public final FieldModel postcodeField;
    public final FieldModel promoCodeField;
    public final SwitchModel promotionSwitch;
    public final TextView recommendText;
    public final FieldModel regionField;
    public final GreenButtonView registrationButton;
    public final RegistrationInfoModel registrationInfo;
    private final FrameLayout rootView;
    public final ScrollView scrollView;
    public final SmartIdLoaderView smartIdLoader;
    public final StepView stepView;
    public final FieldModel streetField;
    public final FieldModel surnameField;

    private FragmentRegistrationBinding(FrameLayout rootView, CustomActionBar actionBar, FieldModel birthField, RecyclerView bonusesView, FieldModel cityField, GreenButtonView continueButton, FieldModel countryField, FieldModel currencyField, EmailModel emailField, FieldModel genderField, LinearLayout holder, FieldModel iban, FieldModel idNumberField, FieldModel latvianPersonalId, BetLimitsSectionModel limitsSection, LoaderModel loader, FieldModel nameField, IdSwitchModel nationalitySwitch, PasswordModel passwordFields, PhoneSectionModel phoneSection, FieldModel postcodeField, FieldModel promoCodeField, SwitchModel promotionSwitch, TextView recommendText, FieldModel regionField, GreenButtonView registrationButton, RegistrationInfoModel registrationInfo, ScrollView scrollView, SmartIdLoaderView smartIdLoader, StepView stepView, FieldModel streetField, FieldModel surnameField) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.birthField = birthField;
        this.bonusesView = bonusesView;
        this.cityField = cityField;
        this.continueButton = continueButton;
        this.countryField = countryField;
        this.currencyField = currencyField;
        this.emailField = emailField;
        this.genderField = genderField;
        this.holder = holder;
        this.iban = iban;
        this.idNumberField = idNumberField;
        this.latvianPersonalId = latvianPersonalId;
        this.limitsSection = limitsSection;
        this.loader = loader;
        this.nameField = nameField;
        this.nationalitySwitch = nationalitySwitch;
        this.passwordFields = passwordFields;
        this.phoneSection = phoneSection;
        this.postcodeField = postcodeField;
        this.promoCodeField = promoCodeField;
        this.promotionSwitch = promotionSwitch;
        this.recommendText = recommendText;
        this.regionField = regionField;
        this.registrationButton = registrationButton;
        this.registrationInfo = registrationInfo;
        this.scrollView = scrollView;
        this.smartIdLoader = smartIdLoader;
        this.stepView = stepView;
        this.streetField = streetField;
        this.surnameField = surnameField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentRegistrationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentRegistrationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_registration, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentRegistrationBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.birthField;
            FieldModel fieldModel = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.birthField);
            if (fieldModel != null) {
                i = R.id.bonusesView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.bonusesView);
                if (recyclerView != null) {
                    i = R.id.cityField;
                    FieldModel fieldModel2 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.cityField);
                    if (fieldModel2 != null) {
                        i = R.id.continueButton;
                        GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.continueButton);
                        if (greenButtonView != null) {
                            i = R.id.countryField;
                            FieldModel fieldModel3 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.countryField);
                            if (fieldModel3 != null) {
                                i = R.id.currencyField;
                                FieldModel fieldModel4 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.currencyField);
                                if (fieldModel4 != null) {
                                    i = R.id.emailField;
                                    EmailModel emailModel = (EmailModel) ViewBindings.findChildViewById(rootView, R.id.emailField);
                                    if (emailModel != null) {
                                        i = R.id.genderField;
                                        FieldModel fieldModel5 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.genderField);
                                        if (fieldModel5 != null) {
                                            i = R.id.holder;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.holder);
                                            if (linearLayout != null) {
                                                i = R.id.iban;
                                                FieldModel fieldModel6 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.iban);
                                                if (fieldModel6 != null) {
                                                    i = R.id.idNumberField;
                                                    FieldModel fieldModel7 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.idNumberField);
                                                    if (fieldModel7 != null) {
                                                        i = R.id.latvianPersonalId;
                                                        FieldModel fieldModel8 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.latvianPersonalId);
                                                        if (fieldModel8 != null) {
                                                            i = R.id.limitsSection;
                                                            BetLimitsSectionModel betLimitsSectionModel = (BetLimitsSectionModel) ViewBindings.findChildViewById(rootView, R.id.limitsSection);
                                                            if (betLimitsSectionModel != null) {
                                                                i = R.id.loader;
                                                                LoaderModel loaderModel = (LoaderModel) ViewBindings.findChildViewById(rootView, R.id.loader);
                                                                if (loaderModel != null) {
                                                                    i = R.id.nameField;
                                                                    FieldModel fieldModel9 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.nameField);
                                                                    if (fieldModel9 != null) {
                                                                        i = R.id.nationalitySwitch;
                                                                        IdSwitchModel idSwitchModel = (IdSwitchModel) ViewBindings.findChildViewById(rootView, R.id.nationalitySwitch);
                                                                        if (idSwitchModel != null) {
                                                                            i = R.id.passwordFields;
                                                                            PasswordModel passwordModel = (PasswordModel) ViewBindings.findChildViewById(rootView, R.id.passwordFields);
                                                                            if (passwordModel != null) {
                                                                                i = R.id.phoneSection;
                                                                                PhoneSectionModel phoneSectionModel = (PhoneSectionModel) ViewBindings.findChildViewById(rootView, R.id.phoneSection);
                                                                                if (phoneSectionModel != null) {
                                                                                    i = R.id.postcodeField;
                                                                                    FieldModel fieldModel10 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.postcodeField);
                                                                                    if (fieldModel10 != null) {
                                                                                        i = R.id.promoCodeField;
                                                                                        FieldModel fieldModel11 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.promoCodeField);
                                                                                        if (fieldModel11 != null) {
                                                                                            i = R.id.promotionSwitch;
                                                                                            SwitchModel switchModel = (SwitchModel) ViewBindings.findChildViewById(rootView, R.id.promotionSwitch);
                                                                                            if (switchModel != null) {
                                                                                                i = R.id.recommendText;
                                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.recommendText);
                                                                                                if (textView != null) {
                                                                                                    i = R.id.regionField;
                                                                                                    FieldModel fieldModel12 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.regionField);
                                                                                                    if (fieldModel12 != null) {
                                                                                                        i = R.id.registrationButton;
                                                                                                        GreenButtonView greenButtonView2 = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.registrationButton);
                                                                                                        if (greenButtonView2 != null) {
                                                                                                            i = R.id.registrationInfo;
                                                                                                            RegistrationInfoModel registrationInfoModel = (RegistrationInfoModel) ViewBindings.findChildViewById(rootView, R.id.registrationInfo);
                                                                                                            if (registrationInfoModel != null) {
                                                                                                                i = R.id.scrollView;
                                                                                                                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(rootView, R.id.scrollView);
                                                                                                                if (scrollView != null) {
                                                                                                                    i = R.id.smartIdLoader;
                                                                                                                    SmartIdLoaderView smartIdLoaderView = (SmartIdLoaderView) ViewBindings.findChildViewById(rootView, R.id.smartIdLoader);
                                                                                                                    if (smartIdLoaderView != null) {
                                                                                                                        i = R.id.stepView;
                                                                                                                        StepView stepView = (StepView) ViewBindings.findChildViewById(rootView, R.id.stepView);
                                                                                                                        if (stepView != null) {
                                                                                                                            i = R.id.streetField;
                                                                                                                            FieldModel fieldModel13 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.streetField);
                                                                                                                            if (fieldModel13 != null) {
                                                                                                                                i = R.id.surnameField;
                                                                                                                                FieldModel fieldModel14 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.surnameField);
                                                                                                                                if (fieldModel14 != null) {
                                                                                                                                    return new FragmentRegistrationBinding((FrameLayout) rootView, customActionBar, fieldModel, recyclerView, fieldModel2, greenButtonView, fieldModel3, fieldModel4, emailModel, fieldModel5, linearLayout, fieldModel6, fieldModel7, fieldModel8, betLimitsSectionModel, loaderModel, fieldModel9, idSwitchModel, passwordModel, phoneSectionModel, fieldModel10, fieldModel11, switchModel, textView, fieldModel12, greenButtonView2, registrationInfoModel, scrollView, smartIdLoaderView, stepView, fieldModel13, fieldModel14);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

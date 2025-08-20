package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderForListView;
import com.softlabs.bet20.architecture.features.userInfo.presentation.view.PhoneSectionView;
import com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView;
/* loaded from: classes6.dex */
public final class FragmentUserInfoBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final UserInfoFieldView addressField;
    public final UserInfoFieldView birthField;
    public final UserInfoFieldView cityField;
    public final UserInfoFieldView countryField;
    public final UserInfoFieldView currencyField;
    public final UserInfoFieldView emailField;
    public final EmptyDataView errorView;
    public final AppCompatTextView hintCard;
    public final LinearLayout holder;
    public final UserInfoFieldView ibanField;
    public final LoaderForListView loaderList;
    public final UserInfoFieldView nameField;
    public final UserInfoFieldView personalCodeField;
    public final PhoneSectionView phoneSection;
    public final AppCompatButton requestToChangeDataButton;
    private final LinearLayout rootView;
    public final GreenButtonView saveButton;
    public final ScrollView scrollView;
    public final UserInfoFieldView surnameField;
    public final UserInfoFieldView zipField;

    private FragmentUserInfoBinding(LinearLayout rootView, CustomActionBar actionBar, UserInfoFieldView addressField, UserInfoFieldView birthField, UserInfoFieldView cityField, UserInfoFieldView countryField, UserInfoFieldView currencyField, UserInfoFieldView emailField, EmptyDataView errorView, AppCompatTextView hintCard, LinearLayout holder, UserInfoFieldView ibanField, LoaderForListView loaderList, UserInfoFieldView nameField, UserInfoFieldView personalCodeField, PhoneSectionView phoneSection, AppCompatButton requestToChangeDataButton, GreenButtonView saveButton, ScrollView scrollView, UserInfoFieldView surnameField, UserInfoFieldView zipField) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.addressField = addressField;
        this.birthField = birthField;
        this.cityField = cityField;
        this.countryField = countryField;
        this.currencyField = currencyField;
        this.emailField = emailField;
        this.errorView = errorView;
        this.hintCard = hintCard;
        this.holder = holder;
        this.ibanField = ibanField;
        this.loaderList = loaderList;
        this.nameField = nameField;
        this.personalCodeField = personalCodeField;
        this.phoneSection = phoneSection;
        this.requestToChangeDataButton = requestToChangeDataButton;
        this.saveButton = saveButton;
        this.scrollView = scrollView;
        this.surnameField = surnameField;
        this.zipField = zipField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentUserInfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentUserInfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_user_info, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentUserInfoBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.addressField;
            UserInfoFieldView userInfoFieldView = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.addressField);
            if (userInfoFieldView != null) {
                i = R.id.birthField;
                UserInfoFieldView userInfoFieldView2 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.birthField);
                if (userInfoFieldView2 != null) {
                    i = R.id.cityField;
                    UserInfoFieldView userInfoFieldView3 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.cityField);
                    if (userInfoFieldView3 != null) {
                        i = R.id.countryField;
                        UserInfoFieldView userInfoFieldView4 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.countryField);
                        if (userInfoFieldView4 != null) {
                            i = R.id.currencyField;
                            UserInfoFieldView userInfoFieldView5 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.currencyField);
                            if (userInfoFieldView5 != null) {
                                i = R.id.emailField;
                                UserInfoFieldView userInfoFieldView6 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.emailField);
                                if (userInfoFieldView6 != null) {
                                    i = R.id.errorView;
                                    EmptyDataView emptyDataView = (EmptyDataView) ViewBindings.findChildViewById(rootView, R.id.errorView);
                                    if (emptyDataView != null) {
                                        i = R.id.hintCard;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, R.id.hintCard);
                                        if (appCompatTextView != null) {
                                            LinearLayout linearLayout = (LinearLayout) rootView;
                                            i = R.id.ibanField;
                                            UserInfoFieldView userInfoFieldView7 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.ibanField);
                                            if (userInfoFieldView7 != null) {
                                                i = R.id.loaderList;
                                                LoaderForListView loaderForListView = (LoaderForListView) ViewBindings.findChildViewById(rootView, R.id.loaderList);
                                                if (loaderForListView != null) {
                                                    i = R.id.nameField;
                                                    UserInfoFieldView userInfoFieldView8 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.nameField);
                                                    if (userInfoFieldView8 != null) {
                                                        i = R.id.personalCodeField;
                                                        UserInfoFieldView userInfoFieldView9 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.personalCodeField);
                                                        if (userInfoFieldView9 != null) {
                                                            i = R.id.phoneSection;
                                                            PhoneSectionView phoneSectionView = (PhoneSectionView) ViewBindings.findChildViewById(rootView, R.id.phoneSection);
                                                            if (phoneSectionView != null) {
                                                                i = R.id.requestToChangeDataButton;
                                                                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.requestToChangeDataButton);
                                                                if (appCompatButton != null) {
                                                                    i = R.id.saveButton;
                                                                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.saveButton);
                                                                    if (greenButtonView != null) {
                                                                        i = R.id.scrollView;
                                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(rootView, R.id.scrollView);
                                                                        if (scrollView != null) {
                                                                            i = R.id.surnameField;
                                                                            UserInfoFieldView userInfoFieldView10 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.surnameField);
                                                                            if (userInfoFieldView10 != null) {
                                                                                i = R.id.zipField;
                                                                                UserInfoFieldView userInfoFieldView11 = (UserInfoFieldView) ViewBindings.findChildViewById(rootView, R.id.zipField);
                                                                                if (userInfoFieldView11 != null) {
                                                                                    return new FragmentUserInfoBinding(linearLayout, customActionBar, userInfoFieldView, userInfoFieldView2, userInfoFieldView3, userInfoFieldView4, userInfoFieldView5, userInfoFieldView6, emptyDataView, appCompatTextView, linearLayout, userInfoFieldView7, loaderForListView, userInfoFieldView8, userInfoFieldView9, phoneSectionView, appCompatButton, greenButtonView, scrollView, userInfoFieldView10, userInfoFieldView11);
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

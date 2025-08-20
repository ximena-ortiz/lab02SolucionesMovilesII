package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentAboutApplicationBinding implements ViewBinding {
    public final ActionFieldView aboutView;
    public final CustomActionBar actionBar;
    public final ActionFieldView bettingRulesView;
    public final ActionFieldView faqView;
    public final ImageView imgLogo;
    public final ActionFieldView mainSourceView;
    public final ActionFieldView privacyView;
    public final ActionFieldView refundView;
    public final ActionFieldView responsibleView;
    private final LinearLayout rootView;
    public final ActionFieldView termsView;
    public final TextView versionNumber;

    private FragmentAboutApplicationBinding(LinearLayout rootView, ActionFieldView aboutView, CustomActionBar actionBar, ActionFieldView bettingRulesView, ActionFieldView faqView, ImageView imgLogo, ActionFieldView mainSourceView, ActionFieldView privacyView, ActionFieldView refundView, ActionFieldView responsibleView, ActionFieldView termsView, TextView versionNumber) {
        this.rootView = rootView;
        this.aboutView = aboutView;
        this.actionBar = actionBar;
        this.bettingRulesView = bettingRulesView;
        this.faqView = faqView;
        this.imgLogo = imgLogo;
        this.mainSourceView = mainSourceView;
        this.privacyView = privacyView;
        this.refundView = refundView;
        this.responsibleView = responsibleView;
        this.termsView = termsView;
        this.versionNumber = versionNumber;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAboutApplicationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentAboutApplicationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_about_application, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentAboutApplicationBinding bind(View rootView) {
        int i = R.id.aboutView;
        ActionFieldView actionFieldView = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.aboutView);
        if (actionFieldView != null) {
            i = R.id.actionBar;
            CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
            if (customActionBar != null) {
                i = R.id.bettingRulesView;
                ActionFieldView actionFieldView2 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.bettingRulesView);
                if (actionFieldView2 != null) {
                    i = R.id.faqView;
                    ActionFieldView actionFieldView3 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.faqView);
                    if (actionFieldView3 != null) {
                        i = R.id.imgLogo;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imgLogo);
                        if (imageView != null) {
                            i = R.id.mainSourceView;
                            ActionFieldView actionFieldView4 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.mainSourceView);
                            if (actionFieldView4 != null) {
                                i = R.id.privacyView;
                                ActionFieldView actionFieldView5 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.privacyView);
                                if (actionFieldView5 != null) {
                                    i = R.id.refundView;
                                    ActionFieldView actionFieldView6 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.refundView);
                                    if (actionFieldView6 != null) {
                                        i = R.id.responsibleView;
                                        ActionFieldView actionFieldView7 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.responsibleView);
                                        if (actionFieldView7 != null) {
                                            i = R.id.termsView;
                                            ActionFieldView actionFieldView8 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.termsView);
                                            if (actionFieldView8 != null) {
                                                i = R.id.version_number;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.version_number);
                                                if (textView != null) {
                                                    return new FragmentAboutApplicationBinding((LinearLayout) rootView, actionFieldView, customActionBar, actionFieldView2, actionFieldView3, imageView, actionFieldView4, actionFieldView5, actionFieldView6, actionFieldView7, actionFieldView8, textView);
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

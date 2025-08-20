package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class FragmentMoreBinding implements ViewBinding {
    public final ActionFieldView aboutAppView;
    public final TextView balanceHeader;
    public final ConstraintLayout balanceView;
    public final LinearLayout buttonsLayout;
    public final LinearLayout casinoLayout;
    public final LinearLayout containerLayout;
    public final ActionFieldView forecastView;
    public final ConstraintLayout holder;
    public final LinearLayout layoutDots;
    public final ActionFieldView liveCasinoView;
    public final ActionFieldView liveView;
    public final LoaderView loader;
    public final LinearLayout moneyView;
    public final ActionFieldView promotionsField;
    public final LinearLayout promotionsLayout;
    public final ActionFieldView racingView;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollView;
    public final ActionFieldView settingsView;
    public final AppCompatButton signInBtn;
    public final GreenButtonView signUpBtn;
    public final LinearLayout signView;
    public final ActionFieldView slotsView;
    public final ActionFieldView sportsView;
    public final ActionFieldView statisticsView;
    public final ActionFieldView supportChatView;
    public final ViewPager2 viewPager;
    public final ActionFieldView vipCasinoView;
    public final ActionFieldView vipSportView;
    public final TextView withdrawalHeader;
    public final ConstraintLayout withdrawalView;

    private FragmentMoreBinding(ConstraintLayout rootView, ActionFieldView aboutAppView, TextView balanceHeader, ConstraintLayout balanceView, LinearLayout buttonsLayout, LinearLayout casinoLayout, LinearLayout containerLayout, ActionFieldView forecastView, ConstraintLayout holder, LinearLayout layoutDots, ActionFieldView liveCasinoView, ActionFieldView liveView, LoaderView loader, LinearLayout moneyView, ActionFieldView promotionsField, LinearLayout promotionsLayout, ActionFieldView racingView, NestedScrollView scrollView, ActionFieldView settingsView, AppCompatButton signInBtn, GreenButtonView signUpBtn, LinearLayout signView, ActionFieldView slotsView, ActionFieldView sportsView, ActionFieldView statisticsView, ActionFieldView supportChatView, ViewPager2 viewPager, ActionFieldView vipCasinoView, ActionFieldView vipSportView, TextView withdrawalHeader, ConstraintLayout withdrawalView) {
        this.rootView = rootView;
        this.aboutAppView = aboutAppView;
        this.balanceHeader = balanceHeader;
        this.balanceView = balanceView;
        this.buttonsLayout = buttonsLayout;
        this.casinoLayout = casinoLayout;
        this.containerLayout = containerLayout;
        this.forecastView = forecastView;
        this.holder = holder;
        this.layoutDots = layoutDots;
        this.liveCasinoView = liveCasinoView;
        this.liveView = liveView;
        this.loader = loader;
        this.moneyView = moneyView;
        this.promotionsField = promotionsField;
        this.promotionsLayout = promotionsLayout;
        this.racingView = racingView;
        this.scrollView = scrollView;
        this.settingsView = settingsView;
        this.signInBtn = signInBtn;
        this.signUpBtn = signUpBtn;
        this.signView = signView;
        this.slotsView = slotsView;
        this.sportsView = sportsView;
        this.statisticsView = statisticsView;
        this.supportChatView = supportChatView;
        this.viewPager = viewPager;
        this.vipCasinoView = vipCasinoView;
        this.vipSportView = vipSportView;
        this.withdrawalHeader = withdrawalHeader;
        this.withdrawalView = withdrawalView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentMoreBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentMoreBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_more, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentMoreBinding bind(View rootView) {
        int i = R.id.aboutAppView;
        ActionFieldView actionFieldView = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.aboutAppView);
        if (actionFieldView != null) {
            i = R.id.balanceHeader;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.balanceHeader);
            if (textView != null) {
                i = R.id.balanceView;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.balanceView);
                if (constraintLayout != null) {
                    i = R.id.buttonsLayout;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.buttonsLayout);
                    if (linearLayout != null) {
                        i = R.id.casinoLayout;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.casinoLayout);
                        if (linearLayout2 != null) {
                            i = R.id.containerLayout;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.containerLayout);
                            if (linearLayout3 != null) {
                                i = R.id.forecastView;
                                ActionFieldView actionFieldView2 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.forecastView);
                                if (actionFieldView2 != null) {
                                    i = R.id.holder;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.holder);
                                    if (constraintLayout2 != null) {
                                        i = R.id.layoutDots;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.layoutDots);
                                        if (linearLayout4 != null) {
                                            i = R.id.liveCasinoView;
                                            ActionFieldView actionFieldView3 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.liveCasinoView);
                                            if (actionFieldView3 != null) {
                                                i = R.id.liveView;
                                                ActionFieldView actionFieldView4 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.liveView);
                                                if (actionFieldView4 != null) {
                                                    i = R.id.loader;
                                                    LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loader);
                                                    if (loaderView != null) {
                                                        i = R.id.moneyView;
                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.moneyView);
                                                        if (linearLayout5 != null) {
                                                            i = R.id.promotionsField;
                                                            ActionFieldView actionFieldView5 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.promotionsField);
                                                            if (actionFieldView5 != null) {
                                                                i = R.id.promotionsLayout;
                                                                LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.promotionsLayout);
                                                                if (linearLayout6 != null) {
                                                                    i = R.id.racingView;
                                                                    ActionFieldView actionFieldView6 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.racingView);
                                                                    if (actionFieldView6 != null) {
                                                                        i = R.id.scrollView;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.scrollView);
                                                                        if (nestedScrollView != null) {
                                                                            i = R.id.settingsView;
                                                                            ActionFieldView actionFieldView7 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.settingsView);
                                                                            if (actionFieldView7 != null) {
                                                                                i = R.id.signInBtn;
                                                                                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.signInBtn);
                                                                                if (appCompatButton != null) {
                                                                                    i = R.id.signUpBtn;
                                                                                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.signUpBtn);
                                                                                    if (greenButtonView != null) {
                                                                                        i = R.id.signView;
                                                                                        LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.signView);
                                                                                        if (linearLayout7 != null) {
                                                                                            i = R.id.slotsView;
                                                                                            ActionFieldView actionFieldView8 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.slotsView);
                                                                                            if (actionFieldView8 != null) {
                                                                                                i = R.id.sportsView;
                                                                                                ActionFieldView actionFieldView9 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.sportsView);
                                                                                                if (actionFieldView9 != null) {
                                                                                                    i = R.id.statisticsView;
                                                                                                    ActionFieldView actionFieldView10 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.statisticsView);
                                                                                                    if (actionFieldView10 != null) {
                                                                                                        i = R.id.supportChatView;
                                                                                                        ActionFieldView actionFieldView11 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.supportChatView);
                                                                                                        if (actionFieldView11 != null) {
                                                                                                            i = R.id.viewPager;
                                                                                                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.viewPager);
                                                                                                            if (viewPager2 != null) {
                                                                                                                i = R.id.vipCasinoView;
                                                                                                                ActionFieldView actionFieldView12 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.vipCasinoView);
                                                                                                                if (actionFieldView12 != null) {
                                                                                                                    i = R.id.vipSportView;
                                                                                                                    ActionFieldView actionFieldView13 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.vipSportView);
                                                                                                                    if (actionFieldView13 != null) {
                                                                                                                        i = R.id.withdrawalHeader;
                                                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.withdrawalHeader);
                                                                                                                        if (textView2 != null) {
                                                                                                                            i = R.id.withdrawalView;
                                                                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.withdrawalView);
                                                                                                                            if (constraintLayout3 != null) {
                                                                                                                                return new FragmentMoreBinding((ConstraintLayout) rootView, actionFieldView, textView, constraintLayout, linearLayout, linearLayout2, linearLayout3, actionFieldView2, constraintLayout2, linearLayout4, actionFieldView3, actionFieldView4, loaderView, linearLayout5, actionFieldView5, linearLayout6, actionFieldView6, nestedScrollView, actionFieldView7, appCompatButton, greenButtonView, linearLayout7, actionFieldView8, actionFieldView9, actionFieldView10, actionFieldView11, viewPager2, actionFieldView12, actionFieldView13, textView2, constraintLayout3);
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

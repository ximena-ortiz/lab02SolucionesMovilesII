package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
/* loaded from: classes6.dex */
public final class FragmentUserProfileBinding implements ViewBinding {
    public final ActionFieldView aboutView;
    public final ActionFieldView accountVerificationView;
    public final RelativeLayout actionBar;
    public final TextView avatarTextView;
    public final ItemHomelobbyUserBalanceBannerBinding balanceView;
    public final ActionFieldView betLimitsView;
    public final ActionFieldView casinoBonusView;
    public final ActionFieldView gamingToolsView;
    public final ActionFieldView promotionHistoryView;
    public final LinearLayout promotionsLayout;
    public final SwipeRefreshLayout refreshLayout;
    private final LinearLayout rootView;
    public final FrameLayout settingsIcon;
    public final View spacer;
    public final ActionFieldView sportBonusView;
    public final ActionFieldView supportView;
    public final ActionFieldView transactionHistoryView;
    public final TextView tvUsername;
    public final FrameLayout userInfoIcon;
    public final LinearLayout userProfile;
    public final ActionFieldView vipCasinoView;
    public final ActionFieldView vipSportView;
    public final ActionFieldView withdrawalView;

    private FragmentUserProfileBinding(LinearLayout rootView, ActionFieldView aboutView, ActionFieldView accountVerificationView, RelativeLayout actionBar, TextView avatarTextView, ItemHomelobbyUserBalanceBannerBinding balanceView, ActionFieldView betLimitsView, ActionFieldView casinoBonusView, ActionFieldView gamingToolsView, ActionFieldView promotionHistoryView, LinearLayout promotionsLayout, SwipeRefreshLayout refreshLayout, FrameLayout settingsIcon, View spacer, ActionFieldView sportBonusView, ActionFieldView supportView, ActionFieldView transactionHistoryView, TextView tvUsername, FrameLayout userInfoIcon, LinearLayout userProfile, ActionFieldView vipCasinoView, ActionFieldView vipSportView, ActionFieldView withdrawalView) {
        this.rootView = rootView;
        this.aboutView = aboutView;
        this.accountVerificationView = accountVerificationView;
        this.actionBar = actionBar;
        this.avatarTextView = avatarTextView;
        this.balanceView = balanceView;
        this.betLimitsView = betLimitsView;
        this.casinoBonusView = casinoBonusView;
        this.gamingToolsView = gamingToolsView;
        this.promotionHistoryView = promotionHistoryView;
        this.promotionsLayout = promotionsLayout;
        this.refreshLayout = refreshLayout;
        this.settingsIcon = settingsIcon;
        this.spacer = spacer;
        this.sportBonusView = sportBonusView;
        this.supportView = supportView;
        this.transactionHistoryView = transactionHistoryView;
        this.tvUsername = tvUsername;
        this.userInfoIcon = userInfoIcon;
        this.userProfile = userProfile;
        this.vipCasinoView = vipCasinoView;
        this.vipSportView = vipSportView;
        this.withdrawalView = withdrawalView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentUserProfileBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentUserProfileBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_user_profile, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentUserProfileBinding bind(View rootView) {
        int i = R.id.aboutView;
        ActionFieldView actionFieldView = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.aboutView);
        if (actionFieldView != null) {
            i = R.id.accountVerificationView;
            ActionFieldView actionFieldView2 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.accountVerificationView);
            if (actionFieldView2 != null) {
                i = R.id.actionBar;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.actionBar);
                if (relativeLayout != null) {
                    i = R.id.avatarTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.avatarTextView);
                    if (textView != null) {
                        i = R.id.balanceView;
                        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.balanceView);
                        if (findChildViewById != null) {
                            ItemHomelobbyUserBalanceBannerBinding bind = ItemHomelobbyUserBalanceBannerBinding.bind(findChildViewById);
                            i = R.id.betLimitsView;
                            ActionFieldView actionFieldView3 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.betLimitsView);
                            if (actionFieldView3 != null) {
                                i = R.id.casinoBonusView;
                                ActionFieldView actionFieldView4 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.casinoBonusView);
                                if (actionFieldView4 != null) {
                                    i = R.id.gamingToolsView;
                                    ActionFieldView actionFieldView5 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.gamingToolsView);
                                    if (actionFieldView5 != null) {
                                        i = R.id.promotionHistoryView;
                                        ActionFieldView actionFieldView6 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.promotionHistoryView);
                                        if (actionFieldView6 != null) {
                                            i = R.id.promotionsLayout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.promotionsLayout);
                                            if (linearLayout != null) {
                                                i = R.id.refreshLayout;
                                                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
                                                if (swipeRefreshLayout != null) {
                                                    i = R.id.settingsIcon;
                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.settingsIcon);
                                                    if (frameLayout != null) {
                                                        i = R.id.spacer;
                                                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                                        if (findChildViewById2 != null) {
                                                            i = R.id.sportBonusView;
                                                            ActionFieldView actionFieldView7 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.sportBonusView);
                                                            if (actionFieldView7 != null) {
                                                                i = R.id.supportView;
                                                                ActionFieldView actionFieldView8 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.supportView);
                                                                if (actionFieldView8 != null) {
                                                                    i = R.id.transactionHistoryView;
                                                                    ActionFieldView actionFieldView9 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.transactionHistoryView);
                                                                    if (actionFieldView9 != null) {
                                                                        i = R.id.tvUsername;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tvUsername);
                                                                        if (textView2 != null) {
                                                                            i = R.id.userInfoIcon;
                                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.userInfoIcon);
                                                                            if (frameLayout2 != null) {
                                                                                LinearLayout linearLayout2 = (LinearLayout) rootView;
                                                                                i = R.id.vipCasinoView;
                                                                                ActionFieldView actionFieldView10 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.vipCasinoView);
                                                                                if (actionFieldView10 != null) {
                                                                                    i = R.id.vipSportView;
                                                                                    ActionFieldView actionFieldView11 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.vipSportView);
                                                                                    if (actionFieldView11 != null) {
                                                                                        i = R.id.withdrawalView;
                                                                                        ActionFieldView actionFieldView12 = (ActionFieldView) ViewBindings.findChildViewById(rootView, R.id.withdrawalView);
                                                                                        if (actionFieldView12 != null) {
                                                                                            return new FragmentUserProfileBinding(linearLayout2, actionFieldView, actionFieldView2, relativeLayout, textView, bind, actionFieldView3, actionFieldView4, actionFieldView5, actionFieldView6, linearLayout, swipeRefreshLayout, frameLayout, findChildViewById2, actionFieldView7, actionFieldView8, actionFieldView9, textView2, frameLayout2, linearLayout2, actionFieldView10, actionFieldView11, actionFieldView12);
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

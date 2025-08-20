package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class BettersTournamentStartsBinding implements ViewBinding {
    public final Group authorizedUserButtons;
    public final GreenButtonView btnJoin;
    public final AppCompatButton btnLeaderboards;
    public final AppCompatButton btnLeaderboardsGuest;
    public final TextView daysLeft;
    public final TextView description;
    public final TextView labelPrizeFund;
    private final CardView rootView;
    public final TextView title;
    public final TextView valuePrizeFund;
    public final View view1;

    private BettersTournamentStartsBinding(CardView rootView, Group authorizedUserButtons, GreenButtonView btnJoin, AppCompatButton btnLeaderboards, AppCompatButton btnLeaderboardsGuest, TextView daysLeft, TextView description, TextView labelPrizeFund, TextView title, TextView valuePrizeFund, View view1) {
        this.rootView = rootView;
        this.authorizedUserButtons = authorizedUserButtons;
        this.btnJoin = btnJoin;
        this.btnLeaderboards = btnLeaderboards;
        this.btnLeaderboardsGuest = btnLeaderboardsGuest;
        this.daysLeft = daysLeft;
        this.description = description;
        this.labelPrizeFund = labelPrizeFund;
        this.title = title;
        this.valuePrizeFund = valuePrizeFund;
        this.view1 = view1;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static BettersTournamentStartsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BettersTournamentStartsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.betters_tournament_starts, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BettersTournamentStartsBinding bind(View rootView) {
        int i = R.id.authorizedUserButtons;
        Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.authorizedUserButtons);
        if (group != null) {
            i = R.id.btnJoin;
            GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.btnJoin);
            if (greenButtonView != null) {
                i = R.id.btnLeaderboards;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.btnLeaderboards);
                if (appCompatButton != null) {
                    i = R.id.btnLeaderboardsGuest;
                    AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.btnLeaderboardsGuest);
                    if (appCompatButton2 != null) {
                        i = R.id.daysLeft;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.daysLeft);
                        if (textView != null) {
                            i = R.id.description;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.description);
                            if (textView2 != null) {
                                i = R.id.labelPrizeFund;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.labelPrizeFund);
                                if (textView3 != null) {
                                    i = R.id.title;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                                    if (textView4 != null) {
                                        i = R.id.valuePrizeFund;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.valuePrizeFund);
                                        if (textView5 != null) {
                                            i = R.id.view1;
                                            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.view1);
                                            if (findChildViewById != null) {
                                                return new BettersTournamentStartsBinding((CardView) rootView, group, greenButtonView, appCompatButton, appCompatButton2, textView, textView2, textView3, textView4, textView5, findChildViewById);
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

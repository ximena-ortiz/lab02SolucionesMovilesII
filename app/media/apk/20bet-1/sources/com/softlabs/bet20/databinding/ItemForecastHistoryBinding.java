package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.MultibetStatusView;
import com.softlabs.bet20.architecture.features.my_bets.presentation.SportIconsView;
/* loaded from: classes6.dex */
public final class ItemForecastHistoryBinding implements ViewBinding {
    public final View bottomSpacer;
    public final TextView dateForecastText;
    public final TextView forecastLobbyTitle;
    public final MultibetStatusView forecastStatusesView;
    public final TextView idForecastText;
    public final View line;
    public final TextView outcomeWinValue100;
    public final TextView outcomeWinValue1000;
    public final TextView outcomeWinValue50;
    public final TextView outcomesNumberTextView;
    private final ConstraintLayout rootView;
    public final TextView separatorDot;
    public final SportIconsView sportIconsView;
    public final TextView statusText;

    private ItemForecastHistoryBinding(ConstraintLayout rootView, View bottomSpacer, TextView dateForecastText, TextView forecastLobbyTitle, MultibetStatusView forecastStatusesView, TextView idForecastText, View line, TextView outcomeWinValue100, TextView outcomeWinValue1000, TextView outcomeWinValue50, TextView outcomesNumberTextView, TextView separatorDot, SportIconsView sportIconsView, TextView statusText) {
        this.rootView = rootView;
        this.bottomSpacer = bottomSpacer;
        this.dateForecastText = dateForecastText;
        this.forecastLobbyTitle = forecastLobbyTitle;
        this.forecastStatusesView = forecastStatusesView;
        this.idForecastText = idForecastText;
        this.line = line;
        this.outcomeWinValue100 = outcomeWinValue100;
        this.outcomeWinValue1000 = outcomeWinValue1000;
        this.outcomeWinValue50 = outcomeWinValue50;
        this.outcomesNumberTextView = outcomesNumberTextView;
        this.separatorDot = separatorDot;
        this.sportIconsView = sportIconsView;
        this.statusText = statusText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemForecastHistoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemForecastHistoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_forecast_history, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemForecastHistoryBinding bind(View rootView) {
        int i = R.id.bottomSpacer;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.bottomSpacer);
        if (findChildViewById != null) {
            i = R.id.dateForecastText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.dateForecastText);
            if (textView != null) {
                i = R.id.forecastLobbyTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.forecastLobbyTitle);
                if (textView2 != null) {
                    i = R.id.forecastStatusesView;
                    MultibetStatusView multibetStatusView = (MultibetStatusView) ViewBindings.findChildViewById(rootView, R.id.forecastStatusesView);
                    if (multibetStatusView != null) {
                        i = R.id.idForecastText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.idForecastText);
                        if (textView3 != null) {
                            i = R.id.line;
                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.line);
                            if (findChildViewById2 != null) {
                                i = R.id.outcomeWinValue100;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.outcomeWinValue100);
                                if (textView4 != null) {
                                    i = R.id.outcomeWinValue1000;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.outcomeWinValue1000);
                                    if (textView5 != null) {
                                        i = R.id.outcomeWinValue50;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.outcomeWinValue50);
                                        if (textView6 != null) {
                                            i = R.id.outcomesNumberTextView;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.outcomesNumberTextView);
                                            if (textView7 != null) {
                                                i = R.id.separatorDot;
                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.separatorDot);
                                                if (textView8 != null) {
                                                    i = R.id.sportIconsView;
                                                    SportIconsView sportIconsView = (SportIconsView) ViewBindings.findChildViewById(rootView, R.id.sportIconsView);
                                                    if (sportIconsView != null) {
                                                        i = R.id.statusText;
                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.statusText);
                                                        if (textView9 != null) {
                                                            return new ItemForecastHistoryBinding((ConstraintLayout) rootView, findChildViewById, textView, textView2, multibetStatusView, textView3, findChildViewById2, textView4, textView5, textView6, textView7, textView8, sportIconsView, textView9);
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

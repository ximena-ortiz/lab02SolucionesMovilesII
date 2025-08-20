package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class BettersTournamentPersonInGameBinding implements ViewBinding {
    public final TextView daysLeft;
    public final RecyclerView recyclerView;
    private final CardView rootView;
    public final View stopWatchImg;
    public final TextView title;

    private BettersTournamentPersonInGameBinding(CardView rootView, TextView daysLeft, RecyclerView recyclerView, View stopWatchImg, TextView title) {
        this.rootView = rootView;
        this.daysLeft = daysLeft;
        this.recyclerView = recyclerView;
        this.stopWatchImg = stopWatchImg;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static BettersTournamentPersonInGameBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BettersTournamentPersonInGameBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.betters_tournament_person_in_game, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BettersTournamentPersonInGameBinding bind(View rootView) {
        int i = R.id.daysLeft;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.daysLeft);
        if (textView != null) {
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerView);
            if (recyclerView != null) {
                i = R.id.stopWatchImg;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.stopWatchImg);
                if (findChildViewById != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                    if (textView2 != null) {
                        return new BettersTournamentPersonInGameBinding((CardView) rootView, textView, recyclerView, findChildViewById, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

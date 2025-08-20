package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class BettersTournamentWinBinding implements ViewBinding {
    public final TextView congratulationLabel;
    public final ImageView imageViewArrow1;
    public final ImageView imageViewTournamentWin;
    private final CardView rootView;
    public final TextView startSoonLabel;
    public final TextView title;

    private BettersTournamentWinBinding(CardView rootView, TextView congratulationLabel, ImageView imageViewArrow1, ImageView imageViewTournamentWin, TextView startSoonLabel, TextView title) {
        this.rootView = rootView;
        this.congratulationLabel = congratulationLabel;
        this.imageViewArrow1 = imageViewArrow1;
        this.imageViewTournamentWin = imageViewTournamentWin;
        this.startSoonLabel = startSoonLabel;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static BettersTournamentWinBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BettersTournamentWinBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.betters_tournament_win, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BettersTournamentWinBinding bind(View rootView) {
        int i = R.id.congratulationLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.congratulationLabel);
        if (textView != null) {
            i = R.id.imageViewArrow1;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageViewArrow1);
            if (imageView != null) {
                i = R.id.imageViewTournament_win;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageViewTournament_win);
                if (imageView2 != null) {
                    i = R.id.startSoonLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.startSoonLabel);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                        if (textView3 != null) {
                            return new BettersTournamentWinBinding((CardView) rootView, textView, imageView, imageView2, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

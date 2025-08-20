package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class BettersTournamentPersonInGameItemBinding implements ViewBinding {
    public final TextView allUsers;
    public final TextView amount;
    public final View arrow;
    public final TextView currentPlace;
    public final TextView giftAmount;
    public final View giftImg;
    public final ConstraintLayout mainContainer;
    public final Group personInLeaderboardGroup;
    public final TextView personNotInLeaderboardText;
    public final View placesImg;
    private final CardView rootView;
    public final View starImg;

    private BettersTournamentPersonInGameItemBinding(CardView rootView, TextView allUsers, TextView amount, View arrow, TextView currentPlace, TextView giftAmount, View giftImg, ConstraintLayout mainContainer, Group personInLeaderboardGroup, TextView personNotInLeaderboardText, View placesImg, View starImg) {
        this.rootView = rootView;
        this.allUsers = allUsers;
        this.amount = amount;
        this.arrow = arrow;
        this.currentPlace = currentPlace;
        this.giftAmount = giftAmount;
        this.giftImg = giftImg;
        this.mainContainer = mainContainer;
        this.personInLeaderboardGroup = personInLeaderboardGroup;
        this.personNotInLeaderboardText = personNotInLeaderboardText;
        this.placesImg = placesImg;
        this.starImg = starImg;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static BettersTournamentPersonInGameItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BettersTournamentPersonInGameItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.betters_tournament_person_in_game_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BettersTournamentPersonInGameItemBinding bind(View rootView) {
        int i = R.id.allUsers;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.allUsers);
        if (textView != null) {
            i = R.id.amount;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.amount);
            if (textView2 != null) {
                i = R.id.arrow;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.arrow);
                if (findChildViewById != null) {
                    i = R.id.currentPlace;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currentPlace);
                    if (textView3 != null) {
                        i = R.id.giftAmount;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.giftAmount);
                        if (textView4 != null) {
                            i = R.id.giftImg;
                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.giftImg);
                            if (findChildViewById2 != null) {
                                i = R.id.mainContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.mainContainer);
                                if (constraintLayout != null) {
                                    i = R.id.personInLeaderboardGroup;
                                    Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.personInLeaderboardGroup);
                                    if (group != null) {
                                        i = R.id.personNotInLeaderboardText;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.personNotInLeaderboardText);
                                        if (textView5 != null) {
                                            i = R.id.placesImg;
                                            View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.placesImg);
                                            if (findChildViewById3 != null) {
                                                i = R.id.starImg;
                                                View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.starImg);
                                                if (findChildViewById4 != null) {
                                                    return new BettersTournamentPersonInGameItemBinding((CardView) rootView, textView, textView2, findChildViewById, textView3, textView4, findChildViewById2, constraintLayout, group, textView5, findChildViewById3, findChildViewById4);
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

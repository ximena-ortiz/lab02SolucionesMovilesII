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
public final class BettersTournamentLoseBinding implements ViewBinding {
    public final ImageView imageViewArrow1;
    public final ImageView imageViewArrow2;
    private final CardView rootView;
    public final TextView title;

    private BettersTournamentLoseBinding(CardView rootView, ImageView imageViewArrow1, ImageView imageViewArrow2, TextView title) {
        this.rootView = rootView;
        this.imageViewArrow1 = imageViewArrow1;
        this.imageViewArrow2 = imageViewArrow2;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static BettersTournamentLoseBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BettersTournamentLoseBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.betters_tournament_lose, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BettersTournamentLoseBinding bind(View rootView) {
        int i = R.id.imageViewArrow1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageViewArrow1);
        if (imageView != null) {
            i = R.id.imageViewArrow2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageViewArrow2);
            if (imageView2 != null) {
                i = R.id.title;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                if (textView != null) {
                    return new BettersTournamentLoseBinding((CardView) rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

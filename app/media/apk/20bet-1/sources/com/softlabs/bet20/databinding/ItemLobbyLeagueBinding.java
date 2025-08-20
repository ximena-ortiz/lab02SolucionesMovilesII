package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemLobbyLeagueBinding implements ViewBinding {
    public final ImageView arrowImageView;
    public final TextView countLiveTextView;
    public final TextView countTextView;
    public final CardView holder;
    public final FrameLayout imageViewHolder;
    public final ImageView leagueImageView;
    public final TextView nameTextView;
    public final RelativeLayout rootView;
    private final ConstraintLayout rootView_;
    public final View spacer;

    private ItemLobbyLeagueBinding(ConstraintLayout rootView_, ImageView arrowImageView, TextView countLiveTextView, TextView countTextView, CardView holder, FrameLayout imageViewHolder, ImageView leagueImageView, TextView nameTextView, RelativeLayout rootView, View spacer) {
        this.rootView_ = rootView_;
        this.arrowImageView = arrowImageView;
        this.countLiveTextView = countLiveTextView;
        this.countTextView = countTextView;
        this.holder = holder;
        this.imageViewHolder = imageViewHolder;
        this.leagueImageView = leagueImageView;
        this.nameTextView = nameTextView;
        this.rootView = rootView;
        this.spacer = spacer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ItemLobbyLeagueBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemLobbyLeagueBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_lobby_league, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemLobbyLeagueBinding bind(View rootView) {
        int i = R.id.arrowImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrowImageView);
        if (imageView != null) {
            i = R.id.countLiveTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.countLiveTextView);
            if (textView != null) {
                i = R.id.countTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.countTextView);
                if (textView2 != null) {
                    i = R.id.holder;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.holder);
                    if (cardView != null) {
                        i = R.id.imageViewHolder;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageViewHolder);
                        if (frameLayout != null) {
                            i = R.id.leagueImageView;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.leagueImageView);
                            if (imageView2 != null) {
                                i = R.id.nameTextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.nameTextView);
                                if (textView3 != null) {
                                    i = R.id.rootView;
                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.rootView);
                                    if (relativeLayout != null) {
                                        i = R.id.spacer;
                                        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                        if (findChildViewById != null) {
                                            return new ItemLobbyLeagueBinding((ConstraintLayout) rootView, imageView, textView, textView2, cardView, frameLayout, imageView2, textView3, relativeLayout, findChildViewById);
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

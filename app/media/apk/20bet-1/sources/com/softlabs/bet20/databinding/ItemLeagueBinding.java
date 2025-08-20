package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemLeagueBinding implements ViewBinding {
    public final ImageView arrowImageView;
    public final TextView countLiveTextView;
    public final TextView countTextView;
    public final FrameLayout imageViewHolder;
    public final ImageView leagueImageView;
    public final TextView nameTextView;
    public final ConstraintLayout outerBorder;
    public final RelativeLayout rootView;
    private final ConstraintLayout rootView_;
    public final View spacer;
    public final View spacer2;

    private ItemLeagueBinding(ConstraintLayout rootView_, ImageView arrowImageView, TextView countLiveTextView, TextView countTextView, FrameLayout imageViewHolder, ImageView leagueImageView, TextView nameTextView, ConstraintLayout outerBorder, RelativeLayout rootView, View spacer, View spacer2) {
        this.rootView_ = rootView_;
        this.arrowImageView = arrowImageView;
        this.countLiveTextView = countLiveTextView;
        this.countTextView = countTextView;
        this.imageViewHolder = imageViewHolder;
        this.leagueImageView = leagueImageView;
        this.nameTextView = nameTextView;
        this.outerBorder = outerBorder;
        this.rootView = rootView;
        this.spacer = spacer;
        this.spacer2 = spacer2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ItemLeagueBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemLeagueBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_league, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemLeagueBinding bind(View rootView) {
        int i = R.id.arrowImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrowImageView);
        if (imageView != null) {
            i = R.id.countLiveTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.countLiveTextView);
            if (textView != null) {
                i = R.id.countTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.countTextView);
                if (textView2 != null) {
                    i = R.id.imageViewHolder;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageViewHolder);
                    if (frameLayout != null) {
                        i = R.id.leagueImageView;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.leagueImageView);
                        if (imageView2 != null) {
                            i = R.id.nameTextView;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.nameTextView);
                            if (textView3 != null) {
                                i = R.id.outerBorder;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.outerBorder);
                                if (constraintLayout != null) {
                                    i = R.id.rootView;
                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.rootView);
                                    if (relativeLayout != null) {
                                        i = R.id.spacer;
                                        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                        if (findChildViewById != null) {
                                            i = R.id.spacer2;
                                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer2);
                                            if (findChildViewById2 != null) {
                                                return new ItemLeagueBinding((ConstraintLayout) rootView, imageView, textView, textView2, frameLayout, imageView2, textView3, constraintLayout, relativeLayout, findChildViewById, findChildViewById2);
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

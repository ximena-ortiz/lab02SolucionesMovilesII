package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemSportExBinding implements ViewBinding {
    public final MaterialCardView cardView;
    public final TextView countLiveTextView;
    public final TextView countTextView;
    public final LinearLayout countsEventsWrapper;
    public final ImageView imageView;
    public final RelativeLayout rootView;
    private final ConstraintLayout rootView_;
    public final View spacer;
    public final TextView sportNameTextView;

    private ItemSportExBinding(ConstraintLayout rootView_, MaterialCardView cardView, TextView countLiveTextView, TextView countTextView, LinearLayout countsEventsWrapper, ImageView imageView, RelativeLayout rootView, View spacer, TextView sportNameTextView) {
        this.rootView_ = rootView_;
        this.cardView = cardView;
        this.countLiveTextView = countLiveTextView;
        this.countTextView = countTextView;
        this.countsEventsWrapper = countsEventsWrapper;
        this.imageView = imageView;
        this.rootView = rootView;
        this.spacer = spacer;
        this.sportNameTextView = sportNameTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ItemSportExBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSportExBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_sport_ex, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemSportExBinding bind(View rootView) {
        int i = R.id.cardView;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, R.id.cardView);
        if (materialCardView != null) {
            i = R.id.countLiveTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.countLiveTextView);
            if (textView != null) {
                i = R.id.countTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.countTextView);
                if (textView2 != null) {
                    i = R.id.countsEventsWrapper;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.countsEventsWrapper);
                    if (linearLayout != null) {
                        i = R.id.imageView;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageView);
                        if (imageView != null) {
                            i = R.id.rootView;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.rootView);
                            if (relativeLayout != null) {
                                i = R.id.spacer;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                if (findChildViewById != null) {
                                    i = R.id.sportNameTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.sportNameTextView);
                                    if (textView3 != null) {
                                        return new ItemSportExBinding((ConstraintLayout) rootView, materialCardView, textView, textView2, linearLayout, imageView, relativeLayout, findChildViewById, textView3);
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

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemFullEventitemBinding implements ViewBinding {
    public final CardView cardView3;
    public final TextView nameTextView;
    public final ImageView outcomeGreenIndicator;
    public final View outcomeHolder;
    public final View outcomeHolderBack;
    public final ImageView outcomeRedIndicator;
    private final ConstraintLayout rootView;
    public final TextView valueTextView;
    public final View viewGradient;
    public final CardView viewGradientHolder;

    private ItemFullEventitemBinding(ConstraintLayout rootView, CardView cardView3, TextView nameTextView, ImageView outcomeGreenIndicator, View outcomeHolder, View outcomeHolderBack, ImageView outcomeRedIndicator, TextView valueTextView, View viewGradient, CardView viewGradientHolder) {
        this.rootView = rootView;
        this.cardView3 = cardView3;
        this.nameTextView = nameTextView;
        this.outcomeGreenIndicator = outcomeGreenIndicator;
        this.outcomeHolder = outcomeHolder;
        this.outcomeHolderBack = outcomeHolderBack;
        this.outcomeRedIndicator = outcomeRedIndicator;
        this.valueTextView = valueTextView;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemFullEventitemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemFullEventitemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_full_eventitem, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemFullEventitemBinding bind(View rootView) {
        int i = R.id.cardView3;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.cardView3);
        if (cardView != null) {
            i = R.id.nameTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.nameTextView);
            if (textView != null) {
                i = R.id.outcomeGreenIndicator;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.outcomeGreenIndicator);
                if (imageView != null) {
                    i = R.id.outcomeHolder;
                    View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.outcomeHolder);
                    if (findChildViewById != null) {
                        i = R.id.outcomeHolderBack;
                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.outcomeHolderBack);
                        if (findChildViewById2 != null) {
                            i = R.id.outcomeRedIndicator;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.outcomeRedIndicator);
                            if (imageView2 != null) {
                                i = R.id.valueTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.valueTextView);
                                if (textView2 != null) {
                                    i = R.id.viewGradient;
                                    View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                    if (findChildViewById3 != null) {
                                        i = R.id.viewGradientHolder;
                                        CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                        if (cardView2 != null) {
                                            return new ItemFullEventitemBinding((ConstraintLayout) rootView, cardView, textView, imageView, findChildViewById, findChildViewById2, imageView2, textView2, findChildViewById3, cardView2);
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

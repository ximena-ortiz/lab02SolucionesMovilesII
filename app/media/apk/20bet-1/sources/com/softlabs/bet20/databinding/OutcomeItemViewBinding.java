package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class OutcomeItemViewBinding implements ViewBinding {
    public final TextView fHeader;
    public final TextView fValue;
    public final TextView forecastOutcomeText;
    public final View forecastOutcomeTextBack;
    public final ImageView outcomeGreenIndicator;
    public final CardView outcomeIndicatorHolder;
    public final View outcomeLeftPart;
    public final View outcomeLeftPartBack;
    public final ImageView outcomeRedIndicator;
    public final View outcomeRightPart;
    public final View outcomeRightPartBack;
    private final ConstraintLayout rootView;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;

    private OutcomeItemViewBinding(ConstraintLayout rootView, TextView fHeader, TextView fValue, TextView forecastOutcomeText, View forecastOutcomeTextBack, ImageView outcomeGreenIndicator, CardView outcomeIndicatorHolder, View outcomeLeftPart, View outcomeLeftPartBack, ImageView outcomeRedIndicator, View outcomeRightPart, View outcomeRightPartBack, View viewGradient, FrameLayout viewGradientHolder) {
        this.rootView = rootView;
        this.fHeader = fHeader;
        this.fValue = fValue;
        this.forecastOutcomeText = forecastOutcomeText;
        this.forecastOutcomeTextBack = forecastOutcomeTextBack;
        this.outcomeGreenIndicator = outcomeGreenIndicator;
        this.outcomeIndicatorHolder = outcomeIndicatorHolder;
        this.outcomeLeftPart = outcomeLeftPart;
        this.outcomeLeftPartBack = outcomeLeftPartBack;
        this.outcomeRedIndicator = outcomeRedIndicator;
        this.outcomeRightPart = outcomeRightPart;
        this.outcomeRightPartBack = outcomeRightPartBack;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static OutcomeItemViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static OutcomeItemViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.outcome_item_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static OutcomeItemViewBinding bind(View rootView) {
        int i = R.id.fHeader;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.fHeader);
        if (textView != null) {
            i = R.id.fValue;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fValue);
            if (textView2 != null) {
                i = R.id.forecastOutcomeText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.forecastOutcomeText);
                if (textView3 != null) {
                    i = R.id.forecastOutcomeTextBack;
                    View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.forecastOutcomeTextBack);
                    if (findChildViewById != null) {
                        i = R.id.outcomeGreenIndicator;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.outcomeGreenIndicator);
                        if (imageView != null) {
                            i = R.id.outcomeIndicatorHolder;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.outcomeIndicatorHolder);
                            if (cardView != null) {
                                i = R.id.outcomeLeftPart;
                                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.outcomeLeftPart);
                                if (findChildViewById2 != null) {
                                    i = R.id.outcomeLeftPartBack;
                                    View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.outcomeLeftPartBack);
                                    if (findChildViewById3 != null) {
                                        i = R.id.outcomeRedIndicator;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.outcomeRedIndicator);
                                        if (imageView2 != null) {
                                            i = R.id.outcomeRightPart;
                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.outcomeRightPart);
                                            if (findChildViewById4 != null) {
                                                i = R.id.outcomeRightPartBack;
                                                View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.outcomeRightPartBack);
                                                if (findChildViewById5 != null) {
                                                    i = R.id.viewGradient;
                                                    View findChildViewById6 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                                    if (findChildViewById6 != null) {
                                                        i = R.id.viewGradientHolder;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                                        if (frameLayout != null) {
                                                            return new OutcomeItemViewBinding((ConstraintLayout) rootView, textView, textView2, textView3, findChildViewById, imageView, cardView, findChildViewById2, findChildViewById3, imageView2, findChildViewById4, findChildViewById5, findChildViewById6, frameLayout);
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

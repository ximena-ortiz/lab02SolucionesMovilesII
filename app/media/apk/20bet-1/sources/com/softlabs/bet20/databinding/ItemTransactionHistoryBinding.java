package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class ItemTransactionHistoryBinding implements ViewBinding {
    public final TextView accountBalanceLabel;
    public final TextView accountBalanceText;
    public final TextView amountText;
    public final ImageView balanceArrowImage;
    public final GreenButtonView cancelButton;
    public final Guideline contentEndGuideline;
    public final Guideline contentStartGuideline;
    public final Guideline contentTopGuideline;
    public final TextView dateText;
    public final TextView idText;
    public final TextView paymentMethodLabel;
    public final TextView paymentMethodText;
    private final ConstraintLayout rootView;
    public final TextView separatorDot;
    public final TextView statusLabel;
    public final TextView statusText;
    public final TextView typeText;

    private ItemTransactionHistoryBinding(ConstraintLayout rootView, TextView accountBalanceLabel, TextView accountBalanceText, TextView amountText, ImageView balanceArrowImage, GreenButtonView cancelButton, Guideline contentEndGuideline, Guideline contentStartGuideline, Guideline contentTopGuideline, TextView dateText, TextView idText, TextView paymentMethodLabel, TextView paymentMethodText, TextView separatorDot, TextView statusLabel, TextView statusText, TextView typeText) {
        this.rootView = rootView;
        this.accountBalanceLabel = accountBalanceLabel;
        this.accountBalanceText = accountBalanceText;
        this.amountText = amountText;
        this.balanceArrowImage = balanceArrowImage;
        this.cancelButton = cancelButton;
        this.contentEndGuideline = contentEndGuideline;
        this.contentStartGuideline = contentStartGuideline;
        this.contentTopGuideline = contentTopGuideline;
        this.dateText = dateText;
        this.idText = idText;
        this.paymentMethodLabel = paymentMethodLabel;
        this.paymentMethodText = paymentMethodText;
        this.separatorDot = separatorDot;
        this.statusLabel = statusLabel;
        this.statusText = statusText;
        this.typeText = typeText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemTransactionHistoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTransactionHistoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_transaction_history, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTransactionHistoryBinding bind(View rootView) {
        int i = R.id.accountBalanceLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.accountBalanceLabel);
        if (textView != null) {
            i = R.id.accountBalanceText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.accountBalanceText);
            if (textView2 != null) {
                i = R.id.amountText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountText);
                if (textView3 != null) {
                    i = R.id.balanceArrowImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.balanceArrowImage);
                    if (imageView != null) {
                        i = R.id.cancelButton;
                        GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.cancelButton);
                        if (greenButtonView != null) {
                            i = R.id.content_end_guideline;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.content_end_guideline);
                            if (guideline != null) {
                                i = R.id.content_start_guideline;
                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, R.id.content_start_guideline);
                                if (guideline2 != null) {
                                    i = R.id.content_top_guideline;
                                    Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(rootView, R.id.content_top_guideline);
                                    if (guideline3 != null) {
                                        i = R.id.dateText;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.dateText);
                                        if (textView4 != null) {
                                            i = R.id.idText;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.idText);
                                            if (textView5 != null) {
                                                i = R.id.paymentMethodLabel;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.paymentMethodLabel);
                                                if (textView6 != null) {
                                                    i = R.id.paymentMethodText;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.paymentMethodText);
                                                    if (textView7 != null) {
                                                        i = R.id.separatorDot;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.separatorDot);
                                                        if (textView8 != null) {
                                                            i = R.id.statusLabel;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.statusLabel);
                                                            if (textView9 != null) {
                                                                i = R.id.statusText;
                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.statusText);
                                                                if (textView10 != null) {
                                                                    i = R.id.typeText;
                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.typeText);
                                                                    if (textView11 != null) {
                                                                        return new ItemTransactionHistoryBinding((ConstraintLayout) rootView, textView, textView2, textView3, imageView, greenButtonView, guideline, guideline2, guideline3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

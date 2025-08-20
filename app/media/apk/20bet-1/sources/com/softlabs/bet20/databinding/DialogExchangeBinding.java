package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.betslip.presentation.KeyboardView;
/* loaded from: classes6.dex */
public final class DialogExchangeBinding implements ViewBinding {
    public final TextView amountExchangeTextView;
    public final ImageView clearComPointsButton;
    public final TextView comPointsCurTextView;
    public final TextView comPointsExchangeTextView;
    public final TextInputEditText comPointsExchangedEditText;
    public final TextView currencyExchangeTextView;
    public final LinearLayout editTextContainerExchange;
    public final GreenButtonView exchangeCurrencyButton;
    public final ImageView exchangeDragLineImageView;
    public final FrameLayout exchangeIconContainer;
    public final FrameLayout exchangeMainContainer;
    public final TextView exchangeRateTextView;
    public final TextView exchangeTitleTextView;
    public final ImageView imageComPoints;
    public final ImageView imageExchangeIcon;
    public final TextView infoStateExchangeTextView;
    public final KeyboardView keyboardExchange;
    public final LinearLayout linearLayoutExchange;
    public final LinearLayout linearLayoutExchangeInfo;
    private final FrameLayout rootView;

    private DialogExchangeBinding(FrameLayout rootView, TextView amountExchangeTextView, ImageView clearComPointsButton, TextView comPointsCurTextView, TextView comPointsExchangeTextView, TextInputEditText comPointsExchangedEditText, TextView currencyExchangeTextView, LinearLayout editTextContainerExchange, GreenButtonView exchangeCurrencyButton, ImageView exchangeDragLineImageView, FrameLayout exchangeIconContainer, FrameLayout exchangeMainContainer, TextView exchangeRateTextView, TextView exchangeTitleTextView, ImageView imageComPoints, ImageView imageExchangeIcon, TextView infoStateExchangeTextView, KeyboardView keyboardExchange, LinearLayout linearLayoutExchange, LinearLayout linearLayoutExchangeInfo) {
        this.rootView = rootView;
        this.amountExchangeTextView = amountExchangeTextView;
        this.clearComPointsButton = clearComPointsButton;
        this.comPointsCurTextView = comPointsCurTextView;
        this.comPointsExchangeTextView = comPointsExchangeTextView;
        this.comPointsExchangedEditText = comPointsExchangedEditText;
        this.currencyExchangeTextView = currencyExchangeTextView;
        this.editTextContainerExchange = editTextContainerExchange;
        this.exchangeCurrencyButton = exchangeCurrencyButton;
        this.exchangeDragLineImageView = exchangeDragLineImageView;
        this.exchangeIconContainer = exchangeIconContainer;
        this.exchangeMainContainer = exchangeMainContainer;
        this.exchangeRateTextView = exchangeRateTextView;
        this.exchangeTitleTextView = exchangeTitleTextView;
        this.imageComPoints = imageComPoints;
        this.imageExchangeIcon = imageExchangeIcon;
        this.infoStateExchangeTextView = infoStateExchangeTextView;
        this.keyboardExchange = keyboardExchange;
        this.linearLayoutExchange = linearLayoutExchange;
        this.linearLayoutExchangeInfo = linearLayoutExchangeInfo;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DialogExchangeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogExchangeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_exchange, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogExchangeBinding bind(View rootView) {
        int i = R.id.amountExchangeTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountExchangeTextView);
        if (textView != null) {
            i = R.id.clearComPointsButton;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.clearComPointsButton);
            if (imageView != null) {
                i = R.id.comPointsCurTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.comPointsCurTextView);
                if (textView2 != null) {
                    i = R.id.comPointsExchangeTextView;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.comPointsExchangeTextView);
                    if (textView3 != null) {
                        i = R.id.comPointsExchangedEditText;
                        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.comPointsExchangedEditText);
                        if (textInputEditText != null) {
                            i = R.id.currencyExchangeTextView;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currencyExchangeTextView);
                            if (textView4 != null) {
                                i = R.id.editTextContainerExchange;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.editTextContainerExchange);
                                if (linearLayout != null) {
                                    i = R.id.exchangeCurrencyButton;
                                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.exchangeCurrencyButton);
                                    if (greenButtonView != null) {
                                        i = R.id.exchangeDragLineImageView;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.exchangeDragLineImageView);
                                        if (imageView2 != null) {
                                            i = R.id.exchangeIconContainer;
                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.exchangeIconContainer);
                                            if (frameLayout != null) {
                                                FrameLayout frameLayout2 = (FrameLayout) rootView;
                                                i = R.id.exchangeRateTextView;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.exchangeRateTextView);
                                                if (textView5 != null) {
                                                    i = R.id.exchangeTitleTextView;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.exchangeTitleTextView);
                                                    if (textView6 != null) {
                                                        i = R.id.imageComPoints;
                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageComPoints);
                                                        if (imageView3 != null) {
                                                            i = R.id.imageExchangeIcon;
                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageExchangeIcon);
                                                            if (imageView4 != null) {
                                                                i = R.id.infoStateExchangeTextView;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.infoStateExchangeTextView);
                                                                if (textView7 != null) {
                                                                    i = R.id.keyboardExchange;
                                                                    KeyboardView keyboardView = (KeyboardView) ViewBindings.findChildViewById(rootView, R.id.keyboardExchange);
                                                                    if (keyboardView != null) {
                                                                        i = R.id.linearLayoutExchange;
                                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutExchange);
                                                                        if (linearLayout2 != null) {
                                                                            i = R.id.linearLayoutExchangeInfo;
                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutExchangeInfo);
                                                                            if (linearLayout3 != null) {
                                                                                return new DialogExchangeBinding(frameLayout2, textView, imageView, textView2, textView3, textInputEditText, textView4, linearLayout, greenButtonView, imageView2, frameLayout, frameLayout2, textView5, textView6, imageView3, imageView4, textView7, keyboardView, linearLayout2, linearLayout3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

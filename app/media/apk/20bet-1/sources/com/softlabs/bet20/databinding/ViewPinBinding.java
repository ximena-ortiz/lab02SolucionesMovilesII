package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewPinBinding implements ViewBinding {
    public final ImageView biometricButton;
    public final ImageView enterIndicator1;
    public final ImageView enterIndicator2;
    public final ImageView enterIndicator3;
    public final ImageView enterIndicator4;
    public final ImageView eraseButton;
    public final TextView header;
    public final LinearLayout indicatorsContainer;
    public final TextView lastTryText;
    public final TextView number0;
    public final TextView number1;
    public final TextView number2;
    public final TextView number3;
    public final TextView number4;
    public final TextView number5;
    public final TextView number6;
    public final TextView number7;
    public final TextView number8;
    public final TextView number9;
    public final ConstraintLayout pinHolder;
    private final ConstraintLayout rootView;

    private ViewPinBinding(ConstraintLayout rootView, ImageView biometricButton, ImageView enterIndicator1, ImageView enterIndicator2, ImageView enterIndicator3, ImageView enterIndicator4, ImageView eraseButton, TextView header, LinearLayout indicatorsContainer, TextView lastTryText, TextView number0, TextView number1, TextView number2, TextView number3, TextView number4, TextView number5, TextView number6, TextView number7, TextView number8, TextView number9, ConstraintLayout pinHolder) {
        this.rootView = rootView;
        this.biometricButton = biometricButton;
        this.enterIndicator1 = enterIndicator1;
        this.enterIndicator2 = enterIndicator2;
        this.enterIndicator3 = enterIndicator3;
        this.enterIndicator4 = enterIndicator4;
        this.eraseButton = eraseButton;
        this.header = header;
        this.indicatorsContainer = indicatorsContainer;
        this.lastTryText = lastTryText;
        this.number0 = number0;
        this.number1 = number1;
        this.number2 = number2;
        this.number3 = number3;
        this.number4 = number4;
        this.number5 = number5;
        this.number6 = number6;
        this.number7 = number7;
        this.number8 = number8;
        this.number9 = number9;
        this.pinHolder = pinHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewPinBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewPinBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_pin, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewPinBinding bind(View rootView) {
        int i = R.id.biometricButton;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.biometricButton);
        if (imageView != null) {
            i = R.id.enter_indicator_1;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.enter_indicator_1);
            if (imageView2 != null) {
                i = R.id.enter_indicator_2;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.enter_indicator_2);
                if (imageView3 != null) {
                    i = R.id.enter_indicator_3;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.enter_indicator_3);
                    if (imageView4 != null) {
                        i = R.id.enter_indicator_4;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.enter_indicator_4);
                        if (imageView5 != null) {
                            i = R.id.erase_button;
                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.erase_button);
                            if (imageView6 != null) {
                                i = R.id.header;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.header);
                                if (textView != null) {
                                    i = R.id.indicatorsContainer;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.indicatorsContainer);
                                    if (linearLayout != null) {
                                        i = R.id.lastTryText;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.lastTryText);
                                        if (textView2 != null) {
                                            i = R.id.number0;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number0);
                                            if (textView3 != null) {
                                                i = R.id.number1;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number1);
                                                if (textView4 != null) {
                                                    i = R.id.number2;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number2);
                                                    if (textView5 != null) {
                                                        i = R.id.number3;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number3);
                                                        if (textView6 != null) {
                                                            i = R.id.number4;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number4);
                                                            if (textView7 != null) {
                                                                i = R.id.number5;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number5);
                                                                if (textView8 != null) {
                                                                    i = R.id.number6;
                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number6);
                                                                    if (textView9 != null) {
                                                                        i = R.id.number7;
                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number7);
                                                                        if (textView10 != null) {
                                                                            i = R.id.number8;
                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number8);
                                                                            if (textView11 != null) {
                                                                                i = R.id.number9;
                                                                                TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.number9);
                                                                                if (textView12 != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                                                                    return new ViewPinBinding(constraintLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, textView, linearLayout, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, constraintLayout);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

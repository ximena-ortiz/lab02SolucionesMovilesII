package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewSwipeButtonBinding implements ViewBinding {
    public final TextView amountText;
    public final TextView amountTextLoader;
    public final AppCompatImageView arrowButton;
    public final View buttonContainer;
    public final TextView cashoutText;
    public final TextView cashoutTextLoader;
    public final AppCompatImageView doneButton;
    public final ImageView imageArrow;
    public final ImageView imageArrowLoader;
    public final View overlay;
    private final ConstraintLayout rootView;
    public final View swipeButtonBackground;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;
    public final View viewGradientMask;

    private ViewSwipeButtonBinding(ConstraintLayout rootView, TextView amountText, TextView amountTextLoader, AppCompatImageView arrowButton, View buttonContainer, TextView cashoutText, TextView cashoutTextLoader, AppCompatImageView doneButton, ImageView imageArrow, ImageView imageArrowLoader, View overlay, View swipeButtonBackground, View viewGradient, FrameLayout viewGradientHolder, View viewGradientMask) {
        this.rootView = rootView;
        this.amountText = amountText;
        this.amountTextLoader = amountTextLoader;
        this.arrowButton = arrowButton;
        this.buttonContainer = buttonContainer;
        this.cashoutText = cashoutText;
        this.cashoutTextLoader = cashoutTextLoader;
        this.doneButton = doneButton;
        this.imageArrow = imageArrow;
        this.imageArrowLoader = imageArrowLoader;
        this.overlay = overlay;
        this.swipeButtonBackground = swipeButtonBackground;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
        this.viewGradientMask = viewGradientMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewSwipeButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSwipeButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_swipe_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSwipeButtonBinding bind(View rootView) {
        int i = R.id.amountText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountText);
        if (textView != null) {
            i = R.id.amountTextLoader;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountTextLoader);
            if (textView2 != null) {
                i = R.id.arrowButton;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.arrowButton);
                if (appCompatImageView != null) {
                    i = R.id.buttonContainer;
                    View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.buttonContainer);
                    if (findChildViewById != null) {
                        i = R.id.cashoutText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.cashoutText);
                        if (textView3 != null) {
                            i = R.id.cashoutTextLoader;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.cashoutTextLoader);
                            if (textView4 != null) {
                                i = R.id.doneButton;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.doneButton);
                                if (appCompatImageView2 != null) {
                                    i = R.id.imageArrow;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageArrow);
                                    if (imageView != null) {
                                        i = R.id.imageArrowLoader;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageArrowLoader);
                                        if (imageView2 != null) {
                                            i = R.id.overlay;
                                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.overlay);
                                            if (findChildViewById2 != null) {
                                                i = R.id.swipe_button_background;
                                                View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.swipe_button_background);
                                                if (findChildViewById3 != null) {
                                                    i = R.id.viewGradient;
                                                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                                    if (findChildViewById4 != null) {
                                                        i = R.id.viewGradientHolder;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                                        if (frameLayout != null) {
                                                            i = R.id.viewGradientMask;
                                                            View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.viewGradientMask);
                                                            if (findChildViewById5 != null) {
                                                                return new ViewSwipeButtonBinding((ConstraintLayout) rootView, textView, textView2, appCompatImageView, findChildViewById, textView3, textView4, appCompatImageView2, imageView, imageView2, findChildViewById2, findChildViewById3, findChildViewById4, frameLayout, findChildViewById5);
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

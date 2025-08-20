package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.betslip.presentation.KeyboardView;
/* loaded from: classes6.dex */
public final class ViewFastBetBinding implements ViewBinding {
    public final AppCompatButton acceptButton;
    public final LinearLayout acceptLayout;
    public final TextInputEditText amountEditText;
    public final TextView amountMsgTextView;
    public final ConstraintLayout amountPlaceBetLayout;
    public final ImageView bonusTypeImageView;
    public final ImageView clearAmountButton;
    public final TextView currCodeTextView;
    public final ImageView depositButton;
    public final View disableBetMenu;
    public final View disableStake;
    public final ImageView dragLineImageView;
    public final ImageView fadeVide;
    public final LinearLayout fastBetHolder;
    public final FrameLayout fastBetSwipeHolder;
    public final View fastBetSwipePlace;
    public final TextView freeBetAmountTextView;
    public final FrameLayout inputStakeLayout;
    public final TextView internetText;
    public final KeyboardView keyboard;
    public final ConstraintLayout mainCostraintFastBet;
    public final GreenButtonView placeBetButton;
    public final RelativeLayout placeBetLayout;
    private final ConstraintLayout rootView;
    public final LinearLayout selectFreeBetLayout;
    public final Space space2;
    public final ImageView stakeChipsImageView;
    public final LinearLayout stakeChipsLayout;
    public final TextView stakeChipsTextView;
    public final LinearLayout stakeContainer;
    public final LinearLayout stakeLayout;
    public final EpoxyRecyclerView stakeRecyclerView;
    public final Guideline swipeGuideLine;

    private ViewFastBetBinding(ConstraintLayout rootView, AppCompatButton acceptButton, LinearLayout acceptLayout, TextInputEditText amountEditText, TextView amountMsgTextView, ConstraintLayout amountPlaceBetLayout, ImageView bonusTypeImageView, ImageView clearAmountButton, TextView currCodeTextView, ImageView depositButton, View disableBetMenu, View disableStake, ImageView dragLineImageView, ImageView fadeVide, LinearLayout fastBetHolder, FrameLayout fastBetSwipeHolder, View fastBetSwipePlace, TextView freeBetAmountTextView, FrameLayout inputStakeLayout, TextView internetText, KeyboardView keyboard, ConstraintLayout mainCostraintFastBet, GreenButtonView placeBetButton, RelativeLayout placeBetLayout, LinearLayout selectFreeBetLayout, Space space2, ImageView stakeChipsImageView, LinearLayout stakeChipsLayout, TextView stakeChipsTextView, LinearLayout stakeContainer, LinearLayout stakeLayout, EpoxyRecyclerView stakeRecyclerView, Guideline swipeGuideLine) {
        this.rootView = rootView;
        this.acceptButton = acceptButton;
        this.acceptLayout = acceptLayout;
        this.amountEditText = amountEditText;
        this.amountMsgTextView = amountMsgTextView;
        this.amountPlaceBetLayout = amountPlaceBetLayout;
        this.bonusTypeImageView = bonusTypeImageView;
        this.clearAmountButton = clearAmountButton;
        this.currCodeTextView = currCodeTextView;
        this.depositButton = depositButton;
        this.disableBetMenu = disableBetMenu;
        this.disableStake = disableStake;
        this.dragLineImageView = dragLineImageView;
        this.fadeVide = fadeVide;
        this.fastBetHolder = fastBetHolder;
        this.fastBetSwipeHolder = fastBetSwipeHolder;
        this.fastBetSwipePlace = fastBetSwipePlace;
        this.freeBetAmountTextView = freeBetAmountTextView;
        this.inputStakeLayout = inputStakeLayout;
        this.internetText = internetText;
        this.keyboard = keyboard;
        this.mainCostraintFastBet = mainCostraintFastBet;
        this.placeBetButton = placeBetButton;
        this.placeBetLayout = placeBetLayout;
        this.selectFreeBetLayout = selectFreeBetLayout;
        this.space2 = space2;
        this.stakeChipsImageView = stakeChipsImageView;
        this.stakeChipsLayout = stakeChipsLayout;
        this.stakeChipsTextView = stakeChipsTextView;
        this.stakeContainer = stakeContainer;
        this.stakeLayout = stakeLayout;
        this.stakeRecyclerView = stakeRecyclerView;
        this.swipeGuideLine = swipeGuideLine;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewFastBetBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewFastBetBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_fast_bet, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewFastBetBinding bind(View rootView) {
        int i = R.id.acceptButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.acceptButton);
        if (appCompatButton != null) {
            i = R.id.acceptLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.acceptLayout);
            if (linearLayout != null) {
                i = R.id.amountEditText;
                TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.amountEditText);
                if (textInputEditText != null) {
                    i = R.id.amountMsgTextView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountMsgTextView);
                    if (textView != null) {
                        i = R.id.amountPlaceBetLayout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.amountPlaceBetLayout);
                        if (constraintLayout != null) {
                            i = R.id.bonusTypeImageView;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.bonusTypeImageView);
                            if (imageView != null) {
                                i = R.id.clearAmountButton;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.clearAmountButton);
                                if (imageView2 != null) {
                                    i = R.id.currCodeTextView;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currCodeTextView);
                                    if (textView2 != null) {
                                        i = R.id.depositButton;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.depositButton);
                                        if (imageView3 != null) {
                                            i = R.id.disableBetMenu;
                                            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.disableBetMenu);
                                            if (findChildViewById != null) {
                                                i = R.id.disableStake;
                                                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.disableStake);
                                                if (findChildViewById2 != null) {
                                                    i = R.id.dragLineImageView;
                                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.dragLineImageView);
                                                    if (imageView4 != null) {
                                                        i = R.id.fadeVide;
                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.fadeVide);
                                                        if (imageView5 != null) {
                                                            i = R.id.fastBetHolder;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.fastBetHolder);
                                                            if (linearLayout2 != null) {
                                                                i = R.id.fastBetSwipeHolder;
                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.fastBetSwipeHolder);
                                                                if (frameLayout != null) {
                                                                    i = R.id.fastBetSwipePlace;
                                                                    View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.fastBetSwipePlace);
                                                                    if (findChildViewById3 != null) {
                                                                        i = R.id.freeBetAmountTextView;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.freeBetAmountTextView);
                                                                        if (textView3 != null) {
                                                                            i = R.id.inputStakeLayout;
                                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.inputStakeLayout);
                                                                            if (frameLayout2 != null) {
                                                                                i = R.id.internetText;
                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                                                                                if (textView4 != null) {
                                                                                    i = R.id.keyboard;
                                                                                    KeyboardView keyboardView = (KeyboardView) ViewBindings.findChildViewById(rootView, R.id.keyboard);
                                                                                    if (keyboardView != null) {
                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rootView;
                                                                                        i = R.id.placeBetButton;
                                                                                        GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.placeBetButton);
                                                                                        if (greenButtonView != null) {
                                                                                            i = R.id.placeBetLayout;
                                                                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.placeBetLayout);
                                                                                            if (relativeLayout != null) {
                                                                                                i = R.id.selectFreeBetLayout;
                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.selectFreeBetLayout);
                                                                                                if (linearLayout3 != null) {
                                                                                                    i = R.id.space2;
                                                                                                    Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.space2);
                                                                                                    if (space != null) {
                                                                                                        i = R.id.stakeChipsImageView;
                                                                                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.stakeChipsImageView);
                                                                                                        if (imageView6 != null) {
                                                                                                            i = R.id.stakeChipsLayout;
                                                                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeChipsLayout);
                                                                                                            if (linearLayout4 != null) {
                                                                                                                i = R.id.stakeChipsTextView;
                                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeChipsTextView);
                                                                                                                if (textView5 != null) {
                                                                                                                    i = R.id.stakeContainer;
                                                                                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeContainer);
                                                                                                                    if (linearLayout5 != null) {
                                                                                                                        i = R.id.stakeLayout;
                                                                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeLayout);
                                                                                                                        if (linearLayout6 != null) {
                                                                                                                            i = R.id.stakeRecyclerView;
                                                                                                                            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.stakeRecyclerView);
                                                                                                                            if (epoxyRecyclerView != null) {
                                                                                                                                i = R.id.swipeGuideLine;
                                                                                                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.swipeGuideLine);
                                                                                                                                if (guideline != null) {
                                                                                                                                    return new ViewFastBetBinding(constraintLayout2, appCompatButton, linearLayout, textInputEditText, textView, constraintLayout, imageView, imageView2, textView2, imageView3, findChildViewById, findChildViewById2, imageView4, imageView5, linearLayout2, frameLayout, findChildViewById3, textView3, frameLayout2, textView4, keyboardView, constraintLayout2, greenButtonView, relativeLayout, linearLayout3, space, imageView6, linearLayout4, textView5, linearLayout5, linearLayout6, epoxyRecyclerView, guideline);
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

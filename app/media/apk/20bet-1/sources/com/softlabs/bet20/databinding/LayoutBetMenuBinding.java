package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.DetectKeyboardTextInputEditText;
import com.softlabs.bet20.architecture.features.betslip.presentation.KeyboardView;
import com.softlabs.bet20.architecture.features.betslip.presentation.OddsTextView;
/* loaded from: classes6.dex */
public final class LayoutBetMenuBinding implements ViewBinding {
    public final AppCompatButton acceptButton;
    public final DetectKeyboardTextInputEditText amountEditText;
    public final TextView amountMsgTextView;
    public final ConstraintLayout amountPlaceBetLayout;
    public final TextView betChangeTextView;
    public final ImageView bonusTypeImageView;
    public final ImageView clearAmountButton;
    public final TextView currCodeTextView;
    public final AppCompatButton deleteButton;
    public final ImageView depositButton;
    public final View disableStake;
    public final Barrier endBarrier;
    public final TextView freeBetAmountTextView;
    public final AppCompatButton gotoLiveButton;
    public final FrameLayout inputStakeLayout;
    public final KeyboardView keyboard;
    public final LinearLayout menuBetLayout;
    public final Group menuCoeffMultiGroup;
    public final OddsTextView menuCoeffMultiTextView;
    public final OddsTextView menuCoeffTextView;
    public final ConstraintLayout menuHeaderLayout;
    public final TextView menuNameMultiTextView;
    public final TextView menuNameTextView;
    public final ViewFlipper menuTitleMultiViewFlipper;
    public final TextView outcomesAmountTextView;
    public final AppCompatButton placeBetButton;
    public final RelativeLayout placeBetLayout;
    public final TextView possibleWinXFactor;
    private final LinearLayout rootView;
    public final LinearLayout selectFreeBetLayout;
    public final ImageView shareBetButton;
    public final TextView someEventWereDeleted;
    public final ImageView stakeChipsImageView;
    public final LinearLayout stakeChipsLayout;
    public final TextView stakeChipsTextView;
    public final LinearLayout stakeContainer;
    public final LinearLayout stakeLayout;
    public final EpoxyRecyclerView stakeRecyclerView;
    public final Guideline verticalCenterGuideline;
    public final ViewFlipper viewFlipper;

    private LayoutBetMenuBinding(LinearLayout rootView, AppCompatButton acceptButton, DetectKeyboardTextInputEditText amountEditText, TextView amountMsgTextView, ConstraintLayout amountPlaceBetLayout, TextView betChangeTextView, ImageView bonusTypeImageView, ImageView clearAmountButton, TextView currCodeTextView, AppCompatButton deleteButton, ImageView depositButton, View disableStake, Barrier endBarrier, TextView freeBetAmountTextView, AppCompatButton gotoLiveButton, FrameLayout inputStakeLayout, KeyboardView keyboard, LinearLayout menuBetLayout, Group menuCoeffMultiGroup, OddsTextView menuCoeffMultiTextView, OddsTextView menuCoeffTextView, ConstraintLayout menuHeaderLayout, TextView menuNameMultiTextView, TextView menuNameTextView, ViewFlipper menuTitleMultiViewFlipper, TextView outcomesAmountTextView, AppCompatButton placeBetButton, RelativeLayout placeBetLayout, TextView possibleWinXFactor, LinearLayout selectFreeBetLayout, ImageView shareBetButton, TextView someEventWereDeleted, ImageView stakeChipsImageView, LinearLayout stakeChipsLayout, TextView stakeChipsTextView, LinearLayout stakeContainer, LinearLayout stakeLayout, EpoxyRecyclerView stakeRecyclerView, Guideline verticalCenterGuideline, ViewFlipper viewFlipper) {
        this.rootView = rootView;
        this.acceptButton = acceptButton;
        this.amountEditText = amountEditText;
        this.amountMsgTextView = amountMsgTextView;
        this.amountPlaceBetLayout = amountPlaceBetLayout;
        this.betChangeTextView = betChangeTextView;
        this.bonusTypeImageView = bonusTypeImageView;
        this.clearAmountButton = clearAmountButton;
        this.currCodeTextView = currCodeTextView;
        this.deleteButton = deleteButton;
        this.depositButton = depositButton;
        this.disableStake = disableStake;
        this.endBarrier = endBarrier;
        this.freeBetAmountTextView = freeBetAmountTextView;
        this.gotoLiveButton = gotoLiveButton;
        this.inputStakeLayout = inputStakeLayout;
        this.keyboard = keyboard;
        this.menuBetLayout = menuBetLayout;
        this.menuCoeffMultiGroup = menuCoeffMultiGroup;
        this.menuCoeffMultiTextView = menuCoeffMultiTextView;
        this.menuCoeffTextView = menuCoeffTextView;
        this.menuHeaderLayout = menuHeaderLayout;
        this.menuNameMultiTextView = menuNameMultiTextView;
        this.menuNameTextView = menuNameTextView;
        this.menuTitleMultiViewFlipper = menuTitleMultiViewFlipper;
        this.outcomesAmountTextView = outcomesAmountTextView;
        this.placeBetButton = placeBetButton;
        this.placeBetLayout = placeBetLayout;
        this.possibleWinXFactor = possibleWinXFactor;
        this.selectFreeBetLayout = selectFreeBetLayout;
        this.shareBetButton = shareBetButton;
        this.someEventWereDeleted = someEventWereDeleted;
        this.stakeChipsImageView = stakeChipsImageView;
        this.stakeChipsLayout = stakeChipsLayout;
        this.stakeChipsTextView = stakeChipsTextView;
        this.stakeContainer = stakeContainer;
        this.stakeLayout = stakeLayout;
        this.stakeRecyclerView = stakeRecyclerView;
        this.verticalCenterGuideline = verticalCenterGuideline;
        this.viewFlipper = viewFlipper;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutBetMenuBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutBetMenuBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_bet_menu, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutBetMenuBinding bind(View rootView) {
        int i = R.id.acceptButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.acceptButton);
        if (appCompatButton != null) {
            i = R.id.amountEditText;
            DetectKeyboardTextInputEditText detectKeyboardTextInputEditText = (DetectKeyboardTextInputEditText) ViewBindings.findChildViewById(rootView, R.id.amountEditText);
            if (detectKeyboardTextInputEditText != null) {
                i = R.id.amountMsgTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.amountMsgTextView);
                if (textView != null) {
                    i = R.id.amountPlaceBetLayout;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.amountPlaceBetLayout);
                    if (constraintLayout != null) {
                        i = R.id.betChangeTextView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.betChangeTextView);
                        if (textView2 != null) {
                            i = R.id.bonusTypeImageView;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.bonusTypeImageView);
                            if (imageView != null) {
                                i = R.id.clearAmountButton;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.clearAmountButton);
                                if (imageView2 != null) {
                                    i = R.id.currCodeTextView;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currCodeTextView);
                                    if (textView3 != null) {
                                        i = R.id.delete_button;
                                        AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.delete_button);
                                        if (appCompatButton2 != null) {
                                            i = R.id.depositButton;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.depositButton);
                                            if (imageView3 != null) {
                                                i = R.id.disableStake;
                                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.disableStake);
                                                if (findChildViewById != null) {
                                                    i = R.id.endBarrier;
                                                    Barrier barrier = (Barrier) ViewBindings.findChildViewById(rootView, R.id.endBarrier);
                                                    if (barrier != null) {
                                                        i = R.id.freeBetAmountTextView;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.freeBetAmountTextView);
                                                        if (textView4 != null) {
                                                            i = R.id.gotoLiveButton;
                                                            AppCompatButton appCompatButton3 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.gotoLiveButton);
                                                            if (appCompatButton3 != null) {
                                                                i = R.id.inputStakeLayout;
                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.inputStakeLayout);
                                                                if (frameLayout != null) {
                                                                    i = R.id.keyboard;
                                                                    KeyboardView keyboardView = (KeyboardView) ViewBindings.findChildViewById(rootView, R.id.keyboard);
                                                                    if (keyboardView != null) {
                                                                        LinearLayout linearLayout = (LinearLayout) rootView;
                                                                        i = R.id.menuCoeffMultiGroup;
                                                                        Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.menuCoeffMultiGroup);
                                                                        if (group != null) {
                                                                            i = R.id.menuCoeffMultiTextView;
                                                                            OddsTextView oddsTextView = (OddsTextView) ViewBindings.findChildViewById(rootView, R.id.menuCoeffMultiTextView);
                                                                            if (oddsTextView != null) {
                                                                                i = R.id.menuCoeffTextView;
                                                                                OddsTextView oddsTextView2 = (OddsTextView) ViewBindings.findChildViewById(rootView, R.id.menuCoeffTextView);
                                                                                if (oddsTextView2 != null) {
                                                                                    i = R.id.menuHeaderLayout;
                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.menuHeaderLayout);
                                                                                    if (constraintLayout2 != null) {
                                                                                        i = R.id.menuNameMultiTextView;
                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.menuNameMultiTextView);
                                                                                        if (textView5 != null) {
                                                                                            i = R.id.menuNameTextView;
                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.menuNameTextView);
                                                                                            if (textView6 != null) {
                                                                                                i = R.id.menuTitleMultiViewFlipper;
                                                                                                ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(rootView, R.id.menuTitleMultiViewFlipper);
                                                                                                if (viewFlipper != null) {
                                                                                                    i = R.id.outcomesAmountTextView;
                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.outcomesAmountTextView);
                                                                                                    if (textView7 != null) {
                                                                                                        i = R.id.placeBetButton;
                                                                                                        AppCompatButton appCompatButton4 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.placeBetButton);
                                                                                                        if (appCompatButton4 != null) {
                                                                                                            i = R.id.placeBetLayout;
                                                                                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.placeBetLayout);
                                                                                                            if (relativeLayout != null) {
                                                                                                                i = R.id.possibleWinXFactor;
                                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.possibleWinXFactor);
                                                                                                                if (textView8 != null) {
                                                                                                                    i = R.id.selectFreeBetLayout;
                                                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.selectFreeBetLayout);
                                                                                                                    if (linearLayout2 != null) {
                                                                                                                        i = R.id.shareBetButton;
                                                                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.shareBetButton);
                                                                                                                        if (imageView4 != null) {
                                                                                                                            i = R.id.someEventWereDeleted;
                                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.someEventWereDeleted);
                                                                                                                            if (textView9 != null) {
                                                                                                                                i = R.id.stakeChipsImageView;
                                                                                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.stakeChipsImageView);
                                                                                                                                if (imageView5 != null) {
                                                                                                                                    i = R.id.stakeChipsLayout;
                                                                                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeChipsLayout);
                                                                                                                                    if (linearLayout3 != null) {
                                                                                                                                        i = R.id.stakeChipsTextView;
                                                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeChipsTextView);
                                                                                                                                        if (textView10 != null) {
                                                                                                                                            i = R.id.stakeContainer;
                                                                                                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeContainer);
                                                                                                                                            if (linearLayout4 != null) {
                                                                                                                                                i = R.id.stakeLayout;
                                                                                                                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeLayout);
                                                                                                                                                if (linearLayout5 != null) {
                                                                                                                                                    i = R.id.stakeRecyclerView;
                                                                                                                                                    EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.stakeRecyclerView);
                                                                                                                                                    if (epoxyRecyclerView != null) {
                                                                                                                                                        i = R.id.verticalCenterGuideline;
                                                                                                                                                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.verticalCenterGuideline);
                                                                                                                                                        if (guideline != null) {
                                                                                                                                                            i = R.id.viewFlipper;
                                                                                                                                                            ViewFlipper viewFlipper2 = (ViewFlipper) ViewBindings.findChildViewById(rootView, R.id.viewFlipper);
                                                                                                                                                            if (viewFlipper2 != null) {
                                                                                                                                                                return new LayoutBetMenuBinding(linearLayout, appCompatButton, detectKeyboardTextInputEditText, textView, constraintLayout, textView2, imageView, imageView2, textView3, appCompatButton2, imageView3, findChildViewById, barrier, textView4, appCompatButton3, frameLayout, keyboardView, linearLayout, group, oddsTextView, oddsTextView2, constraintLayout2, textView5, textView6, viewFlipper, textView7, appCompatButton4, relativeLayout, textView8, linearLayout2, imageView4, textView9, imageView5, linearLayout3, textView10, linearLayout4, linearLayout5, epoxyRecyclerView, guideline, viewFlipper2);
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

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemBetSlipBinding implements ViewBinding {
    public final AppCompatButton acceptButton;
    public final ImageView animationArrow;
    public final FrameLayout background;
    public final ImageView binImageView;
    public final TextView coeffTextView;
    public final LinearLayout commonCoefText;
    public final View darkBack;
    public final TextView detailedStatusText;
    public final View disableOutcome;
    public final ImageView eventHotIcon;
    public final LinearLayout groupOfBadges;
    public final FrameLayout innerBackground;
    public final ItemLiveIconBinding liveImageView;
    public final LinearLayout mainHolder;
    public final TextView marketTextView;
    public final LinearLayout oldCoefLayout;
    public final TextView oldCoeffTextView;
    public final ItemOutrigntIconBinding outrightImageView;
    public final ConstraintLayout rootLayout;
    private final ConstraintLayout rootView;
    public final LinearLayout scoreAndTeamsGroup;
    public final TextView scoreTextView;
    public final View separatorView;
    public final ImageView sportImageView;
    public final TextView statusText;
    public final TextView teamsTextView;
    public final TextView timeTextView;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;

    private ItemBetSlipBinding(ConstraintLayout rootView, AppCompatButton acceptButton, ImageView animationArrow, FrameLayout background, ImageView binImageView, TextView coeffTextView, LinearLayout commonCoefText, View darkBack, TextView detailedStatusText, View disableOutcome, ImageView eventHotIcon, LinearLayout groupOfBadges, FrameLayout innerBackground, ItemLiveIconBinding liveImageView, LinearLayout mainHolder, TextView marketTextView, LinearLayout oldCoefLayout, TextView oldCoeffTextView, ItemOutrigntIconBinding outrightImageView, ConstraintLayout rootLayout, LinearLayout scoreAndTeamsGroup, TextView scoreTextView, View separatorView, ImageView sportImageView, TextView statusText, TextView teamsTextView, TextView timeTextView, View viewGradient, FrameLayout viewGradientHolder) {
        this.rootView = rootView;
        this.acceptButton = acceptButton;
        this.animationArrow = animationArrow;
        this.background = background;
        this.binImageView = binImageView;
        this.coeffTextView = coeffTextView;
        this.commonCoefText = commonCoefText;
        this.darkBack = darkBack;
        this.detailedStatusText = detailedStatusText;
        this.disableOutcome = disableOutcome;
        this.eventHotIcon = eventHotIcon;
        this.groupOfBadges = groupOfBadges;
        this.innerBackground = innerBackground;
        this.liveImageView = liveImageView;
        this.mainHolder = mainHolder;
        this.marketTextView = marketTextView;
        this.oldCoefLayout = oldCoefLayout;
        this.oldCoeffTextView = oldCoeffTextView;
        this.outrightImageView = outrightImageView;
        this.rootLayout = rootLayout;
        this.scoreAndTeamsGroup = scoreAndTeamsGroup;
        this.scoreTextView = scoreTextView;
        this.separatorView = separatorView;
        this.sportImageView = sportImageView;
        this.statusText = statusText;
        this.teamsTextView = teamsTextView;
        this.timeTextView = timeTextView;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemBetSlipBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemBetSlipBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_bet_slip, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemBetSlipBinding bind(View rootView) {
        int i = R.id.acceptButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.acceptButton);
        if (appCompatButton != null) {
            i = R.id.animationArrow;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.animationArrow);
            if (imageView != null) {
                i = R.id.background;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.background);
                if (frameLayout != null) {
                    i = R.id.binImageView;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.binImageView);
                    if (imageView2 != null) {
                        i = R.id.coeffTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.coeffTextView);
                        if (textView != null) {
                            i = R.id.commonCoefText;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.commonCoefText);
                            if (linearLayout != null) {
                                i = R.id.darkBack;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.darkBack);
                                if (findChildViewById != null) {
                                    i = R.id.detailed_status_text;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.detailed_status_text);
                                    if (textView2 != null) {
                                        i = R.id.disableOutcome;
                                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.disableOutcome);
                                        if (findChildViewById2 != null) {
                                            i = R.id.eventHotIcon;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.eventHotIcon);
                                            if (imageView3 != null) {
                                                i = R.id.groupOfBadges;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.groupOfBadges);
                                                if (linearLayout2 != null) {
                                                    i = R.id.innerBackground;
                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.innerBackground);
                                                    if (frameLayout2 != null) {
                                                        i = R.id.liveImageView;
                                                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.liveImageView);
                                                        if (findChildViewById3 != null) {
                                                            ItemLiveIconBinding bind = ItemLiveIconBinding.bind(findChildViewById3);
                                                            i = R.id.mainHolder;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.mainHolder);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.marketTextView;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.marketTextView);
                                                                if (textView3 != null) {
                                                                    i = R.id.oldCoefLayout;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.oldCoefLayout);
                                                                    if (linearLayout4 != null) {
                                                                        i = R.id.oldCoeffTextView;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.oldCoeffTextView);
                                                                        if (textView4 != null) {
                                                                            i = R.id.outrightImageView;
                                                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.outrightImageView);
                                                                            if (findChildViewById4 != null) {
                                                                                ItemOutrigntIconBinding bind2 = ItemOutrigntIconBinding.bind(findChildViewById4);
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                                                                i = R.id.scoreAndTeamsGroup;
                                                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.scoreAndTeamsGroup);
                                                                                if (linearLayout5 != null) {
                                                                                    i = R.id.scoreTextView;
                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.scoreTextView);
                                                                                    if (textView5 != null) {
                                                                                        i = R.id.separatorView;
                                                                                        View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.separatorView);
                                                                                        if (findChildViewById5 != null) {
                                                                                            i = R.id.sportImageView;
                                                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportImageView);
                                                                                            if (imageView4 != null) {
                                                                                                i = R.id.status_text;
                                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.status_text);
                                                                                                if (textView6 != null) {
                                                                                                    i = R.id.teamsTextView;
                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.teamsTextView);
                                                                                                    if (textView7 != null) {
                                                                                                        i = R.id.timeTextView;
                                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.timeTextView);
                                                                                                        if (textView8 != null) {
                                                                                                            i = R.id.viewGradient;
                                                                                                            View findChildViewById6 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                                                                                            if (findChildViewById6 != null) {
                                                                                                                i = R.id.viewGradientHolder;
                                                                                                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                                                                                                if (frameLayout3 != null) {
                                                                                                                    return new ItemBetSlipBinding(constraintLayout, appCompatButton, imageView, frameLayout, imageView2, textView, linearLayout, findChildViewById, textView2, findChildViewById2, imageView3, linearLayout2, frameLayout2, bind, linearLayout3, textView3, linearLayout4, textView4, bind2, constraintLayout, linearLayout5, textView5, findChildViewById5, imageView4, textView6, textView7, textView8, findChildViewById6, frameLayout3);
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

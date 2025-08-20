package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.more.vipProgram.view.VipProgramProgressBarCustomView;
/* loaded from: classes6.dex */
public final class FragmentVipCasinoBinding implements ViewBinding {
    public final LottieAnimationView animationLevelViewCasino;
    public final TextView availableExchangeTextViewCasino;
    public final TextView compointsTextViewCasino;
    public final TextView currentCompointsTextViewCasino;
    public final TextView currentLevelTextViewCasino;
    public final View dividerCasino;
    public final ImageButton exchangeButtonCasino;
    public final ImageView imageCompointsCasino;
    public final ImageView imageCurrentLevelCasino;
    public final ImageView imageMaxLevelCasino;
    public final ImageView imageNextLevelCasino;
    public final LinearLayout linearLayoutCompointsCasino;
    public final LinearLayout linearLayoutCurLevelCasino;
    public final LinearLayout linearLayoutNextLevelCasino;
    public final LinearLayout linearLayoutProgressCasino;
    public final ConstraintLayout main;
    public final CardView mainCardCasino;
    public final TextView maxCompointsTextViewCasino;
    public final VipProgramProgressBarCustomView progressBarCasino;
    public final FrameLayout progressCasino;
    private final CardView rootView;
    public final TextView titleCasino;
    public final ImageView vipCasinoGrayImageView;
    public final TextView vipCasinoRewardTextView;
    public final ImageView vipCasinoYellowImageView;

    private FragmentVipCasinoBinding(CardView rootView, LottieAnimationView animationLevelViewCasino, TextView availableExchangeTextViewCasino, TextView compointsTextViewCasino, TextView currentCompointsTextViewCasino, TextView currentLevelTextViewCasino, View dividerCasino, ImageButton exchangeButtonCasino, ImageView imageCompointsCasino, ImageView imageCurrentLevelCasino, ImageView imageMaxLevelCasino, ImageView imageNextLevelCasino, LinearLayout linearLayoutCompointsCasino, LinearLayout linearLayoutCurLevelCasino, LinearLayout linearLayoutNextLevelCasino, LinearLayout linearLayoutProgressCasino, ConstraintLayout main, CardView mainCardCasino, TextView maxCompointsTextViewCasino, VipProgramProgressBarCustomView progressBarCasino, FrameLayout progressCasino, TextView titleCasino, ImageView vipCasinoGrayImageView, TextView vipCasinoRewardTextView, ImageView vipCasinoYellowImageView) {
        this.rootView = rootView;
        this.animationLevelViewCasino = animationLevelViewCasino;
        this.availableExchangeTextViewCasino = availableExchangeTextViewCasino;
        this.compointsTextViewCasino = compointsTextViewCasino;
        this.currentCompointsTextViewCasino = currentCompointsTextViewCasino;
        this.currentLevelTextViewCasino = currentLevelTextViewCasino;
        this.dividerCasino = dividerCasino;
        this.exchangeButtonCasino = exchangeButtonCasino;
        this.imageCompointsCasino = imageCompointsCasino;
        this.imageCurrentLevelCasino = imageCurrentLevelCasino;
        this.imageMaxLevelCasino = imageMaxLevelCasino;
        this.imageNextLevelCasino = imageNextLevelCasino;
        this.linearLayoutCompointsCasino = linearLayoutCompointsCasino;
        this.linearLayoutCurLevelCasino = linearLayoutCurLevelCasino;
        this.linearLayoutNextLevelCasino = linearLayoutNextLevelCasino;
        this.linearLayoutProgressCasino = linearLayoutProgressCasino;
        this.main = main;
        this.mainCardCasino = mainCardCasino;
        this.maxCompointsTextViewCasino = maxCompointsTextViewCasino;
        this.progressBarCasino = progressBarCasino;
        this.progressCasino = progressCasino;
        this.titleCasino = titleCasino;
        this.vipCasinoGrayImageView = vipCasinoGrayImageView;
        this.vipCasinoRewardTextView = vipCasinoRewardTextView;
        this.vipCasinoYellowImageView = vipCasinoYellowImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static FragmentVipCasinoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVipCasinoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_vip_casino, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentVipCasinoBinding bind(View rootView) {
        int i = R.id.animationLevelViewCasino;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.animationLevelViewCasino);
        if (lottieAnimationView != null) {
            i = R.id.availableExchangeTextViewCasino;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.availableExchangeTextViewCasino);
            if (textView != null) {
                i = R.id.compointsTextViewCasino;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.compointsTextViewCasino);
                if (textView2 != null) {
                    i = R.id.currentCompointsTextViewCasino;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currentCompointsTextViewCasino);
                    if (textView3 != null) {
                        i = R.id.currentLevelTextViewCasino;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currentLevelTextViewCasino);
                        if (textView4 != null) {
                            i = R.id.dividerCasino;
                            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.dividerCasino);
                            if (findChildViewById != null) {
                                i = R.id.exchangeButtonCasino;
                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.exchangeButtonCasino);
                                if (imageButton != null) {
                                    i = R.id.imageCompointsCasino;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageCompointsCasino);
                                    if (imageView != null) {
                                        i = R.id.imageCurrentLevelCasino;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageCurrentLevelCasino);
                                        if (imageView2 != null) {
                                            i = R.id.imageMaxLevelCasino;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageMaxLevelCasino);
                                            if (imageView3 != null) {
                                                i = R.id.imageNextLevelCasino;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageNextLevelCasino);
                                                if (imageView4 != null) {
                                                    i = R.id.linearLayoutCompointsCasino;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutCompointsCasino);
                                                    if (linearLayout != null) {
                                                        i = R.id.linearLayoutCurLevelCasino;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutCurLevelCasino);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.linearLayoutNextLevelCasino;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutNextLevelCasino);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.linearLayoutProgressCasino;
                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutProgressCasino);
                                                                if (linearLayout4 != null) {
                                                                    i = R.id.main;
                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.main);
                                                                    if (constraintLayout != null) {
                                                                        CardView cardView = (CardView) rootView;
                                                                        i = R.id.maxCompointsTextViewCasino;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.maxCompointsTextViewCasino);
                                                                        if (textView5 != null) {
                                                                            i = R.id.progressBarCasino;
                                                                            VipProgramProgressBarCustomView vipProgramProgressBarCustomView = (VipProgramProgressBarCustomView) ViewBindings.findChildViewById(rootView, R.id.progressBarCasino);
                                                                            if (vipProgramProgressBarCustomView != null) {
                                                                                i = R.id.progressCasino;
                                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.progressCasino);
                                                                                if (frameLayout != null) {
                                                                                    i = R.id.titleCasino;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleCasino);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.vipCasinoGrayImageView;
                                                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.vipCasinoGrayImageView);
                                                                                        if (imageView5 != null) {
                                                                                            i = R.id.vipCasinoRewardTextView;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.vipCasinoRewardTextView);
                                                                                            if (textView7 != null) {
                                                                                                i = R.id.vipCasinoYellowImageView;
                                                                                                ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.vipCasinoYellowImageView);
                                                                                                if (imageView6 != null) {
                                                                                                    return new FragmentVipCasinoBinding(cardView, lottieAnimationView, textView, textView2, textView3, textView4, findChildViewById, imageButton, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, constraintLayout, cardView, textView5, vipProgramProgressBarCustomView, frameLayout, textView6, imageView5, textView7, imageView6);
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

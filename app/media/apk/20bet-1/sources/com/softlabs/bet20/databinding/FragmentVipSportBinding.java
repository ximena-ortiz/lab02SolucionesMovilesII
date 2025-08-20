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
public final class FragmentVipSportBinding implements ViewBinding {
    public final LottieAnimationView animationLevelView;
    public final TextView availableExchangeTextViewVipSport;
    public final TextView compointsTextViewVipSport;
    public final TextView currentCompointsTextViewVipSport;
    public final TextView currentLevelTextViewVipSport;
    public final View dividerVipSport;
    public final ImageButton exchangeButtonVipSport;
    public final ImageView imageCompointsVipSport;
    public final ImageView imageCurrentLevelVipSport;
    public final ImageView imageMaxLevelVipSport;
    public final ImageView imageNextLevelVipSport;
    public final LinearLayout linearLayoutCompointsVipSport;
    public final LinearLayout linearLayoutCurLevelVipSport;
    public final LinearLayout linearLayoutNextLevelVipSport;
    public final LinearLayout linearLayoutProgressVipSport;
    public final CardView mainCardVipSport;
    public final ConstraintLayout mainVipSport;
    public final TextView maxCompointsTextViewVipSport;
    public final VipProgramProgressBarCustomView progressBar;
    public final FrameLayout progressVipSport;
    private final CardView rootView;
    public final TextView titleVipSport;
    public final ImageView vipSportGrayImageView;
    public final ImageView vipSportIconYellowImageView;
    public final FrameLayout vipSportNextLevelIconFrameLayout;
    public final TextView vipSportRewardTextView;

    private FragmentVipSportBinding(CardView rootView, LottieAnimationView animationLevelView, TextView availableExchangeTextViewVipSport, TextView compointsTextViewVipSport, TextView currentCompointsTextViewVipSport, TextView currentLevelTextViewVipSport, View dividerVipSport, ImageButton exchangeButtonVipSport, ImageView imageCompointsVipSport, ImageView imageCurrentLevelVipSport, ImageView imageMaxLevelVipSport, ImageView imageNextLevelVipSport, LinearLayout linearLayoutCompointsVipSport, LinearLayout linearLayoutCurLevelVipSport, LinearLayout linearLayoutNextLevelVipSport, LinearLayout linearLayoutProgressVipSport, CardView mainCardVipSport, ConstraintLayout mainVipSport, TextView maxCompointsTextViewVipSport, VipProgramProgressBarCustomView progressBar, FrameLayout progressVipSport, TextView titleVipSport, ImageView vipSportGrayImageView, ImageView vipSportIconYellowImageView, FrameLayout vipSportNextLevelIconFrameLayout, TextView vipSportRewardTextView) {
        this.rootView = rootView;
        this.animationLevelView = animationLevelView;
        this.availableExchangeTextViewVipSport = availableExchangeTextViewVipSport;
        this.compointsTextViewVipSport = compointsTextViewVipSport;
        this.currentCompointsTextViewVipSport = currentCompointsTextViewVipSport;
        this.currentLevelTextViewVipSport = currentLevelTextViewVipSport;
        this.dividerVipSport = dividerVipSport;
        this.exchangeButtonVipSport = exchangeButtonVipSport;
        this.imageCompointsVipSport = imageCompointsVipSport;
        this.imageCurrentLevelVipSport = imageCurrentLevelVipSport;
        this.imageMaxLevelVipSport = imageMaxLevelVipSport;
        this.imageNextLevelVipSport = imageNextLevelVipSport;
        this.linearLayoutCompointsVipSport = linearLayoutCompointsVipSport;
        this.linearLayoutCurLevelVipSport = linearLayoutCurLevelVipSport;
        this.linearLayoutNextLevelVipSport = linearLayoutNextLevelVipSport;
        this.linearLayoutProgressVipSport = linearLayoutProgressVipSport;
        this.mainCardVipSport = mainCardVipSport;
        this.mainVipSport = mainVipSport;
        this.maxCompointsTextViewVipSport = maxCompointsTextViewVipSport;
        this.progressBar = progressBar;
        this.progressVipSport = progressVipSport;
        this.titleVipSport = titleVipSport;
        this.vipSportGrayImageView = vipSportGrayImageView;
        this.vipSportIconYellowImageView = vipSportIconYellowImageView;
        this.vipSportNextLevelIconFrameLayout = vipSportNextLevelIconFrameLayout;
        this.vipSportRewardTextView = vipSportRewardTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static FragmentVipSportBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentVipSportBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_vip_sport, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentVipSportBinding bind(View rootView) {
        int i = R.id.animationLevelView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.animationLevelView);
        if (lottieAnimationView != null) {
            i = R.id.availableExchangeTextViewVipSport;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.availableExchangeTextViewVipSport);
            if (textView != null) {
                i = R.id.compointsTextViewVipSport;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.compointsTextViewVipSport);
                if (textView2 != null) {
                    i = R.id.currentCompointsTextViewVipSport;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currentCompointsTextViewVipSport);
                    if (textView3 != null) {
                        i = R.id.currentLevelTextViewVipSport;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currentLevelTextViewVipSport);
                        if (textView4 != null) {
                            i = R.id.dividerVipSport;
                            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.dividerVipSport);
                            if (findChildViewById != null) {
                                i = R.id.exchangeButtonVipSport;
                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, R.id.exchangeButtonVipSport);
                                if (imageButton != null) {
                                    i = R.id.imageCompointsVipSport;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageCompointsVipSport);
                                    if (imageView != null) {
                                        i = R.id.imageCurrentLevelVipSport;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageCurrentLevelVipSport);
                                        if (imageView2 != null) {
                                            i = R.id.imageMaxLevelVipSport;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageMaxLevelVipSport);
                                            if (imageView3 != null) {
                                                i = R.id.imageNextLevelVipSport;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageNextLevelVipSport);
                                                if (imageView4 != null) {
                                                    i = R.id.linearLayoutCompointsVipSport;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutCompointsVipSport);
                                                    if (linearLayout != null) {
                                                        i = R.id.linearLayoutCurLevelVipSport;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutCurLevelVipSport);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.linearLayoutNextLevelVipSport;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutNextLevelVipSport);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.linearLayoutProgressVipSport;
                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayoutProgressVipSport);
                                                                if (linearLayout4 != null) {
                                                                    CardView cardView = (CardView) rootView;
                                                                    i = R.id.mainVipSport;
                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.mainVipSport);
                                                                    if (constraintLayout != null) {
                                                                        i = R.id.maxCompointsTextViewVipSport;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.maxCompointsTextViewVipSport);
                                                                        if (textView5 != null) {
                                                                            i = R.id.progressBar;
                                                                            VipProgramProgressBarCustomView vipProgramProgressBarCustomView = (VipProgramProgressBarCustomView) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                                                                            if (vipProgramProgressBarCustomView != null) {
                                                                                i = R.id.progressVipSport;
                                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.progressVipSport);
                                                                                if (frameLayout != null) {
                                                                                    i = R.id.titleVipSport;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleVipSport);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.vipSportGrayImageView;
                                                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.vipSportGrayImageView);
                                                                                        if (imageView5 != null) {
                                                                                            i = R.id.vipSportIconYellowImageView;
                                                                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.vipSportIconYellowImageView);
                                                                                            if (imageView6 != null) {
                                                                                                i = R.id.vipSportNextLevelIconFrameLayout;
                                                                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.vipSportNextLevelIconFrameLayout);
                                                                                                if (frameLayout2 != null) {
                                                                                                    i = R.id.vipSportRewardTextView;
                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.vipSportRewardTextView);
                                                                                                    if (textView7 != null) {
                                                                                                        return new FragmentVipSportBinding(cardView, lottieAnimationView, textView, textView2, textView3, textView4, findChildViewById, imageButton, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, cardView, constraintLayout, textView5, vipProgramProgressBarCustomView, frameLayout, textView6, imageView5, imageView6, frameLayout2, textView7);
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

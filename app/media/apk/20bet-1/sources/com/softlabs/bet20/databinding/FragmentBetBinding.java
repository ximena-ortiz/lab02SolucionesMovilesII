package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMH;
import com.softlabs.bet20.architecture.core.view.customViews.ZeroInsetsConstraintLayout;
/* loaded from: classes6.dex */
public final class FragmentBetBinding implements ViewBinding {
    public final AppCompatButton actionButton;
    public final ImageView backButton;
    public final View betsBackground;
    public final EpoxyRecyclerView betsRecyclerView;
    public final AppCompatImageButton binButton;
    public final LayoutBetMenuAndTaxesBinding bottomSheetBody;
    public final CoordinatorLayout bottomSheetLayout;
    public final ImageView brandIconView;
    public final View disableBetMenu;
    public final View disableTopMenu;
    public final TextView errorText;
    public final AppCompatImageButton icFlashWhite;
    public final LottieAnimationView imageView2;
    public final ConstraintLayout mainHolder;
    public final PlaceHolderModelMH noInternetHolder;
    public final Group problemBetsGroup;
    private final ZeroInsetsConstraintLayout rootView;
    public final NestedScrollView scrollView;
    public final Guideline statusBarLine;
    public final Guideline statusBarLine2;
    public final TabLayout tabLayout;
    public final Space taxesSpacer;
    public final Toolbar toolbar;
    public final View viewGradient;
    public final FrameLayout viewGradientHolder;

    private FragmentBetBinding(ZeroInsetsConstraintLayout rootView, AppCompatButton actionButton, ImageView backButton, View betsBackground, EpoxyRecyclerView betsRecyclerView, AppCompatImageButton binButton, LayoutBetMenuAndTaxesBinding bottomSheetBody, CoordinatorLayout bottomSheetLayout, ImageView brandIconView, View disableBetMenu, View disableTopMenu, TextView errorText, AppCompatImageButton icFlashWhite, LottieAnimationView imageView2, ConstraintLayout mainHolder, PlaceHolderModelMH noInternetHolder, Group problemBetsGroup, NestedScrollView scrollView, Guideline statusBarLine, Guideline statusBarLine2, TabLayout tabLayout, Space taxesSpacer, Toolbar toolbar, View viewGradient, FrameLayout viewGradientHolder) {
        this.rootView = rootView;
        this.actionButton = actionButton;
        this.backButton = backButton;
        this.betsBackground = betsBackground;
        this.betsRecyclerView = betsRecyclerView;
        this.binButton = binButton;
        this.bottomSheetBody = bottomSheetBody;
        this.bottomSheetLayout = bottomSheetLayout;
        this.brandIconView = brandIconView;
        this.disableBetMenu = disableBetMenu;
        this.disableTopMenu = disableTopMenu;
        this.errorText = errorText;
        this.icFlashWhite = icFlashWhite;
        this.imageView2 = imageView2;
        this.mainHolder = mainHolder;
        this.noInternetHolder = noInternetHolder;
        this.problemBetsGroup = problemBetsGroup;
        this.scrollView = scrollView;
        this.statusBarLine = statusBarLine;
        this.statusBarLine2 = statusBarLine2;
        this.tabLayout = tabLayout;
        this.taxesSpacer = taxesSpacer;
        this.toolbar = toolbar;
        this.viewGradient = viewGradient;
        this.viewGradientHolder = viewGradientHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ZeroInsetsConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentBetBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentBetBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_bet, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentBetBinding bind(View rootView) {
        int i = R.id.actionButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.actionButton);
        if (appCompatButton != null) {
            i = R.id.back_button;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.back_button);
            if (imageView != null) {
                i = R.id.betsBackground;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.betsBackground);
                if (findChildViewById != null) {
                    i = R.id.betsRecyclerView;
                    EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.betsRecyclerView);
                    if (epoxyRecyclerView != null) {
                        i = R.id.bin_button;
                        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(rootView, R.id.bin_button);
                        if (appCompatImageButton != null) {
                            i = R.id.bottomSheetBody;
                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.bottomSheetBody);
                            if (findChildViewById2 != null) {
                                LayoutBetMenuAndTaxesBinding bind = LayoutBetMenuAndTaxesBinding.bind(findChildViewById2);
                                i = R.id.bottomSheetLayout;
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(rootView, R.id.bottomSheetLayout);
                                if (coordinatorLayout != null) {
                                    i = R.id.brandIconView;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.brandIconView);
                                    if (imageView2 != null) {
                                        i = R.id.disableBetMenu;
                                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.disableBetMenu);
                                        if (findChildViewById3 != null) {
                                            i = R.id.disableTopMenu;
                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.disableTopMenu);
                                            if (findChildViewById4 != null) {
                                                i = R.id.errorText;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.errorText);
                                                if (textView != null) {
                                                    i = R.id.ic_flash_white;
                                                    AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) ViewBindings.findChildViewById(rootView, R.id.ic_flash_white);
                                                    if (appCompatImageButton2 != null) {
                                                        i = R.id.imageView2;
                                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.imageView2);
                                                        if (lottieAnimationView != null) {
                                                            i = R.id.mainHolder;
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.mainHolder);
                                                            if (constraintLayout != null) {
                                                                i = R.id.noInternetHolder;
                                                                PlaceHolderModelMH placeHolderModelMH = (PlaceHolderModelMH) ViewBindings.findChildViewById(rootView, R.id.noInternetHolder);
                                                                if (placeHolderModelMH != null) {
                                                                    i = R.id.problem_bets_group;
                                                                    Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.problem_bets_group);
                                                                    if (group != null) {
                                                                        i = R.id.scrollView;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, R.id.scrollView);
                                                                        if (nestedScrollView != null) {
                                                                            i = R.id.statusBarLine;
                                                                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                                                                            if (guideline != null) {
                                                                                i = R.id.statusBarLine2;
                                                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine2);
                                                                                if (guideline2 != null) {
                                                                                    i = R.id.tabLayout;
                                                                                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayout);
                                                                                    if (tabLayout != null) {
                                                                                        i = R.id.taxesSpacer;
                                                                                        Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.taxesSpacer);
                                                                                        if (space != null) {
                                                                                            i = R.id.toolbar;
                                                                                            Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(rootView, R.id.toolbar);
                                                                                            if (toolbar != null) {
                                                                                                i = R.id.viewGradient;
                                                                                                View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                                                                                if (findChildViewById5 != null) {
                                                                                                    i = R.id.viewGradientHolder;
                                                                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                                                                                    if (frameLayout != null) {
                                                                                                        return new FragmentBetBinding((ZeroInsetsConstraintLayout) rootView, appCompatButton, imageView, findChildViewById, epoxyRecyclerView, appCompatImageButton, bind, coordinatorLayout, imageView2, findChildViewById3, findChildViewById4, textView, appCompatImageButton2, lottieAnimationView, constraintLayout, placeHolderModelMH, group, nestedScrollView, guideline, guideline2, tabLayout, space, toolbar, findChildViewById5, frameLayout);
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

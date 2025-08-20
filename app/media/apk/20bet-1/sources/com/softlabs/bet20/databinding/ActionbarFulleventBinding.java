package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.events.CounterView;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.EventInfoView;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.EventStatView;
/* loaded from: classes6.dex */
public final class ActionbarFulleventBinding implements ViewBinding {
    public final ImageView backImageView;
    public final EventInfoView eventInfoView;
    public final EventStatView eventStatView;
    public final FrameLayout frameLayout;
    public final ItemLiveIconBinding liveImage;
    public final FrameLayout liveImageMotionHolder;
    public final ImageView placeHolder;
    public final CounterView preMatchCounter;
    public final FrameLayout preMatchCounterMotionHolder;
    public final ConstraintLayout rootView;
    private final ConstraintLayout rootView_;
    public final ShapeableImageView sportImage;
    public final ShapeableImageView sportImageBackground;
    public final FrameLayout sportImageHolder;
    public final ImageView sportImageView;
    public final TextView subtitleTextView;
    public final TabLayout tabLayout;
    public final FrameLayout tabLayoutMask;
    public final TextView titleTextView;
    public final FragmentContainerView videoFragmentContainer;
    public final ConstraintLayout videoFragmentContainerWithPlaceHolder;

    private ActionbarFulleventBinding(ConstraintLayout rootView_, ImageView backImageView, EventInfoView eventInfoView, EventStatView eventStatView, FrameLayout frameLayout, ItemLiveIconBinding liveImage, FrameLayout liveImageMotionHolder, ImageView placeHolder, CounterView preMatchCounter, FrameLayout preMatchCounterMotionHolder, ConstraintLayout rootView, ShapeableImageView sportImage, ShapeableImageView sportImageBackground, FrameLayout sportImageHolder, ImageView sportImageView, TextView subtitleTextView, TabLayout tabLayout, FrameLayout tabLayoutMask, TextView titleTextView, FragmentContainerView videoFragmentContainer, ConstraintLayout videoFragmentContainerWithPlaceHolder) {
        this.rootView_ = rootView_;
        this.backImageView = backImageView;
        this.eventInfoView = eventInfoView;
        this.eventStatView = eventStatView;
        this.frameLayout = frameLayout;
        this.liveImage = liveImage;
        this.liveImageMotionHolder = liveImageMotionHolder;
        this.placeHolder = placeHolder;
        this.preMatchCounter = preMatchCounter;
        this.preMatchCounterMotionHolder = preMatchCounterMotionHolder;
        this.rootView = rootView;
        this.sportImage = sportImage;
        this.sportImageBackground = sportImageBackground;
        this.sportImageHolder = sportImageHolder;
        this.sportImageView = sportImageView;
        this.subtitleTextView = subtitleTextView;
        this.tabLayout = tabLayout;
        this.tabLayoutMask = tabLayoutMask;
        this.titleTextView = titleTextView;
        this.videoFragmentContainer = videoFragmentContainer;
        this.videoFragmentContainerWithPlaceHolder = videoFragmentContainerWithPlaceHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ActionbarFulleventBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionbarFulleventBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.actionbar_fullevent, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActionbarFulleventBinding bind(View rootView) {
        int i = R.id.backImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backImageView);
        if (imageView != null) {
            i = R.id.eventInfoView;
            EventInfoView eventInfoView = (EventInfoView) ViewBindings.findChildViewById(rootView, R.id.eventInfoView);
            if (eventInfoView != null) {
                i = R.id.eventStatView;
                EventStatView eventStatView = (EventStatView) ViewBindings.findChildViewById(rootView, R.id.eventStatView);
                if (eventStatView != null) {
                    i = R.id.frameLayout;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.frameLayout);
                    if (frameLayout != null) {
                        i = R.id.liveImage;
                        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.liveImage);
                        if (findChildViewById != null) {
                            ItemLiveIconBinding bind = ItemLiveIconBinding.bind(findChildViewById);
                            i = R.id.liveImageMotionHolder;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.liveImageMotionHolder);
                            if (frameLayout2 != null) {
                                i = R.id.placeHolder;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.placeHolder);
                                if (imageView2 != null) {
                                    i = R.id.preMatchCounter;
                                    CounterView counterView = (CounterView) ViewBindings.findChildViewById(rootView, R.id.preMatchCounter);
                                    if (counterView != null) {
                                        i = R.id.preMatchCounterMotionHolder;
                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.preMatchCounterMotionHolder);
                                        if (frameLayout3 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                            i = R.id.sportImage;
                                            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.sportImage);
                                            if (shapeableImageView != null) {
                                                i = R.id.sportImageBackground;
                                                ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.sportImageBackground);
                                                if (shapeableImageView2 != null) {
                                                    i = R.id.sportImageHolder;
                                                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.sportImageHolder);
                                                    if (frameLayout4 != null) {
                                                        i = R.id.sportImageView;
                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportImageView);
                                                        if (imageView3 != null) {
                                                            i = R.id.subtitleTextView;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitleTextView);
                                                            if (textView != null) {
                                                                i = R.id.tabLayout;
                                                                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayout);
                                                                if (tabLayout != null) {
                                                                    i = R.id.tabLayoutMask;
                                                                    FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayoutMask);
                                                                    if (frameLayout5 != null) {
                                                                        i = R.id.titleTextView;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleTextView);
                                                                        if (textView2 != null) {
                                                                            i = R.id.videoFragmentContainer;
                                                                            FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, R.id.videoFragmentContainer);
                                                                            if (fragmentContainerView != null) {
                                                                                i = R.id.videoFragmentContainerWithPlaceHolder;
                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.videoFragmentContainerWithPlaceHolder);
                                                                                if (constraintLayout2 != null) {
                                                                                    return new ActionbarFulleventBinding(constraintLayout, imageView, eventInfoView, eventStatView, frameLayout, bind, frameLayout2, imageView2, counterView, frameLayout3, constraintLayout, shapeableImageView, shapeableImageView2, frameLayout4, imageView3, textView, tabLayout, frameLayout5, textView2, fragmentContainerView, constraintLayout2);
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

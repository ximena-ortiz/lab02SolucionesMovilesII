package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.features.couponView.presentation.CouponView;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.TabLayoutWithCustomTextView;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.FullEventActionBarView;
/* loaded from: classes6.dex */
public final class FragmentFullEventBinding implements ViewBinding {
    public final CouponView couponView;
    public final FullEventActionBarView customActionBar;
    public final RelativeLayout fullEventFabContainer;
    public final LinearLayout header;
    public final TextView internetText;
    public final LinearLayout loaderFullEvent;
    public final LoaderView loaderView1;
    public final LoaderView loaderView2;
    public final LoaderView loaderView3;
    public final LoaderView loaderView4;
    public final LoaderView loaderView5;
    public final LoaderView loaderView6;
    public final FrameLayout loaderViewHolder;
    public final CoordinatorLayout main;
    public final TabLayoutWithCustomTextView marketTabLayout;
    public final EpoxyRecyclerView recyclerView;
    private final CoordinatorLayout rootView;

    private FragmentFullEventBinding(CoordinatorLayout rootView, CouponView couponView, FullEventActionBarView customActionBar, RelativeLayout fullEventFabContainer, LinearLayout header, TextView internetText, LinearLayout loaderFullEvent, LoaderView loaderView1, LoaderView loaderView2, LoaderView loaderView3, LoaderView loaderView4, LoaderView loaderView5, LoaderView loaderView6, FrameLayout loaderViewHolder, CoordinatorLayout main, TabLayoutWithCustomTextView marketTabLayout, EpoxyRecyclerView recyclerView) {
        this.rootView = rootView;
        this.couponView = couponView;
        this.customActionBar = customActionBar;
        this.fullEventFabContainer = fullEventFabContainer;
        this.header = header;
        this.internetText = internetText;
        this.loaderFullEvent = loaderFullEvent;
        this.loaderView1 = loaderView1;
        this.loaderView2 = loaderView2;
        this.loaderView3 = loaderView3;
        this.loaderView4 = loaderView4;
        this.loaderView5 = loaderView5;
        this.loaderView6 = loaderView6;
        this.loaderViewHolder = loaderViewHolder;
        this.main = main;
        this.marketTabLayout = marketTabLayout;
        this.recyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFullEventBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFullEventBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_full_event, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentFullEventBinding bind(View rootView) {
        int i = R.id.couponView;
        CouponView couponView = (CouponView) ViewBindings.findChildViewById(rootView, R.id.couponView);
        if (couponView != null) {
            i = R.id.customActionBar;
            FullEventActionBarView fullEventActionBarView = (FullEventActionBarView) ViewBindings.findChildViewById(rootView, R.id.customActionBar);
            if (fullEventActionBarView != null) {
                i = R.id.fullEventFabContainer;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.fullEventFabContainer);
                if (relativeLayout != null) {
                    i = R.id.header;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.header);
                    if (linearLayout != null) {
                        i = R.id.internetText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                        if (textView != null) {
                            i = R.id.loaderFullEvent;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.loaderFullEvent);
                            if (linearLayout2 != null) {
                                i = R.id.loaderView1;
                                LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
                                if (loaderView != null) {
                                    i = R.id.loaderView2;
                                    LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView2);
                                    if (loaderView2 != null) {
                                        i = R.id.loaderView3;
                                        LoaderView loaderView3 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView3);
                                        if (loaderView3 != null) {
                                            i = R.id.loaderView4;
                                            LoaderView loaderView4 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView4);
                                            if (loaderView4 != null) {
                                                i = R.id.loaderView5;
                                                LoaderView loaderView5 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView5);
                                                if (loaderView5 != null) {
                                                    i = R.id.loaderView6;
                                                    LoaderView loaderView6 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView6);
                                                    if (loaderView6 != null) {
                                                        i = R.id.loaderViewHolder;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.loaderViewHolder);
                                                        if (frameLayout != null) {
                                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) rootView;
                                                            i = R.id.marketTabLayout;
                                                            TabLayoutWithCustomTextView tabLayoutWithCustomTextView = (TabLayoutWithCustomTextView) ViewBindings.findChildViewById(rootView, R.id.marketTabLayout);
                                                            if (tabLayoutWithCustomTextView != null) {
                                                                i = R.id.recyclerView;
                                                                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerView);
                                                                if (epoxyRecyclerView != null) {
                                                                    return new FragmentFullEventBinding(coordinatorLayout, couponView, fullEventActionBarView, relativeLayout, linearLayout, textView, linearLayout2, loaderView, loaderView2, loaderView3, loaderView4, loaderView5, loaderView6, frameLayout, coordinatorLayout, tabLayoutWithCustomTextView, epoxyRecyclerView);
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

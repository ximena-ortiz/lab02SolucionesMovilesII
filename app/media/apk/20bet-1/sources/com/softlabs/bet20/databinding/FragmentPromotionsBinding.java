package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
/* loaded from: classes6.dex */
public final class FragmentPromotionsBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;
    public final LoaderView tabLoader;
    public final ViewPager2 viewpager;

    private FragmentPromotionsBinding(ConstraintLayout rootView, CustomActionBar actionBar, OnlyVerticalSwipeRefreshLayout refreshLayout, TabLayout tabLayout, LoaderView tabLoader, ViewPager2 viewpager) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.refreshLayout = refreshLayout;
        this.tabLayout = tabLayout;
        this.tabLoader = tabLoader;
        this.viewpager = viewpager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPromotionsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPromotionsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_promotions, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPromotionsBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.refreshLayout;
            OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
            if (onlyVerticalSwipeRefreshLayout != null) {
                i = R.id.tabLayout;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayout);
                if (tabLayout != null) {
                    i = R.id.tabLoader;
                    LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.tabLoader);
                    if (loaderView != null) {
                        i = R.id.viewpager;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.viewpager);
                        if (viewPager2 != null) {
                            return new FragmentPromotionsBinding((ConstraintLayout) rootView, customActionBar, onlyVerticalSwipeRefreshLayout, tabLayout, loaderView, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

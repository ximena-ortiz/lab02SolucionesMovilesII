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
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
/* loaded from: classes6.dex */
public final class FragmentTransactionHistoryBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final TabLayout filterView;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;
    public final ViewPager2 viewpager;

    private FragmentTransactionHistoryBinding(ConstraintLayout rootView, CustomActionBar actionBar, TabLayout filterView, OnlyVerticalSwipeRefreshLayout refreshLayout, ViewPager2 viewpager) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.filterView = filterView;
        this.refreshLayout = refreshLayout;
        this.viewpager = viewpager;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTransactionHistoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTransactionHistoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_transaction_history, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentTransactionHistoryBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.filterView;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.filterView);
            if (tabLayout != null) {
                i = R.id.refreshLayout;
                OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
                if (onlyVerticalSwipeRefreshLayout != null) {
                    i = R.id.viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.viewpager);
                    if (viewPager2 != null) {
                        return new FragmentTransactionHistoryBinding((ConstraintLayout) rootView, customActionBar, tabLayout, onlyVerticalSwipeRefreshLayout, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

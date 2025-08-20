package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderForListView;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
/* loaded from: classes6.dex */
public final class FragmentMybetsBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final LinearLayout betsEmpty;
    public final RecyclerView betsRecycleView;
    public final AppCompatButton liveButton;
    public final LoaderForListView loaderView;
    public final EmptyDataView noDataView;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;

    private FragmentMybetsBinding(ConstraintLayout rootView, CustomActionBar actionBar, LinearLayout betsEmpty, RecyclerView betsRecycleView, AppCompatButton liveButton, LoaderForListView loaderView, EmptyDataView noDataView, OnlyVerticalSwipeRefreshLayout refreshLayout) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.betsEmpty = betsEmpty;
        this.betsRecycleView = betsRecycleView;
        this.liveButton = liveButton;
        this.loaderView = loaderView;
        this.noDataView = noDataView;
        this.refreshLayout = refreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentMybetsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentMybetsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_mybets, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentMybetsBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.betsEmpty;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.betsEmpty);
            if (linearLayout != null) {
                i = R.id.betsRecycleView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.betsRecycleView);
                if (recyclerView != null) {
                    i = R.id.liveButton;
                    AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.liveButton);
                    if (appCompatButton != null) {
                        i = R.id.loaderView;
                        LoaderForListView loaderForListView = (LoaderForListView) ViewBindings.findChildViewById(rootView, R.id.loaderView);
                        if (loaderForListView != null) {
                            i = R.id.noDataView;
                            EmptyDataView emptyDataView = (EmptyDataView) ViewBindings.findChildViewById(rootView, R.id.noDataView);
                            if (emptyDataView != null) {
                                i = R.id.refreshLayout;
                                OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
                                if (onlyVerticalSwipeRefreshLayout != null) {
                                    return new FragmentMybetsBinding((ConstraintLayout) rootView, customActionBar, linearLayout, recyclerView, appCompatButton, loaderForListView, emptyDataView, onlyVerticalSwipeRefreshLayout);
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

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
/* loaded from: classes6.dex */
public final class FragmentAccountVerificationBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final EpoxyRecyclerView epoxyRecyclerView;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;

    private FragmentAccountVerificationBinding(ConstraintLayout rootView, CustomActionBar actionBar, EpoxyRecyclerView epoxyRecyclerView, OnlyVerticalSwipeRefreshLayout refreshLayout) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.epoxyRecyclerView = epoxyRecyclerView;
        this.refreshLayout = refreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAccountVerificationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentAccountVerificationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_account_verification, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentAccountVerificationBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.epoxyRecyclerView;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyRecyclerView);
            if (epoxyRecyclerView != null) {
                i = R.id.refreshLayout;
                OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
                if (onlyVerticalSwipeRefreshLayout != null) {
                    return new FragmentAccountVerificationBinding((ConstraintLayout) rootView, customActionBar, epoxyRecyclerView, onlyVerticalSwipeRefreshLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

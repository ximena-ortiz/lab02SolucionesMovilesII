package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
/* loaded from: classes6.dex */
public final class FragmentSportExListBinding implements ViewBinding {
    public final EpoxyRecyclerView recyclerLeaguesView;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;

    private FragmentSportExListBinding(ConstraintLayout rootView, EpoxyRecyclerView recyclerLeaguesView, OnlyVerticalSwipeRefreshLayout refreshLayout) {
        this.rootView = rootView;
        this.recyclerLeaguesView = recyclerLeaguesView;
        this.refreshLayout = refreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSportExListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSportExListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_sport_ex_list, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSportExListBinding bind(View rootView) {
        int i = R.id.recyclerLeaguesView;
        EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerLeaguesView);
        if (epoxyRecyclerView != null) {
            i = R.id.refreshLayout;
            OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
            if (onlyVerticalSwipeRefreshLayout != null) {
                return new FragmentSportExListBinding((ConstraintLayout) rootView, epoxyRecyclerView, onlyVerticalSwipeRefreshLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

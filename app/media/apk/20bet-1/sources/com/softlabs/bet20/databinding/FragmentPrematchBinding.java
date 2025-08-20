package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItem;
/* loaded from: classes6.dex */
public final class FragmentPrematchBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final EpoxyRecyclerView epoxyRecyclerView;
    public final FragmentContainerView fragmentContainer;
    private final ConstraintLayout rootView;
    public final SearchViewItem searchViewItem;

    private FragmentPrematchBinding(ConstraintLayout rootView, CustomActionBar actionBar, EpoxyRecyclerView epoxyRecyclerView, FragmentContainerView fragmentContainer, SearchViewItem searchViewItem) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.epoxyRecyclerView = epoxyRecyclerView;
        this.fragmentContainer = fragmentContainer;
        this.searchViewItem = searchViewItem;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPrematchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPrematchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_prematch, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPrematchBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.epoxyRecyclerView;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyRecyclerView);
            if (epoxyRecyclerView != null) {
                i = R.id.fragmentContainer;
                FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, R.id.fragmentContainer);
                if (fragmentContainerView != null) {
                    i = R.id.searchViewItem;
                    SearchViewItem searchViewItem = (SearchViewItem) ViewBindings.findChildViewById(rootView, R.id.searchViewItem);
                    if (searchViewItem != null) {
                        return new FragmentPrematchBinding((ConstraintLayout) rootView, customActionBar, epoxyRecyclerView, fragmentContainerView, searchViewItem);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

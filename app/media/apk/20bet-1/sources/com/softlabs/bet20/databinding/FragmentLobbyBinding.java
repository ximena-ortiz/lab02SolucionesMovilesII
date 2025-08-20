package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
import com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItem;
import com.softlabs.bet20.architecture.features.stories.presentation.FullStoryContainerView;
/* loaded from: classes6.dex */
public final class FragmentLobbyBinding implements ViewBinding {
    public final EpoxyRecyclerView epoxyRecyclerView;
    public final OnlyVerticalSwipeRefreshLayout refreshLayout;
    private final RelativeLayout rootView;
    public final SearchViewItem searchViewItem;
    public final FullStoryContainerView viewStoriesContainer;

    private FragmentLobbyBinding(RelativeLayout rootView, EpoxyRecyclerView epoxyRecyclerView, OnlyVerticalSwipeRefreshLayout refreshLayout, SearchViewItem searchViewItem, FullStoryContainerView viewStoriesContainer) {
        this.rootView = rootView;
        this.epoxyRecyclerView = epoxyRecyclerView;
        this.refreshLayout = refreshLayout;
        this.searchViewItem = searchViewItem;
        this.viewStoriesContainer = viewStoriesContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLobbyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLobbyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_lobby, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLobbyBinding bind(View rootView) {
        int i = R.id.epoxy_recycler_view;
        EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxy_recycler_view);
        if (epoxyRecyclerView != null) {
            i = R.id.refreshLayout;
            OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = (OnlyVerticalSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, R.id.refreshLayout);
            if (onlyVerticalSwipeRefreshLayout != null) {
                i = R.id.searchViewItem;
                SearchViewItem searchViewItem = (SearchViewItem) ViewBindings.findChildViewById(rootView, R.id.searchViewItem);
                if (searchViewItem != null) {
                    i = R.id.viewStoriesContainer;
                    FullStoryContainerView fullStoryContainerView = (FullStoryContainerView) ViewBindings.findChildViewById(rootView, R.id.viewStoriesContainer);
                    if (fullStoryContainerView != null) {
                        return new FragmentLobbyBinding((RelativeLayout) rootView, epoxyRecyclerView, onlyVerticalSwipeRefreshLayout, searchViewItem, fullStoryContainerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

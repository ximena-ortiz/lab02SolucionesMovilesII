package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class TablayoutLobbyViewItemBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TabLayout tabLayout;

    private TablayoutLobbyViewItemBinding(FrameLayout rootView, TabLayout tabLayout) {
        this.rootView = rootView;
        this.tabLayout = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static TablayoutLobbyViewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static TablayoutLobbyViewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.tablayout_lobby_view_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static TablayoutLobbyViewItemBinding bind(View rootView) {
        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayout);
        if (tabLayout != null) {
            return new TablayoutLobbyViewItemBinding((FrameLayout) rootView, tabLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.tabLayout)));
    }
}

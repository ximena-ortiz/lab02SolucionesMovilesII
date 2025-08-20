package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentPrematchLeaguesBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final RecyclerView leaguesView;
    private final LinearLayout rootView;

    private FragmentPrematchLeaguesBinding(LinearLayout rootView, CustomActionBar actionBar, RecyclerView leaguesView) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.leaguesView = leaguesView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPrematchLeaguesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPrematchLeaguesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_prematch_leagues, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPrematchLeaguesBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.leaguesView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, R.id.leaguesView);
            if (recyclerView != null) {
                return new FragmentPrematchLeaguesBinding((LinearLayout) rootView, customActionBar, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
/* loaded from: classes6.dex */
public final class FragmentCasinoProvidersBinding implements ViewBinding {
    public final CasinoActionBar actionBar;
    public final EpoxyRecyclerView epoxyProviders;
    private final LinearLayout rootView;
    public final TabLayout tabLayout;

    private FragmentCasinoProvidersBinding(LinearLayout rootView, CasinoActionBar actionBar, EpoxyRecyclerView epoxyProviders, TabLayout tabLayout) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.epoxyProviders = epoxyProviders;
        this.tabLayout = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCasinoProvidersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCasinoProvidersBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_casino_providers, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentCasinoProvidersBinding bind(View rootView) {
        int i = R.id.actionBar;
        CasinoActionBar casinoActionBar = (CasinoActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (casinoActionBar != null) {
            i = R.id.epoxyProviders;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyProviders);
            if (epoxyRecyclerView != null) {
                i = R.id.tabLayout;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tabLayout);
                if (tabLayout != null) {
                    return new FragmentCasinoProvidersBinding((LinearLayout) rootView, casinoActionBar, epoxyRecyclerView, tabLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

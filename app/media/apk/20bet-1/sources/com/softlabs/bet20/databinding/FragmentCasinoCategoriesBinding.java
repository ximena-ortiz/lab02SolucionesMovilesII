package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
import com.softlabs.bet20.architecture.features.casino.presentation.views.FadeBackgroundView;
/* loaded from: classes6.dex */
public final class FragmentCasinoCategoriesBinding implements ViewBinding {
    public final CasinoActionBar actionBar;
    public final EpoxyRecyclerView epoxyCategories;
    public final FadeBackgroundView fadeBackgroundView;
    private final FrameLayout rootView;
    public final SearchProvidersModel searchProvidersModel;

    private FragmentCasinoCategoriesBinding(FrameLayout rootView, CasinoActionBar actionBar, EpoxyRecyclerView epoxyCategories, FadeBackgroundView fadeBackgroundView, SearchProvidersModel searchProvidersModel) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.epoxyCategories = epoxyCategories;
        this.fadeBackgroundView = fadeBackgroundView;
        this.searchProvidersModel = searchProvidersModel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCasinoCategoriesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCasinoCategoriesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_casino_categories, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentCasinoCategoriesBinding bind(View rootView) {
        int i = R.id.actionBar;
        CasinoActionBar casinoActionBar = (CasinoActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (casinoActionBar != null) {
            i = R.id.epoxyCategories;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyCategories);
            if (epoxyRecyclerView != null) {
                i = R.id.fadeBackgroundView;
                FadeBackgroundView fadeBackgroundView = (FadeBackgroundView) ViewBindings.findChildViewById(rootView, R.id.fadeBackgroundView);
                if (fadeBackgroundView != null) {
                    i = R.id.searchProvidersModel;
                    SearchProvidersModel searchProvidersModel = (SearchProvidersModel) ViewBindings.findChildViewById(rootView, R.id.searchProvidersModel);
                    if (searchProvidersModel != null) {
                        return new FragmentCasinoCategoriesBinding((FrameLayout) rootView, casinoActionBar, epoxyRecyclerView, fadeBackgroundView, searchProvidersModel);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
/* loaded from: classes6.dex */
public final class FragmentCasinoCategoryBinding implements ViewBinding {
    public final CasinoActionBar actionBar;
    public final EpoxyRecyclerView epoxyGames;
    private final LinearLayout rootView;
    public final SearchProvidersModel searchProvidersModel;

    private FragmentCasinoCategoryBinding(LinearLayout rootView, CasinoActionBar actionBar, EpoxyRecyclerView epoxyGames, SearchProvidersModel searchProvidersModel) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.epoxyGames = epoxyGames;
        this.searchProvidersModel = searchProvidersModel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCasinoCategoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCasinoCategoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_casino_category, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentCasinoCategoryBinding bind(View rootView) {
        int i = R.id.actionBar;
        CasinoActionBar casinoActionBar = (CasinoActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (casinoActionBar != null) {
            i = R.id.epoxyGames;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyGames);
            if (epoxyRecyclerView != null) {
                i = R.id.searchProvidersModel;
                SearchProvidersModel searchProvidersModel = (SearchProvidersModel) ViewBindings.findChildViewById(rootView, R.id.searchProvidersModel);
                if (searchProvidersModel != null) {
                    return new FragmentCasinoCategoryBinding((LinearLayout) rootView, casinoActionBar, epoxyRecyclerView, searchProvidersModel);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

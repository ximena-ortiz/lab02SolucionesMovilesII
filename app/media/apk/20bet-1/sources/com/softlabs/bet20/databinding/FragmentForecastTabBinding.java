package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentForecastTabBinding implements ViewBinding {
    public final EpoxyRecyclerView epoxyRecyclerView;
    public final ComposeView forecastButtonContainer;
    private final ConstraintLayout rootView;
    public final View shadow;

    private FragmentForecastTabBinding(ConstraintLayout rootView, EpoxyRecyclerView epoxyRecyclerView, ComposeView forecastButtonContainer, View shadow) {
        this.rootView = rootView;
        this.epoxyRecyclerView = epoxyRecyclerView;
        this.forecastButtonContainer = forecastButtonContainer;
        this.shadow = shadow;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentForecastTabBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentForecastTabBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_forecast_tab, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentForecastTabBinding bind(View rootView) {
        int i = R.id.epoxyRecyclerView;
        EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxyRecyclerView);
        if (epoxyRecyclerView != null) {
            i = R.id.forecastButtonContainer;
            ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(rootView, R.id.forecastButtonContainer);
            if (composeView != null) {
                i = R.id.shadow;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.shadow);
                if (findChildViewById != null) {
                    return new FragmentForecastTabBinding((ConstraintLayout) rootView, epoxyRecyclerView, composeView, findChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

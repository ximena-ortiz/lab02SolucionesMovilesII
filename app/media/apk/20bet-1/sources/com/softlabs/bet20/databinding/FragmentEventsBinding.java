package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentEventsBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final EpoxyRecyclerView eventList;
    private final LinearLayout rootView;

    private FragmentEventsBinding(LinearLayout rootView, CustomActionBar actionBar, EpoxyRecyclerView eventList) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.eventList = eventList;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentEventsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentEventsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_events, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentEventsBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.event_list;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.event_list);
            if (epoxyRecyclerView != null) {
                return new FragmentEventsBinding((LinearLayout) rootView, customActionBar, epoxyRecyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

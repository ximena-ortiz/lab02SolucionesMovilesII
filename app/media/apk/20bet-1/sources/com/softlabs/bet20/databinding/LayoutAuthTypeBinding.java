package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutAuthTypeBinding implements ViewBinding {
    public final CardView root;
    private final CardView rootView;
    public final TabLayout tabLayout;

    private LayoutAuthTypeBinding(CardView rootView, CardView root, TabLayout tabLayout) {
        this.rootView = rootView;
        this.root = root;
        this.tabLayout = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static LayoutAuthTypeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutAuthTypeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_auth_type, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutAuthTypeBinding bind(View rootView) {
        CardView cardView = (CardView) rootView;
        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, R.id.tab_layout);
        if (tabLayout != null) {
            return new LayoutAuthTypeBinding(cardView, cardView, tabLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.tab_layout)));
    }
}

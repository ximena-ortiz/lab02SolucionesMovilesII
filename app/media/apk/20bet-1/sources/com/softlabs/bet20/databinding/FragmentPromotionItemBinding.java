package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentPromotionItemBinding implements ViewBinding {
    public final EpoxyRecyclerView epoxy;
    private final ConstraintLayout rootView;

    private FragmentPromotionItemBinding(ConstraintLayout rootView, EpoxyRecyclerView epoxy) {
        this.rootView = rootView;
        this.epoxy = epoxy;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPromotionItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPromotionItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_promotion_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPromotionItemBinding bind(View rootView) {
        EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.epoxy);
        if (epoxyRecyclerView != null) {
            return new FragmentPromotionItemBinding((ConstraintLayout) rootView, epoxyRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.epoxy)));
    }
}

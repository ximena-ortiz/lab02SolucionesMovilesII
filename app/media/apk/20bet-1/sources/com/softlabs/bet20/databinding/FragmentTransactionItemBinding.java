package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentTransactionItemBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final EpoxyRecyclerView transactionRecycleView;

    private FragmentTransactionItemBinding(LinearLayout rootView, EpoxyRecyclerView transactionRecycleView) {
        this.rootView = rootView;
        this.transactionRecycleView = transactionRecycleView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTransactionItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTransactionItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_transaction_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentTransactionItemBinding bind(View rootView) {
        EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.transactionRecycleView);
        if (epoxyRecyclerView != null) {
            return new FragmentTransactionItemBinding((LinearLayout) rootView, epoxyRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.transactionRecycleView)));
    }
}

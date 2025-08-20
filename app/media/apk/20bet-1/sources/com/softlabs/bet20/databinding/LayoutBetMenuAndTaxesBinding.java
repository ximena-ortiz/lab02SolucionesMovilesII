package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutBetMenuAndTaxesBinding implements ViewBinding {
    public final ComposeView comboBoostView;
    public final LayoutBetMenuBinding menuBetLayout;
    private final LinearLayout rootView;
    public final LayoutTaxesBinding taxesLayout;

    private LayoutBetMenuAndTaxesBinding(LinearLayout rootView, ComposeView comboBoostView, LayoutBetMenuBinding menuBetLayout, LayoutTaxesBinding taxesLayout) {
        this.rootView = rootView;
        this.comboBoostView = comboBoostView;
        this.menuBetLayout = menuBetLayout;
        this.taxesLayout = taxesLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutBetMenuAndTaxesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutBetMenuAndTaxesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_bet_menu_and_taxes, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutBetMenuAndTaxesBinding bind(View rootView) {
        int i = R.id.comboBoostView;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(rootView, R.id.comboBoostView);
        if (composeView != null) {
            i = R.id.menuBetLayout;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.menuBetLayout);
            if (findChildViewById != null) {
                LayoutBetMenuBinding bind = LayoutBetMenuBinding.bind(findChildViewById);
                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.taxesLayout);
                if (findChildViewById2 != null) {
                    return new LayoutBetMenuAndTaxesBinding((LinearLayout) rootView, composeView, bind, LayoutTaxesBinding.bind(findChildViewById2));
                }
                i = R.id.taxesLayout;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

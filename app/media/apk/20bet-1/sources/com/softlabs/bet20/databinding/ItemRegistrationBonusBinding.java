package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemRegistrationBonusBinding implements ViewBinding {
    public final ComposeView regBonusView;
    private final ComposeView rootView;

    private ItemRegistrationBonusBinding(ComposeView rootView, ComposeView regBonusView) {
        this.rootView = rootView;
        this.regBonusView = regBonusView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ComposeView getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationBonusBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationBonusBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_bonus, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationBonusBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) rootView;
        return new ItemRegistrationBonusBinding(composeView, composeView);
    }
}

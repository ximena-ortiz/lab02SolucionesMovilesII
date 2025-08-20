package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
/* loaded from: classes6.dex */
public final class ItemActionFieldBinding implements ViewBinding {
    public final ActionFieldView actionField;
    private final ActionFieldView rootView;

    private ItemActionFieldBinding(ActionFieldView rootView, ActionFieldView actionField) {
        this.rootView = rootView;
        this.actionField = actionField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ActionFieldView getRoot() {
        return this.rootView;
    }

    public static ItemActionFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemActionFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_action_field, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemActionFieldBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ActionFieldView actionFieldView = (ActionFieldView) rootView;
        return new ItemActionFieldBinding(actionFieldView, actionFieldView);
    }
}

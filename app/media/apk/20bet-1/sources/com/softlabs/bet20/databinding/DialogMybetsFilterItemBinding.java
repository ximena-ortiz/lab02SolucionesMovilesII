package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class DialogMybetsFilterItemBinding implements ViewBinding {
    public final TextView higherTextView;
    public final RadioButton radioButton;
    public final RelativeLayout radioRoot;
    private final RelativeLayout rootView;

    private DialogMybetsFilterItemBinding(RelativeLayout rootView, TextView higherTextView, RadioButton radioButton, RelativeLayout radioRoot) {
        this.rootView = rootView;
        this.higherTextView = higherTextView;
        this.radioButton = radioButton;
        this.radioRoot = radioRoot;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DialogMybetsFilterItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogMybetsFilterItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_mybets_filter_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogMybetsFilterItemBinding bind(View rootView) {
        int i = R.id.higherTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.higherTextView);
        if (textView != null) {
            i = R.id.radioButton;
            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, R.id.radioButton);
            if (radioButton != null) {
                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                return new DialogMybetsFilterItemBinding(relativeLayout, textView, radioButton, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

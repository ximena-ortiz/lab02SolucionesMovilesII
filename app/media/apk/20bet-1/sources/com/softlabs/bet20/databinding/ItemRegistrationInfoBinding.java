package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemRegistrationInfoBinding implements ViewBinding {
    public final FrameLayout buttonPrivatePolicy;
    public final FrameLayout buttonTermsCondition;
    public final TextView registrationInfo;
    private final ConstraintLayout rootView;
    public final TextView textViewPolicy;
    public final TextView textViewTerms;

    private ItemRegistrationInfoBinding(ConstraintLayout rootView, FrameLayout buttonPrivatePolicy, FrameLayout buttonTermsCondition, TextView registrationInfo, TextView textViewPolicy, TextView textViewTerms) {
        this.rootView = rootView;
        this.buttonPrivatePolicy = buttonPrivatePolicy;
        this.buttonTermsCondition = buttonTermsCondition;
        this.registrationInfo = registrationInfo;
        this.textViewPolicy = textViewPolicy;
        this.textViewTerms = textViewTerms;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationInfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationInfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_info, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationInfoBinding bind(View rootView) {
        int i = R.id.buttonPrivatePolicy;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.buttonPrivatePolicy);
        if (frameLayout != null) {
            i = R.id.buttonTermsCondition;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.buttonTermsCondition);
            if (frameLayout2 != null) {
                i = R.id.registrationInfo;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.registrationInfo);
                if (textView != null) {
                    i = R.id.textViewPolicy;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewPolicy);
                    if (textView2 != null) {
                        i = R.id.textViewTerms;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewTerms);
                        if (textView3 != null) {
                            return new ItemRegistrationInfoBinding((ConstraintLayout) rootView, frameLayout, frameLayout2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutPhoneFieldBinding implements ViewBinding {
    public final TextView phone;
    public final TextView phoneCode;
    public final TextView phoneCodeLabel;
    public final ImageView phoneFlag;
    public final TextView phoneLabel;
    private final LinearLayout rootView;

    private LayoutPhoneFieldBinding(LinearLayout rootView, TextView phone, TextView phoneCode, TextView phoneCodeLabel, ImageView phoneFlag, TextView phoneLabel) {
        this.rootView = rootView;
        this.phone = phone;
        this.phoneCode = phoneCode;
        this.phoneCodeLabel = phoneCodeLabel;
        this.phoneFlag = phoneFlag;
        this.phoneLabel = phoneLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutPhoneFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutPhoneFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_phone_field, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutPhoneFieldBinding bind(View rootView) {
        int i = R.id.phone;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.phone);
        if (textView != null) {
            i = R.id.phoneCode;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.phoneCode);
            if (textView2 != null) {
                i = R.id.phoneCodeLabel;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.phoneCodeLabel);
                if (textView3 != null) {
                    i = R.id.phoneFlag;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.phoneFlag);
                    if (imageView != null) {
                        i = R.id.phoneLabel;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.phoneLabel);
                        if (textView4 != null) {
                            return new LayoutPhoneFieldBinding((LinearLayout) rootView, textView, textView2, textView3, imageView, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

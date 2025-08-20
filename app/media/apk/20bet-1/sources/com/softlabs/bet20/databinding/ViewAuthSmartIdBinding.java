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
public final class ViewAuthSmartIdBinding implements ViewBinding {
    public final ImageView authIconSmartId;
    private final LinearLayout rootView;
    public final TextView textViewEparaksts;

    private ViewAuthSmartIdBinding(LinearLayout rootView, ImageView authIconSmartId, TextView textViewEparaksts) {
        this.rootView = rootView;
        this.authIconSmartId = authIconSmartId;
        this.textViewEparaksts = textViewEparaksts;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewAuthSmartIdBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewAuthSmartIdBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_auth_smart_id, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewAuthSmartIdBinding bind(View rootView) {
        int i = R.id.authIconSmartId;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.authIconSmartId);
        if (imageView != null) {
            i = R.id.textViewEparaksts;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewEparaksts);
            if (textView != null) {
                return new ViewAuthSmartIdBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

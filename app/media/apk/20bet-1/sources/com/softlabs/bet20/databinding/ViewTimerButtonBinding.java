package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewTimerButtonBinding implements ViewBinding {
    public final ImageView imageViewSend;
    public final FrameLayout resendButton;
    private final FrameLayout rootView;
    public final TextView waitingTextView;

    private ViewTimerButtonBinding(FrameLayout rootView, ImageView imageViewSend, FrameLayout resendButton, TextView waitingTextView) {
        this.rootView = rootView;
        this.imageViewSend = imageViewSend;
        this.resendButton = resendButton;
        this.waitingTextView = waitingTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewTimerButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewTimerButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_timer_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewTimerButtonBinding bind(View rootView) {
        int i = R.id.imageViewSend;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageViewSend);
        if (imageView != null) {
            FrameLayout frameLayout = (FrameLayout) rootView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.waitingTextView);
            if (textView != null) {
                return new ViewTimerButtonBinding(frameLayout, imageView, frameLayout, textView);
            }
            i = R.id.waitingTextView;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

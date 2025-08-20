package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.TimerButton;
/* loaded from: classes6.dex */
public final class ItemRegistrationPhoneBinding implements ViewBinding {
    public final FrameLayout imageViewPhoneHolder;
    public final TextView phoneCode;
    public final TextView phoneCodeLabel;
    public final ImageView phoneFlag;
    public final FrameLayout phoneFlagAction;
    public final ConstraintLayout phoneFlagHolder;
    public final LinearLayout phoneHolder;
    public final ViewInputFieldBinding phoneView;
    private final LinearLayout rootView;
    public final TimerButton sendButton;
    public final ViewInputFieldBinding smsView;

    private ItemRegistrationPhoneBinding(LinearLayout rootView, FrameLayout imageViewPhoneHolder, TextView phoneCode, TextView phoneCodeLabel, ImageView phoneFlag, FrameLayout phoneFlagAction, ConstraintLayout phoneFlagHolder, LinearLayout phoneHolder, ViewInputFieldBinding phoneView, TimerButton sendButton, ViewInputFieldBinding smsView) {
        this.rootView = rootView;
        this.imageViewPhoneHolder = imageViewPhoneHolder;
        this.phoneCode = phoneCode;
        this.phoneCodeLabel = phoneCodeLabel;
        this.phoneFlag = phoneFlag;
        this.phoneFlagAction = phoneFlagAction;
        this.phoneFlagHolder = phoneFlagHolder;
        this.phoneHolder = phoneHolder;
        this.phoneView = phoneView;
        this.sendButton = sendButton;
        this.smsView = smsView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationPhoneBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationPhoneBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_phone, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationPhoneBinding bind(View rootView) {
        int i = R.id.imageViewPhoneHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageViewPhoneHolder);
        if (frameLayout != null) {
            i = R.id.phoneCode;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.phoneCode);
            if (textView != null) {
                i = R.id.phoneCodeLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.phoneCodeLabel);
                if (textView2 != null) {
                    i = R.id.phoneFlag;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.phoneFlag);
                    if (imageView != null) {
                        i = R.id.phoneFlagAction;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.phoneFlagAction);
                        if (frameLayout2 != null) {
                            i = R.id.phoneFlagHolder;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.phoneFlagHolder);
                            if (constraintLayout != null) {
                                LinearLayout linearLayout = (LinearLayout) rootView;
                                i = R.id.phoneView;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.phoneView);
                                if (findChildViewById != null) {
                                    ViewInputFieldBinding bind = ViewInputFieldBinding.bind(findChildViewById);
                                    i = R.id.sendButton;
                                    TimerButton timerButton = (TimerButton) ViewBindings.findChildViewById(rootView, R.id.sendButton);
                                    if (timerButton != null) {
                                        i = R.id.smsView;
                                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.smsView);
                                        if (findChildViewById2 != null) {
                                            return new ItemRegistrationPhoneBinding(linearLayout, frameLayout, textView, textView2, imageView, frameLayout2, constraintLayout, linearLayout, bind, timerButton, ViewInputFieldBinding.bind(findChildViewById2));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

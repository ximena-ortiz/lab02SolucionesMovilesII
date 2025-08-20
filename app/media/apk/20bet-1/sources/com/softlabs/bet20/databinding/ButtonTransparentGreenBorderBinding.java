package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ButtonTransparentGreenBorderBinding implements ViewBinding {
    public final AppCompatButton requestToChangeDataButton;
    private final AppCompatButton rootView;

    private ButtonTransparentGreenBorderBinding(AppCompatButton rootView, AppCompatButton requestToChangeDataButton) {
        this.rootView = rootView;
        this.requestToChangeDataButton = requestToChangeDataButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public AppCompatButton getRoot() {
        return this.rootView;
    }

    public static ButtonTransparentGreenBorderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ButtonTransparentGreenBorderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.button_transparent_green_border, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ButtonTransparentGreenBorderBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        AppCompatButton appCompatButton = (AppCompatButton) rootView;
        return new ButtonTransparentGreenBorderBinding(appCompatButton, appCompatButton);
    }
}

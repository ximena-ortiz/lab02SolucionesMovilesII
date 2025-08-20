package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewSportIconsBinding implements ViewBinding {
    public final TextView otherOutcomesCount;
    private final RelativeLayout rootView;
    public final ImageView sportIcon0;
    public final ImageView sportIcon1;
    public final ImageView sportIcon2;
    public final ImageView sportIcon3;
    public final ImageView sportIcon4;
    public final ImageView sportIcon5;

    private ViewSportIconsBinding(RelativeLayout rootView, TextView otherOutcomesCount, ImageView sportIcon0, ImageView sportIcon1, ImageView sportIcon2, ImageView sportIcon3, ImageView sportIcon4, ImageView sportIcon5) {
        this.rootView = rootView;
        this.otherOutcomesCount = otherOutcomesCount;
        this.sportIcon0 = sportIcon0;
        this.sportIcon1 = sportIcon1;
        this.sportIcon2 = sportIcon2;
        this.sportIcon3 = sportIcon3;
        this.sportIcon4 = sportIcon4;
        this.sportIcon5 = sportIcon5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewSportIconsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSportIconsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_sport_icons, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSportIconsBinding bind(View rootView) {
        int i = R.id.otherOutcomesCount;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.otherOutcomesCount);
        if (textView != null) {
            i = R.id.sportIcon0;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon0);
            if (imageView != null) {
                i = R.id.sportIcon1;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon1);
                if (imageView2 != null) {
                    i = R.id.sportIcon2;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon2);
                    if (imageView3 != null) {
                        i = R.id.sportIcon3;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon3);
                        if (imageView4 != null) {
                            i = R.id.sportIcon4;
                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon4);
                            if (imageView5 != null) {
                                i = R.id.sportIcon5;
                                ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon5);
                                if (imageView6 != null) {
                                    return new ViewSportIconsBinding((RelativeLayout) rootView, textView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6);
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

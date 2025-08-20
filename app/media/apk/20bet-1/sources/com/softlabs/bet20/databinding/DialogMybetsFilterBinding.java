package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class DialogMybetsFilterBinding implements ViewBinding {
    public final DialogMybetsFilterItemBinding itemAll;
    public final DialogMybetsFilterItemBinding itemCashouted;
    public final DialogMybetsFilterItemBinding itemLost;
    public final DialogMybetsFilterItemBinding itemPending;
    public final DialogMybetsFilterItemBinding itemReturned;
    public final DialogMybetsFilterItemBinding itemWon;
    public final Button noButton;
    private final LinearLayout rootView;
    public final GreenButtonView yesButton;

    private DialogMybetsFilterBinding(LinearLayout rootView, DialogMybetsFilterItemBinding itemAll, DialogMybetsFilterItemBinding itemCashouted, DialogMybetsFilterItemBinding itemLost, DialogMybetsFilterItemBinding itemPending, DialogMybetsFilterItemBinding itemReturned, DialogMybetsFilterItemBinding itemWon, Button noButton, GreenButtonView yesButton) {
        this.rootView = rootView;
        this.itemAll = itemAll;
        this.itemCashouted = itemCashouted;
        this.itemLost = itemLost;
        this.itemPending = itemPending;
        this.itemReturned = itemReturned;
        this.itemWon = itemWon;
        this.noButton = noButton;
        this.yesButton = yesButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogMybetsFilterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogMybetsFilterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_mybets_filter, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogMybetsFilterBinding bind(View rootView) {
        int i = R.id.itemAll;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.itemAll);
        if (findChildViewById != null) {
            DialogMybetsFilterItemBinding bind = DialogMybetsFilterItemBinding.bind(findChildViewById);
            i = R.id.itemCashouted;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.itemCashouted);
            if (findChildViewById2 != null) {
                DialogMybetsFilterItemBinding bind2 = DialogMybetsFilterItemBinding.bind(findChildViewById2);
                i = R.id.itemLost;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.itemLost);
                if (findChildViewById3 != null) {
                    DialogMybetsFilterItemBinding bind3 = DialogMybetsFilterItemBinding.bind(findChildViewById3);
                    i = R.id.itemPending;
                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.itemPending);
                    if (findChildViewById4 != null) {
                        DialogMybetsFilterItemBinding bind4 = DialogMybetsFilterItemBinding.bind(findChildViewById4);
                        i = R.id.itemReturned;
                        View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.itemReturned);
                        if (findChildViewById5 != null) {
                            DialogMybetsFilterItemBinding bind5 = DialogMybetsFilterItemBinding.bind(findChildViewById5);
                            i = R.id.itemWon;
                            View findChildViewById6 = ViewBindings.findChildViewById(rootView, R.id.itemWon);
                            if (findChildViewById6 != null) {
                                DialogMybetsFilterItemBinding bind6 = DialogMybetsFilterItemBinding.bind(findChildViewById6);
                                i = R.id.noButton;
                                Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.noButton);
                                if (button != null) {
                                    i = R.id.yesButton;
                                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.yesButton);
                                    if (greenButtonView != null) {
                                        return new DialogMybetsFilterBinding((LinearLayout) rootView, bind, bind2, bind3, bind4, bind5, bind6, button, greenButtonView);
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

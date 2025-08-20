package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemPromotionBinding implements ViewBinding {
    public final ImageView bgImage;
    public final TextView descriptionPromotion;
    public final Group groupPromocode;
    public final Guideline guideline;
    public final TextView promocode;
    public final AppCompatButton promocodeButton;
    public final View promocodeContainer;
    public final TextView promocodeTitle;
    public final TextView promotionType;
    private final CardView rootView;
    public final View spacer;
    public final TextView titlePromotion;

    private ItemPromotionBinding(CardView rootView, ImageView bgImage, TextView descriptionPromotion, Group groupPromocode, Guideline guideline, TextView promocode, AppCompatButton promocodeButton, View promocodeContainer, TextView promocodeTitle, TextView promotionType, View spacer, TextView titlePromotion) {
        this.rootView = rootView;
        this.bgImage = bgImage;
        this.descriptionPromotion = descriptionPromotion;
        this.groupPromocode = groupPromocode;
        this.guideline = guideline;
        this.promocode = promocode;
        this.promocodeButton = promocodeButton;
        this.promocodeContainer = promocodeContainer;
        this.promocodeTitle = promocodeTitle;
        this.promotionType = promotionType;
        this.spacer = spacer;
        this.titlePromotion = titlePromotion;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemPromotionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemPromotionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_promotion, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemPromotionBinding bind(View rootView) {
        int i = R.id.bgImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.bgImage);
        if (imageView != null) {
            i = R.id.descriptionPromotion;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionPromotion);
            if (textView != null) {
                i = R.id.groupPromocode;
                Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.groupPromocode);
                if (group != null) {
                    i = R.id.guideline;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.guideline);
                    if (guideline != null) {
                        i = R.id.promocode;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.promocode);
                        if (textView2 != null) {
                            i = R.id.promocodeButton;
                            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.promocodeButton);
                            if (appCompatButton != null) {
                                i = R.id.promocodeContainer;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.promocodeContainer);
                                if (findChildViewById != null) {
                                    i = R.id.promocodeTitle;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.promocodeTitle);
                                    if (textView3 != null) {
                                        i = R.id.promotionType;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.promotionType);
                                        if (textView4 != null) {
                                            i = R.id.spacer;
                                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                            if (findChildViewById2 != null) {
                                                i = R.id.titlePromotion;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titlePromotion);
                                                if (textView5 != null) {
                                                    return new ItemPromotionBinding((CardView) rootView, imageView, textView, group, guideline, textView2, appCompatButton, findChildViewById, textView3, textView4, findChildViewById2, textView5);
                                                }
                                            }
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

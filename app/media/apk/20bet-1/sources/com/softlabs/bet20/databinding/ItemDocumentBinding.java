package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemDocumentBinding implements ViewBinding {
    public final CardView container;
    public final TextView extensionFile;
    public final AppCompatImageView icQuestionCircle;
    public final AppCompatImageView icRefreshArrow;
    public final AppCompatImageView icRemoveCircle;
    public final AppCompatImageView icTrash;
    public final LinearLayout iconContainer;
    public final View overlay;
    private final ConstraintLayout rootView;
    public final View spacer;
    public final TextView status;
    public final Flow textFlow;
    public final TextView titleDocument;
    public final TextView updateDateView;
    public final View viewGradient;
    public final FrameLayout viewGradientHider;
    public final FrameLayout viewGradientHolder;

    private ItemDocumentBinding(ConstraintLayout rootView, CardView container, TextView extensionFile, AppCompatImageView icQuestionCircle, AppCompatImageView icRefreshArrow, AppCompatImageView icRemoveCircle, AppCompatImageView icTrash, LinearLayout iconContainer, View overlay, View spacer, TextView status, Flow textFlow, TextView titleDocument, TextView updateDateView, View viewGradient, FrameLayout viewGradientHider, FrameLayout viewGradientHolder) {
        this.rootView = rootView;
        this.container = container;
        this.extensionFile = extensionFile;
        this.icQuestionCircle = icQuestionCircle;
        this.icRefreshArrow = icRefreshArrow;
        this.icRemoveCircle = icRemoveCircle;
        this.icTrash = icTrash;
        this.iconContainer = iconContainer;
        this.overlay = overlay;
        this.spacer = spacer;
        this.status = status;
        this.textFlow = textFlow;
        this.titleDocument = titleDocument;
        this.updateDateView = updateDateView;
        this.viewGradient = viewGradient;
        this.viewGradientHider = viewGradientHider;
        this.viewGradientHolder = viewGradientHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemDocumentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemDocumentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_document, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemDocumentBinding bind(View rootView) {
        int i = R.id.container;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.container);
        if (cardView != null) {
            i = R.id.extensionFile;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.extensionFile);
            if (textView != null) {
                i = R.id.icQuestionCircle;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.icQuestionCircle);
                if (appCompatImageView != null) {
                    i = R.id.icRefreshArrow;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.icRefreshArrow);
                    if (appCompatImageView2 != null) {
                        i = R.id.icRemoveCircle;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.icRemoveCircle);
                        if (appCompatImageView3 != null) {
                            i = R.id.icTrash;
                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.icTrash);
                            if (appCompatImageView4 != null) {
                                i = R.id.iconContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.iconContainer);
                                if (linearLayout != null) {
                                    i = R.id.overlay;
                                    View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.overlay);
                                    if (findChildViewById != null) {
                                        i = R.id.spacer;
                                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                        if (findChildViewById2 != null) {
                                            i = R.id.status;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.status);
                                            if (textView2 != null) {
                                                i = R.id.textFlow;
                                                Flow flow = (Flow) ViewBindings.findChildViewById(rootView, R.id.textFlow);
                                                if (flow != null) {
                                                    i = R.id.titleDocument;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleDocument);
                                                    if (textView3 != null) {
                                                        i = R.id.updateDateView;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.updateDateView);
                                                        if (textView4 != null) {
                                                            i = R.id.viewGradient;
                                                            View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                                            if (findChildViewById3 != null) {
                                                                i = R.id.viewGradientHider;
                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHider);
                                                                if (frameLayout != null) {
                                                                    i = R.id.viewGradientHolder;
                                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.viewGradientHolder);
                                                                    if (frameLayout2 != null) {
                                                                        return new ItemDocumentBinding((ConstraintLayout) rootView, cardView, textView, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, linearLayout, findChildViewById, findChildViewById2, textView2, flow, textView3, textView4, findChildViewById3, frameLayout, frameLayout2);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

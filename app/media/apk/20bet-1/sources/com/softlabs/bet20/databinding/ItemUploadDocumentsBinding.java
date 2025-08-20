package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemUploadDocumentsBinding implements ViewBinding {
    public final AppCompatButton chooseFile;
    public final View line;
    private final ConstraintLayout rootView;
    public final View spacer;
    public final TextView subtitleUpload;
    public final TextView titleUpload;
    public final CardView uploadContainer;

    private ItemUploadDocumentsBinding(ConstraintLayout rootView, AppCompatButton chooseFile, View line, View spacer, TextView subtitleUpload, TextView titleUpload, CardView uploadContainer) {
        this.rootView = rootView;
        this.chooseFile = chooseFile;
        this.line = line;
        this.spacer = spacer;
        this.subtitleUpload = subtitleUpload;
        this.titleUpload = titleUpload;
        this.uploadContainer = uploadContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemUploadDocumentsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemUploadDocumentsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_upload_documents, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemUploadDocumentsBinding bind(View rootView) {
        int i = R.id.chooseFile;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.chooseFile);
        if (appCompatButton != null) {
            i = R.id.line;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.line);
            if (findChildViewById != null) {
                i = R.id.spacer;
                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer);
                if (findChildViewById2 != null) {
                    i = R.id.subtitleUpload;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitleUpload);
                    if (textView != null) {
                        i = R.id.titleUpload;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleUpload);
                        if (textView2 != null) {
                            i = R.id.uploadContainer;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.uploadContainer);
                            if (cardView != null) {
                                return new ItemUploadDocumentsBinding((ConstraintLayout) rootView, appCompatButton, findChildViewById, findChildViewById2, textView, textView2, cardView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

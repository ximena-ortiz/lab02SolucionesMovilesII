package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.FieldModel;
/* loaded from: classes6.dex */
public final class FragmentMigrationBinding implements ViewBinding {
    public final ComposeView dialogHolder;
    public final FieldModel documentField;
    public final FieldModel emailField;
    public final GreenButtonView nextButton;
    public final AppCompatButton notNowButton;
    public final FieldModel residenceField;
    private final ConstraintLayout rootView;
    public final Guideline statusBarLine;
    public final FieldModel typeField;

    private FragmentMigrationBinding(ConstraintLayout rootView, ComposeView dialogHolder, FieldModel documentField, FieldModel emailField, GreenButtonView nextButton, AppCompatButton notNowButton, FieldModel residenceField, Guideline statusBarLine, FieldModel typeField) {
        this.rootView = rootView;
        this.dialogHolder = dialogHolder;
        this.documentField = documentField;
        this.emailField = emailField;
        this.nextButton = nextButton;
        this.notNowButton = notNowButton;
        this.residenceField = residenceField;
        this.statusBarLine = statusBarLine;
        this.typeField = typeField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentMigrationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentMigrationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_migration, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentMigrationBinding bind(View rootView) {
        int i = R.id.dialogHolder;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(rootView, R.id.dialogHolder);
        if (composeView != null) {
            i = R.id.documentField;
            FieldModel fieldModel = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.documentField);
            if (fieldModel != null) {
                i = R.id.emailField;
                FieldModel fieldModel2 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.emailField);
                if (fieldModel2 != null) {
                    i = R.id.nextButton;
                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.nextButton);
                    if (greenButtonView != null) {
                        i = R.id.notNowButton;
                        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.notNowButton);
                        if (appCompatButton != null) {
                            i = R.id.residenceField;
                            FieldModel fieldModel3 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.residenceField);
                            if (fieldModel3 != null) {
                                i = R.id.statusBarLine;
                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                                if (guideline != null) {
                                    i = R.id.typeField;
                                    FieldModel fieldModel4 = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.typeField);
                                    if (fieldModel4 != null) {
                                        return new FragmentMigrationBinding((ConstraintLayout) rootView, composeView, fieldModel, fieldModel2, greenButtonView, appCompatButton, fieldModel3, guideline, fieldModel4);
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

package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelKt;
import com.softlabs.bet20.databinding.ItemRegistrationInfoBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationInfoModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/RegistrationInfoModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemRegistrationInfoBinding;", "buttonPrivatePolicy", "Landroid/widget/FrameLayout;", "getButtonPrivatePolicy", "()Landroid/widget/FrameLayout;", "buttonTermsCondition", "getButtonTermsCondition", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationInfoModel extends ConstraintLayout {
    public static final int $stable = 8;
    private final ItemRegistrationInfoBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationInfoModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        EpoxyEventModelKt.inflateSelf(this, R.layout.item_registration_info);
        ItemRegistrationInfoBinding bind = ItemRegistrationInfoBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationInfoModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        EpoxyEventModelKt.inflateSelf(this, R.layout.item_registration_info);
        ItemRegistrationInfoBinding bind = ItemRegistrationInfoBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    public final FrameLayout getButtonPrivatePolicy() {
        FrameLayout buttonPrivatePolicy = this.binding.buttonPrivatePolicy;
        Intrinsics.checkNotNullExpressionValue(buttonPrivatePolicy, "buttonPrivatePolicy");
        return buttonPrivatePolicy;
    }

    public final FrameLayout getButtonTermsCondition() {
        FrameLayout buttonTermsCondition = this.binding.buttonTermsCondition;
        Intrinsics.checkNotNullExpressionValue(buttonTermsCondition, "buttonTermsCondition");
        return buttonTermsCondition;
    }
}

package com.softlabs.bet20.architecture.features.personalDetails.epoxy;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.LayoutDetailsFieldBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DetailsFieldModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\f\u0010\b\u001a\u00020\t*\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/personalDetails/epoxy/DetailsFieldModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/LayoutDetailsFieldBinding;", "labelResId", "", "fieldContent", "", "(ILjava/lang/String;)V", "bind", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DetailsFieldModel extends ViewBindingKotlinModel<LayoutDetailsFieldBinding> {
    public static final int $stable = 0;
    private final String fieldContent;
    private final int labelResId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailsFieldModel(int i, String fieldContent) {
        super(R.layout.layout_details_field);
        Intrinsics.checkNotNullParameter(fieldContent, "fieldContent");
        this.labelResId = i;
        this.fieldContent = fieldContent;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(LayoutDetailsFieldBinding layoutDetailsFieldBinding) {
        Intrinsics.checkNotNullParameter(layoutDetailsFieldBinding, "<this>");
        layoutDetailsFieldBinding.label.setText(this.labelResId);
        layoutDetailsFieldBinding.value.setText(this.fieldContent);
    }
}

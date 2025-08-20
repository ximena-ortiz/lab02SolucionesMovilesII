package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemActionFieldBinding;
import com.softlabs.network.model.response.casino.CasinoCategory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CategoriesModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\u0010\nJ\f\u0010\u000f\u001a\u00020\t*\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/CategoriesModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemActionFieldBinding;", "category", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "onClicked", "Lkotlin/Function2;", "", "", "", "(Lcom/softlabs/network/model/response/casino/CasinoCategory;Lkotlin/jvm/functions/Function2;)V", "getCategory", "()Lcom/softlabs/network/model/response/casino/CasinoCategory;", "getOnClicked", "()Lkotlin/jvm/functions/Function2;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CategoriesModel extends ViewBindingKotlinModel<ItemActionFieldBinding> {
    public static final int $stable = 8;
    private final CasinoCategory category;
    private final Function2<String, Long, Unit> onClicked;

    public final CasinoCategory getCategory() {
        return this.category;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoriesModel(CasinoCategory category, Function2<? super String, ? super Long, Unit> onClicked) {
        super(R.layout.item_action_field);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.category = category;
        this.onClicked = onClicked;
    }

    public final Function2<String, Long, Unit> getOnClicked() {
        return this.onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemActionFieldBinding itemActionFieldBinding) {
        Intrinsics.checkNotNullParameter(itemActionFieldBinding, "<this>");
        ActionFieldView actionField = itemActionFieldBinding.actionField;
        Intrinsics.checkNotNullExpressionValue(actionField, "actionField");
        ActionFieldView.setUp$default(actionField, null, null, this.category.getName(), new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.CategoriesModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CategoriesModel.bind$lambda$0(CategoriesModel.this, view);
            }
        }, 3, null);
        itemActionFieldBinding.actionField.updateGrayIndicator(String.valueOf(this.category.getGameCount()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(CategoriesModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<String, Long, Unit> function2 = this$0.onClicked;
        String name = this$0.category.getName();
        Long id = this$0.category.getId();
        function2.invoke(name, Long.valueOf(id != null ? id.longValue() : 0L));
    }
}

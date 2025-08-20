package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.content.Context;
import android.view.View;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ViewCasinoChipGroupBinding;
import com.softlabs.network.model.response.casino.CasinoCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChipGroupModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BF\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012)\u0010\b\u001a%\u0012\u0004\u0012\u00020\u0007\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\u0010\u000fJ\f\u0010\u0016\u001a\u00020\u000e*\u00020\u0002H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R4\u0010\b\u001a%\u0012\u0004\u0012\u00020\u0007\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/ChipGroupModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ViewCasinoChipGroupBinding;", "context", "Landroid/content/Context;", "categories", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "onClicked", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "devId", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "getCategories", "()Ljava/util/List;", "getContext", "()Landroid/content/Context;", "getOnClicked", "()Lkotlin/jvm/functions/Function2;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChipGroupModel extends ViewBindingKotlinModel<ViewCasinoChipGroupBinding> {
    public static final int $stable = 8;
    private final List<CasinoCategory> categories;
    private final Context context;
    private final Function2<CasinoCategory, String, Unit> onClicked;

    public final Context getContext() {
        return this.context;
    }

    public final List<CasinoCategory> getCategories() {
        return this.categories;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChipGroupModel(Context context, List<CasinoCategory> categories, Function2<? super CasinoCategory, ? super String, Unit> onClicked) {
        super(R.layout.view_casino_chip_group);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.context = context;
        this.categories = categories;
        this.onClicked = onClicked;
    }

    public final Function2<CasinoCategory, String, Unit> getOnClicked() {
        return this.onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ViewCasinoChipGroupBinding viewCasinoChipGroupBinding) {
        Intrinsics.checkNotNullParameter(viewCasinoChipGroupBinding, "<this>");
        viewCasinoChipGroupBinding.chipGroup.removeAllViews();
        for (final CasinoCategory casinoCategory : this.categories) {
            Chip chip = new Chip(this.context);
            ChipDrawable createFromAttributes = ChipDrawable.createFromAttributes(this.context, null, 0, R.style.CasinoChip);
            Intrinsics.checkNotNullExpressionValue(createFromAttributes, "createFromAttributes(...)");
            chip.setTextAppearanceResource(R.style.CasinoChipText);
            chip.setChipDrawable(createFromAttributes);
            chip.setText(casinoCategory.getName());
            chip.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.ChipGroupModel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChipGroupModel.bind$lambda$1$lambda$0(ChipGroupModel.this, casinoCategory, view);
                }
            });
            viewCasinoChipGroupBinding.chipGroup.addView(chip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1$lambda$0(ChipGroupModel this$0, CasinoCategory category, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(category, "$category");
        this$0.onClicked.invoke(category, null);
    }
}

package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import com.softlabs.bet20.databinding.ItemPrematchSecondaryFilterBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchFilterSecondaryItemEpoxyModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/PreMatchFilterSecondaryItemEpoxyModel;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemPrematchSecondaryFilterBinding;", "setClickListener", "", "action", "Lkotlin/Function0;", "setIsEnable", "isEnable", "", "setIsSelected", "isSelected", "setText", "nameData", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFilterSecondaryItemEpoxyModel extends FrameLayout {
    public static final int $stable = 8;
    private final ItemPrematchSecondaryFilterBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreMatchFilterSecondaryItemEpoxyModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_prematch_secondary_filter);
        ItemPrematchSecondaryFilterBinding bind = ItemPrematchSecondaryFilterBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreMatchFilterSecondaryItemEpoxyModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_prematch_secondary_filter);
        ItemPrematchSecondaryFilterBinding bind = ItemPrematchSecondaryFilterBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    public final void setText(PreMatchFilterNameData nameData) {
        Intrinsics.checkNotNullParameter(nameData, "nameData");
        if (nameData.getResId() != null) {
            this.binding.filterNameText.setText(nameData.getResId().intValue());
        } else if (nameData.getCalendarKey() != null) {
            this.binding.filterNameText.setText(nameData.getCalendarKey());
        }
        TextView fireText = this.binding.fireText;
        Intrinsics.checkNotNullExpressionValue(fireText, "fireText");
        fireText.setVisibility(nameData.getShowFire() ? 0 : 8);
    }

    public final void setIsSelected(boolean z) {
        if (z) {
            this.binding.holder.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_item_prematch_secondary_filter_selected));
        } else {
            this.binding.holder.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_item_prematch_secondary_filter));
        }
    }

    public final void setClickListener(final Function0<Unit> function0) {
        this.binding.holder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreMatchFilterSecondaryItemEpoxyModel.setClickListener$lambda$0(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickListener$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setIsEnable(boolean z) {
        if (z) {
            this.binding.getRoot().setAlpha(1.0f);
        } else {
            this.binding.getRoot().setAlpha(0.5f);
        }
    }
}

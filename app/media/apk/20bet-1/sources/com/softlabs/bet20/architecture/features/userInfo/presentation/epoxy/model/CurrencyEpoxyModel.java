package com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ItemCurrencyBinding;
import io.sentry.Session;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CurrencyEpoxyModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/epoxy/model/CurrencyEpoxyModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemCurrencyBinding;", "setCurrencyData", "", "currencyItem", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/epoxy/model/CurrencyData;", "showSpacer", FirebaseAnalytics.Param.INDEX, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrencyEpoxyModel extends ConstraintLayout {
    public static final int $stable = 8;
    private final ItemCurrencyBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrencyEpoxyModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_currency);
        ItemCurrencyBinding bind = ItemCurrencyBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrencyEpoxyModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_currency);
        ItemCurrencyBinding bind = ItemCurrencyBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public final void setCurrencyData(final CurrencyData currencyItem) {
        Intrinsics.checkNotNullParameter(currencyItem, "currencyItem");
        showSpacer(currencyItem.getIndex());
        String substring = currencyItem.getCurrency().getCode().substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = substring.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.binding.currencyImage.setClipToOutline(true);
        if (Intrinsics.areEqual(currencyItem.getCurrency().getCode(), "EUR")) {
            ImageView currencyImage = this.binding.currencyImage;
            Intrinsics.checkNotNullExpressionValue(currencyImage, "currencyImage");
            ImageViewUtilsKt.setAssetsImage(currencyImage, "countries/european_union.webp");
        } else {
            ImageView currencyImage2 = this.binding.currencyImage;
            Intrinsics.checkNotNullExpressionValue(currencyImage2, "currencyImage");
            ImageViewUtilsKt.setAssetsImage(currencyImage2, "countries/" + lowerCase + ".webp");
        }
        this.binding.codeText.setText(currencyItem.getCurrency().getCode());
        this.binding.currencyText.setText(currencyItem.getCurrency().getDescription());
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurrencyEpoxyModel.setCurrencyData$lambda$0(CurrencyData.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCurrencyData$lambda$0(CurrencyData currencyItem, View view) {
        Intrinsics.checkNotNullParameter(currencyItem, "$currencyItem");
        Function1<String, Unit> action = currencyItem.getAction();
        if (action != null) {
            action.invoke(currencyItem.getCurrency().getCode());
        }
    }

    private final void showSpacer(int i) {
        this.binding.spacer.setVisibility(i > 0 ? 8 : 0);
    }
}

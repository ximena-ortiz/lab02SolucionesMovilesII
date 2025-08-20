package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import android.view.View;
import android.widget.ImageView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemCountryBinding;
import com.softlabs.network.model.response.common.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CurrencyModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\f\u0010\u000e\u001a\u00020\b*\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/CurrencyModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemCountryBinding;", "currency", "Lcom/softlabs/network/model/response/common/Currency;", "onClicked", "Lkotlin/Function1;", "", "", "(Lcom/softlabs/network/model/response/common/Currency;Lkotlin/jvm/functions/Function1;)V", "getCurrency", "()Lcom/softlabs/network/model/response/common/Currency;", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrencyModel extends ViewBindingKotlinModel<ItemCountryBinding> {
    public static final int $stable = 8;
    private final Currency currency;
    private final Function1<String, Unit> onClicked;

    public final Currency getCurrency() {
        return this.currency;
    }

    public final Function1<String, Unit> getOnClicked() {
        return this.onClicked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CurrencyModel(Currency currency, Function1<? super String, Unit> onClicked) {
        super(R.layout.item_country);
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.currency = currency;
        this.onClicked = onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemCountryBinding itemCountryBinding) {
        boolean m7710isSuccessimpl;
        Intrinsics.checkNotNullParameter(itemCountryBinding, "<this>");
        String substring = this.currency.getCode().substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = substring.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        itemCountryBinding.countryImage.setClipToOutline(false);
        if (Intrinsics.areEqual(this.currency.getCode(), "EUR")) {
            ImageView countryImage = itemCountryBinding.countryImage;
            Intrinsics.checkNotNullExpressionValue(countryImage, "countryImage");
            m7710isSuccessimpl = Result.m7710isSuccessimpl(ImageViewUtilsKt.setAssetsImage(countryImage, "countries/european_union.webp"));
        } else {
            ImageView countryImage2 = itemCountryBinding.countryImage;
            Intrinsics.checkNotNullExpressionValue(countryImage2, "countryImage");
            m7710isSuccessimpl = Result.m7710isSuccessimpl(ImageViewUtilsKt.setAssetsImage(countryImage2, "countries/" + lowerCase + ".webp"));
        }
        ImageView countryImageReg = itemCountryBinding.countryImageReg;
        Intrinsics.checkNotNullExpressionValue(countryImageReg, "countryImageReg");
        countryImageReg.setVisibility(m7710isSuccessimpl ^ true ? 0 : 8);
        itemCountryBinding.codeText.setText(this.currency.getCode());
        itemCountryBinding.countryText.setText(this.currency.getDescription());
        itemCountryBinding.rootView.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemCountryBinding.rootView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.CurrencyModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurrencyModel.bind$lambda$0(CurrencyModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(CurrencyModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.currency.getCode());
    }
}

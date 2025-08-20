package com.softlabs.bet20.architecture.features.language.presentation.epoxy;

import android.view.View;
import android.widget.ImageView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemCountryBinding;
import com.softlabs.core.data.models.ApplicationLanguageData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LanguageModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\f\u0010\u000b\u001a\u00020\t*\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/presentation/epoxy/LanguageModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemCountryBinding;", "currentLanguage", "", "languageData", "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "onClicked", "Lkotlin/Function1;", "", "(Ljava/lang/String;Lcom/softlabs/core/data/models/ApplicationLanguageData;Lkotlin/jvm/functions/Function1;)V", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageModel extends ViewBindingKotlinModel<ItemCountryBinding> {
    public static final int $stable = 8;
    private final String currentLanguage;
    private final ApplicationLanguageData languageData;
    private final Function1<ApplicationLanguageData, Unit> onClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LanguageModel(String currentLanguage, ApplicationLanguageData languageData, Function1<? super ApplicationLanguageData, Unit> onClicked) {
        super(R.layout.item_select_language);
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(languageData, "languageData");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.currentLanguage = currentLanguage;
        this.languageData = languageData;
        this.onClicked = onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemCountryBinding itemCountryBinding) {
        Intrinsics.checkNotNullParameter(itemCountryBinding, "<this>");
        itemCountryBinding.countryImage.setClipToOutline(true);
        itemCountryBinding.checkbox.setVisibility(Intrinsics.areEqual(this.currentLanguage, this.languageData.getLocaleData().getLocale()) ? 0 : 8);
        ImageView countryImage = itemCountryBinding.countryImage;
        Intrinsics.checkNotNullExpressionValue(countryImage, "countryImage");
        String flagResPath = this.languageData.getFlagResPath();
        if (flagResPath == null) {
            flagResPath = "";
        }
        ImageViewUtilsKt.setAssetsImage(countryImage, flagResPath);
        itemCountryBinding.countryImageReg.setVisibility(8);
        itemCountryBinding.countryText.setText(this.languageData.getSelfName());
        itemCountryBinding.rootView.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemCountryBinding.rootView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.language.presentation.epoxy.LanguageModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageModel.bind$lambda$0(LanguageModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(LanguageModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.languageData);
    }
}

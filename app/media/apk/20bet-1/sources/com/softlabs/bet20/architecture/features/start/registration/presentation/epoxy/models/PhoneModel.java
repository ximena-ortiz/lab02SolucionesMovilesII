package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import coil.size.Scale;
import coil.transform.RoundedCornersTransformation;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemCountryBinding;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.network.model.response.common.FlagUrl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: PhoneModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\f\u0010\u0015\u001a\u00020\t*\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/PhoneModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemCountryBinding;", "Lorg/koin/core/component/KoinComponent;", "country", "Lcom/softlabs/network/model/response/common/Country;", "onClicked", "Lkotlin/Function1;", "", "", "(Lcom/softlabs/network/model/response/common/Country;Lkotlin/jvm/functions/Function1;)V", "getCountry", "()Lcom/softlabs/network/model/response/common/Country;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PhoneModel extends ViewBindingKotlinModel<ItemCountryBinding> implements KoinComponent {
    public static final int $stable = 8;
    private final Country country;
    private final Lazy imageViewUtils$delegate;
    private final Function1<String, Unit> onClicked;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final Country getCountry() {
        return this.country;
    }

    public final Function1<String, Unit> getOnClicked() {
        return this.onClicked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhoneModel(Country country, Function1<? super String, Unit> onClicked) {
        super(R.layout.item_country);
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.country = country;
        this.onClicked = onClicked;
        final PhoneModel phoneModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ImageViewUtils invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ImageViewUtils.class), qualifier, function0);
            }
        });
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemCountryBinding itemCountryBinding) {
        Intrinsics.checkNotNullParameter(itemCountryBinding, "<this>");
        FlagUrl flagUrl = this.country.getFlagUrl();
        String square = flagUrl != null ? flagUrl.getSquare() : null;
        ImageViewUtils imageViewUtils = getImageViewUtils();
        if (square == null) {
            square = "";
        }
        ImageView countryImage = itemCountryBinding.countryImage;
        Intrinsics.checkNotNullExpressionValue(countryImage, "countryImage");
        imageViewUtils.loadPngOrSvgImage(square, countryImage, (r23 & 4) != 0 ? null : new RoundedCornersTransformation(12.0f), (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : Integer.valueOf((int) R.drawable.ic_earth), (r23 & 64) != 0 ? null : Integer.valueOf((int) R.drawable.ic_placeholder), (r23 & 128) != 0 ? null : Integer.valueOf((int) R.drawable.ic_earth), (r23 & 256) != 0 ? Scale.FILL : null);
        itemCountryBinding.countryText.setText(this.country.getName());
        TextView textView = itemCountryBinding.codeText;
        String dialCode = this.country.getDialCode();
        textView.setText("+ " + dialCode);
        itemCountryBinding.rootView.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemCountryBinding.rootView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoneModel.bind$lambda$0(PhoneModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(PhoneModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.country.getDialCode());
    }
}

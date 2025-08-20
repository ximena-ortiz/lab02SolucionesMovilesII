package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import coil.size.Scale;
import coil.transform.CircleCropTransformation;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemCasinoProviderBinding;
import com.softlabs.network.model.response.casino.CasinoProvider;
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
/* compiled from: ProvidersModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\f\u0010\u001d\u001a\u00020\f*\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/ProvidersModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemCasinoProviderBinding;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "currentProvider", "", "provider", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "onClicked", "Lkotlin/Function1;", "", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/softlabs/network/model/response/casino/CasinoProvider;Lkotlin/jvm/functions/Function1;)V", "getContext", "()Landroid/content/Context;", "getCurrentProvider", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "getProvider", "()Lcom/softlabs/network/model/response/casino/CasinoProvider;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProvidersModel extends ViewBindingKotlinModel<ItemCasinoProviderBinding> implements KoinComponent {
    public static final int $stable = 8;
    private final Context context;
    private final Integer currentProvider;
    private final Lazy imageViewUtils$delegate;
    private final Function1<CasinoProvider, Unit> onClicked;
    private final CasinoProvider provider;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Integer getCurrentProvider() {
        return this.currentProvider;
    }

    public final CasinoProvider getProvider() {
        return this.provider;
    }

    public final Function1<CasinoProvider, Unit> getOnClicked() {
        return this.onClicked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProvidersModel(Context context, Integer num, CasinoProvider provider, Function1<? super CasinoProvider, Unit> onClicked) {
        super(R.layout.item_casino_provider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.context = context;
        this.currentProvider = num;
        this.provider = provider;
        this.onClicked = onClicked;
        final ProvidersModel providersModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.ProvidersModel$special$$inlined$inject$default$1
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
    public void bind(ItemCasinoProviderBinding itemCasinoProviderBinding) {
        Intrinsics.checkNotNullParameter(itemCasinoProviderBinding, "<this>");
        itemCasinoProviderBinding.textView.setText(this.provider.getTitle());
        itemCasinoProviderBinding.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemCasinoProviderBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.ProvidersModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProvidersModel.bind$lambda$0(ProvidersModel.this, view);
            }
        });
        ImageView image = itemCasinoProviderBinding.image;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        image.setVisibility(0);
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String logoUrl = this.provider.getLogoUrl();
        ImageView image2 = itemCasinoProviderBinding.image;
        Intrinsics.checkNotNullExpressionValue(image2, "image");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_dices_provider);
        imageViewUtils.loadPngOrSvgImage(logoUrl, image2, (r23 & 4) != 0 ? null : new CircleCropTransformation(), (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : valueOf, (r23 & 64) != 0 ? null : valueOf, (r23 & 128) != 0 ? null : valueOf, (r23 & 256) != 0 ? Scale.FILL : Scale.FIT);
        itemCasinoProviderBinding.checkbox.setVisibility(Intrinsics.areEqual(this.currentProvider, this.provider.getId()) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(ProvidersModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.provider);
    }
}

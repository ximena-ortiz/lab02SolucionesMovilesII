package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import coil.size.Scale;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ItemPromotionBinding;
import io.sentry.Session;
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
/* compiled from: PromotionEpoxyModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0016H\u0007J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0012\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007J\u0012\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0007J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0019H\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/PromotionEpoxyModel;", "Landroidx/cardview/widget/CardView;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemPromotionBinding;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "setClickCopyBtn", "", "item", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/DepositItem;", "setClickPromotion", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/PromotionItem;", "setDescription", "text", "", "setImage", "imageData", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/PromotionsImageData;", "setPromocode", "promocode", "", "setTitle", GlobalKt.ARG_TITLE, "setType", "typeName", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionEpoxyModel extends CardView implements KoinComponent {
    public static final int $stable = 8;
    private final ItemPromotionBinding binding;
    private final Lazy imageViewUtils$delegate;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionEpoxyModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final PromotionEpoxyModel promotionEpoxyModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModel$special$$inlined$inject$default$1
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_promotion);
        ItemPromotionBinding bind = ItemPromotionBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.promocodeButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionEpoxyModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final PromotionEpoxyModel promotionEpoxyModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModel$special$$inlined$inject$default$2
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_promotion);
        ItemPromotionBinding bind = ItemPromotionBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.promocodeButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    public final void setTitle(CharSequence charSequence) {
        this.binding.titlePromotion.setText(String.valueOf(charSequence));
    }

    public final void setImage(PromotionsImageData imageData) {
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        this.binding.bgImage.layout(0, 0, 0, 0);
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String imageUrl = imageData.getImageUrl();
        ImageView imageView = this.binding.bgImage;
        Intrinsics.checkNotNull(imageView);
        Integer valueOf = Integer.valueOf((int) R.drawable.bg_event_background);
        imageViewUtils.loadPngOrSvgImage(imageUrl, imageView, (r23 & 4) != 0 ? null : null, (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : valueOf, (r23 & 64) != 0 ? null : valueOf, (r23 & 128) != 0 ? null : valueOf, (r23 & 256) != 0 ? Scale.FILL : null);
    }

    public final void setDescription(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            this.binding.descriptionPromotion.setVisibility(8);
            this.binding.spacer.setVisibility(8);
            return;
        }
        this.binding.descriptionPromotion.setVisibility(0);
        this.binding.spacer.setVisibility(0);
        this.binding.descriptionPromotion.setText(str2);
        this.binding.descriptionPromotion.setTextSize(2, 12.0f);
    }

    public final void setType(String typeName) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        this.binding.promotionType.setVisibility(0);
        TextView textView = this.binding.promotionType;
        String str = typeName;
        if (str.length() == 0) {
            this.binding.promotionType.setVisibility(8);
            str = "";
        }
        textView.setText(str);
    }

    public final void setPromocode(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            this.binding.groupPromocode.setVisibility(8);
            return;
        }
        this.binding.groupPromocode.setVisibility(0);
        if (charSequence.length() <= 12) {
            this.binding.promocode.setLetterSpacing(0.15f);
        } else {
            this.binding.promocode.setLetterSpacing(0.0f);
        }
        this.binding.promocode.setText(charSequence.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickPromotion$lambda$1(PromotionItem item, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Function1<PromotionItem, Unit> action = item.getAction();
        if (action != null) {
            action.invoke(item);
        }
    }

    public final void setClickPromotion(final PromotionItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionEpoxyModel.setClickPromotion$lambda$1(PromotionItem.this, view);
            }
        });
    }

    public final void setClickCopyBtn(final DepositItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.binding.promocodeButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionEpoxyModel.setClickCopyBtn$lambda$2(DepositItem.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickCopyBtn$lambda$2(DepositItem item, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Function1<String, Unit> action = item.getAction();
        if (action != null) {
            action.invoke(item.getPromocode());
        }
    }
}

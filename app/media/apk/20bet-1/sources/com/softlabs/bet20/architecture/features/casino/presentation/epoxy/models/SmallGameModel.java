package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.view.View;
import coil.size.Scale;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemCasinoGameSmallBinding;
import com.softlabs.network.model.response.casino.CasinoGame;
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
/* compiled from: SmallGameModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\f\u0010\u0014\u001a\u00020\b*\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/SmallGameModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemCasinoGameSmallBinding;", "Lorg/koin/core/component/KoinComponent;", "game", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "onClicked", "Lkotlin/Function1;", "", "(Lcom/softlabs/network/model/response/casino/CasinoGame;Lkotlin/jvm/functions/Function1;)V", "getGame", "()Lcom/softlabs/network/model/response/casino/CasinoGame;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SmallGameModel extends ViewBindingKotlinModel<ItemCasinoGameSmallBinding> implements KoinComponent {
    public static final int $stable = 8;
    private final CasinoGame game;
    private final Lazy imageViewUtils$delegate;
    private final Function1<CasinoGame, Unit> onClicked;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final CasinoGame getGame() {
        return this.game;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmallGameModel(CasinoGame game, Function1<? super CasinoGame, Unit> onClicked) {
        super(R.layout.item_casino_game_small);
        Intrinsics.checkNotNullParameter(game, "game");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.game = game;
        this.onClicked = onClicked;
        final SmallGameModel smallGameModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SmallGameModel$special$$inlined$inject$default$1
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

    public final Function1<CasinoGame, Unit> getOnClicked() {
        return this.onClicked;
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemCasinoGameSmallBinding itemCasinoGameSmallBinding) {
        Intrinsics.checkNotNullParameter(itemCasinoGameSmallBinding, "<this>");
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String image = this.game.getImage();
        if (image == null) {
            image = "";
        }
        String str = image;
        ShapeableImageView image2 = itemCasinoGameSmallBinding.image;
        Intrinsics.checkNotNullExpressionValue(image2, "image");
        imageViewUtils.loadPngOrSvgImage(str, image2, (r23 & 4) != 0 ? null : null, (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : Integer.valueOf((int) R.drawable.ic_dice_small), (r23 & 64) != 0 ? null : Integer.valueOf((int) R.drawable.ic_dice_small), (r23 & 128) != 0 ? null : null, (r23 & 256) != 0 ? Scale.FILL : null);
        itemCasinoGameSmallBinding.title.setText(this.game.getTitle());
        itemCasinoGameSmallBinding.subTitle.setText(this.game.getProducer().getText());
        itemCasinoGameSmallBinding.imageHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemCasinoGameSmallBinding.imageHolder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SmallGameModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmallGameModel.bind$lambda$0(SmallGameModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(SmallGameModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.game);
    }
}

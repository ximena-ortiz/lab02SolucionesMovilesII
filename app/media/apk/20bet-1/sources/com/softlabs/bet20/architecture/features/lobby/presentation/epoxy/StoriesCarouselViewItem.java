package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.Key;
import coil.size.Scale;
import com.google.android.exoplayer2.ExoPlayer;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.stories.domain.SmallStory;
import com.softlabs.bet20.databinding.ItemStorySmallBinding;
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
/* compiled from: StoriesCarouselViewItem.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u001e\u0010\u0016\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018H\u0007J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/StoriesCarouselViewItem;", "Landroid/widget/FrameLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "animation", "Landroid/animation/ObjectAnimator;", "binding", "Lcom/softlabs/bet20/databinding/ItemStorySmallBinding;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "cancelAnimation", "", "playAnimation", "setClickAction", "action", "Lkotlin/Function1;", "Landroid/view/View;", "setData", "data", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory$StaticData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesCarouselViewItem extends FrameLayout implements KoinComponent {
    public static final int $stable = 8;
    private ObjectAnimator animation;
    private final ItemStorySmallBinding binding;
    private final Lazy imageViewUtils$delegate;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesCarouselViewItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final StoriesCarouselViewItem storiesCarouselViewItem = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItem$special$$inlined$inject$default$1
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_story_small);
        ItemStorySmallBinding bind = ItemStorySmallBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesCarouselViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final StoriesCarouselViewItem storiesCarouselViewItem = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItem$special$$inlined$inject$default$2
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_story_small);
        ItemStorySmallBinding bind = ItemStorySmallBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    public final void setData(SmallStory.StaticData staticData) {
        CardView cardViewStorySmall = this.binding.cardViewStorySmall;
        Intrinsics.checkNotNullExpressionValue(cardViewStorySmall, "cardViewStorySmall");
        cardViewStorySmall.setVisibility(staticData != null ? 0 : 8);
        View viewGradient = this.binding.viewGradient;
        Intrinsics.checkNotNullExpressionValue(viewGradient, "viewGradient");
        viewGradient.setVisibility(staticData == null ? 0 : 8);
        View viewMask = this.binding.viewMask;
        Intrinsics.checkNotNullExpressionValue(viewMask, "viewMask");
        viewMask.setVisibility(staticData == null ? 0 : 8);
        if (staticData != null) {
            cancelAnimation();
            ImageViewUtils imageViewUtils = getImageViewUtils();
            String imageUrl = staticData.getImageUrl();
            ImageView smallStoryImage = this.binding.smallStoryImage;
            Intrinsics.checkNotNullExpressionValue(smallStoryImage, "smallStoryImage");
            imageViewUtils.loadPngOrSvgImage(imageUrl, smallStoryImage, (r23 & 4) != 0 ? null : null, (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : null, (r23 & 64) != 0 ? null : null, (r23 & 128) != 0 ? null : null, (r23 & 256) != 0 ? Scale.FILL : null);
            this.binding.smallStoryTitle.setText(staticData.getTitle());
            return;
        }
        playAnimation();
    }

    private final void playAnimation() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.viewGradient, Key.ROTATION, 0.0f, 360.0f);
        this.animation = ofFloat;
        if (ofFloat != null) {
            ofFloat.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator = this.animation;
        if (objectAnimator != null) {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator2 = this.animation;
        if (objectAnimator2 != null) {
            objectAnimator2.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
        ObjectAnimator objectAnimator3 = this.animation;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    private final void cancelAnimation() {
        ObjectAnimator objectAnimator = this.animation;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void setClickAction(final Function1<? super View, Unit> function1) {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItem$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoriesCarouselViewItem.setClickAction$lambda$0(Function1.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickAction$lambda$0(Function1 function1, StoriesCarouselViewItem this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (function1 != null) {
            FrameLayout root = this$0.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            function1.invoke(root);
        }
    }
}

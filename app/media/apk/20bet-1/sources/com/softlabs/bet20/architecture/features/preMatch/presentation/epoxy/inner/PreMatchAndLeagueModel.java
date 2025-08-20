package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil.size.Scale;
import coil.transform.RoundedCornersTransformation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.databinding.ItemLeagueBinding;
import io.sentry.Session;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: PreMatchAndLeagueModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001bH\u0007J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001bH\u0007J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001bH\u0007J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020#H\u0007J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020#H\u0007J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u001bH\u0007J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001bH\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/inner/PreMatchAndLeagueModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "countLine", "", "countLive", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "totalCount", "viewBinding", "Lcom/softlabs/bet20/databinding/ItemLeagueBinding;", "clickItem", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setDataOwnership", "displayMode", "", "setIcon", "icon", "setLineCount", "count", "setLiveCount", "setRoundedSpacer", "lastItem", "", "setShowBotSecondSpacer", "showSpacer", "setShowBotSpacer", "setTitle", GlobalKt.ARG_TITLE, "setTotalCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchAndLeagueModel extends ConstraintLayout implements KoinComponent {
    public static final int $stable = 8;
    private int countLine;
    private int countLive;
    private final Lazy imageViewUtils$delegate;
    private int totalCount;
    private final ItemLeagueBinding viewBinding;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreMatchAndLeagueModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final PreMatchAndLeagueModel preMatchAndLeagueModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModel$special$$inlined$inject$default$1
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
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_league);
        ItemLeagueBinding bind = ItemLeagueBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
        bind.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreMatchAndLeagueModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final PreMatchAndLeagueModel preMatchAndLeagueModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModel$special$$inlined$inject$default$2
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
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_league);
        ItemLeagueBinding bind = ItemLeagueBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
        bind.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewBinding.nameTextView.setText(title);
    }

    public final void setTotalCount(CharSequence count) {
        Intrinsics.checkNotNullParameter(count, "count");
        if (this.countLine == 0 && this.countLive == 0) {
            this.viewBinding.countTextView.setVisibility(0);
            this.viewBinding.countTextView.setText(count);
            this.totalCount = Integer.parseInt(count.toString());
        }
    }

    public final void setDataOwnership(CharSequence displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        if (Intrinsics.areEqual(displayMode, GlobalKt.ARG_LOBBY)) {
            this.viewBinding.getRoot().setBackgroundColor(getResources().getColor(R.color.dtBackground));
            this.viewBinding.rootView.setBackgroundColor(getResources().getColor(R.color.dtEvent));
        } else if (Intrinsics.areEqual(displayMode, "live")) {
            this.viewBinding.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
            this.viewBinding.rootView.setBackgroundColor(getResources().getColor(R.color.dtBackground));
            this.viewBinding.countTextView.setBackgroundResource(R.drawable.bg_button_lightred);
        } else {
            this.viewBinding.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
            this.viewBinding.rootView.setBackgroundColor(getResources().getColor(R.color.dtBackground));
            this.viewBinding.countTextView.setBackgroundResource(R.drawable.bg_button_lightgray);
        }
    }

    public final void setLineCount(CharSequence count) {
        Intrinsics.checkNotNullParameter(count, "count");
        if (Integer.parseInt(count.toString()) > 0) {
            this.viewBinding.countTextView.setVisibility(0);
            this.viewBinding.countTextView.setText(count);
        } else if (this.totalCount > 0) {
            this.viewBinding.countTextView.setVisibility(0);
        } else {
            this.countLine = 0;
            this.viewBinding.countTextView.setVisibility(8);
        }
    }

    public final void setLiveCount(CharSequence count) {
        Intrinsics.checkNotNullParameter(count, "count");
        if (Integer.parseInt(count.toString()) > 0) {
            this.viewBinding.countLiveTextView.setVisibility(0);
            this.viewBinding.countLiveTextView.setText(count);
            return;
        }
        this.countLive = 0;
        this.viewBinding.countLiveTextView.setVisibility(8);
    }

    public final void clickItem(View.OnClickListener onClickListener) {
        this.viewBinding.rootView.setOnClickListener(onClickListener);
    }

    public final void setIcon(CharSequence icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String obj = icon.toString();
        ImageView leagueImageView = this.viewBinding.leagueImageView;
        Intrinsics.checkNotNullExpressionValue(leagueImageView, "leagueImageView");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_earth);
        imageViewUtils.loadPngOrSvgImage(obj, leagueImageView, (r23 & 4) != 0 ? null : new RoundedCornersTransformation(12.0f), (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : valueOf, (r23 & 64) != 0 ? null : Integer.valueOf((int) R.drawable.ic_placeholder), (r23 & 128) != 0 ? null : valueOf, (r23 & 256) != 0 ? Scale.FILL : null);
    }

    public final void setShowBotSpacer(boolean z) {
        if (z) {
            this.viewBinding.spacer.setVisibility(0);
        } else {
            this.viewBinding.spacer.setVisibility(8);
        }
    }

    public final void setShowBotSecondSpacer(boolean z) {
        if (z) {
            this.viewBinding.spacer2.setVisibility(0);
        } else {
            this.viewBinding.spacer2.setVisibility(8);
        }
    }

    public final void setRoundedSpacer(boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (z) {
            gradientDrawable.setCornerRadii(new float[]{0.0f, 20.0f, 0.0f, 0.0f, 20.0f, 20.0f, 20.0f, 20.0f});
        } else {
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        gradientDrawable.setColor(getResources().getColor(R.color.dtEvent));
        this.viewBinding.spacer.setBackground(gradientDrawable);
    }
}

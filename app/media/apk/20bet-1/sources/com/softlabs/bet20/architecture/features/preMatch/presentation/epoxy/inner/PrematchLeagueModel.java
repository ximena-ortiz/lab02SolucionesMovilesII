package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import android.content.Context;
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
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import com.softlabs.bet20.databinding.ItemLobbyLeagueBinding;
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
/* compiled from: PrematchLeagueModel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\nH\u0007J\u001e\u0010\u001d\u001a\u00020\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\"H\u0007J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\"H\u0007J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/inner/PrematchLeagueModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "callbackData", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragmentFromTopLeague;", "countLine", "", "countLive", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "totalCount", "viewBinding", "Lcom/softlabs/bet20/databinding/ItemLobbyLeagueBinding;", "clickItem", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setCallbackData", "data", "setClickAction", "action", "Lkotlin/Function1;", "setDataOwnership", "count", "", "setIcon", "icon", "setLineCount", "setLiveCount", "setShowBotSpacer", "showSpacer", "", "setTitle", GlobalKt.ARG_TITLE, "setTotalCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PrematchLeagueModel extends ConstraintLayout implements KoinComponent {
    public static final int $stable = 8;
    private SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague callbackData;
    private int countLine;
    private int countLive;
    private final Lazy imageViewUtils$delegate;
    private int totalCount;
    private final ItemLobbyLeagueBinding viewBinding;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrematchLeagueModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final PrematchLeagueModel prematchLeagueModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModel$special$$inlined$inject$default$1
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
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_lobby_league);
        ItemLobbyLeagueBinding bind = ItemLobbyLeagueBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
        bind.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrematchLeagueModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final PrematchLeagueModel prematchLeagueModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModel$special$$inlined$inject$default$2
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
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_lobby_league);
        ItemLobbyLeagueBinding bind = ItemLobbyLeagueBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
        bind.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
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

    public final void setDataOwnership(CharSequence count) {
        Intrinsics.checkNotNullParameter(count, "count");
        if (Intrinsics.areEqual(count, GlobalKt.ARG_LOBBY)) {
            this.viewBinding.getRoot().setBackgroundColor(getResources().getColor(R.color.dtBackground));
            this.viewBinding.rootView.setBackgroundColor(getResources().getColor(R.color.dtEvent));
            return;
        }
        this.viewBinding.getRoot().setBackgroundColor(getResources().getColor(R.color.dtEvent));
        this.viewBinding.rootView.setBackgroundColor(getResources().getColor(R.color.dtBackground));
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
        if (onClickListener != null) {
            this.viewBinding.rootView.setOnClickListener(onClickListener);
        }
    }

    public final void setCallbackData(SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.callbackData = data;
    }

    public final void setClickAction(final Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1) {
        this.viewBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrematchLeagueModel.setClickAction$lambda$1(PrematchLeagueModel.this, function1, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickAction$lambda$1(PrematchLeagueModel this$0, Function1 function1, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague navToEventsFragmentFromTopLeague = this$0.callbackData;
        if (navToEventsFragmentFromTopLeague == null || function1 == null) {
            return;
        }
        function1.invoke(navToEventsFragmentFromTopLeague);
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
}

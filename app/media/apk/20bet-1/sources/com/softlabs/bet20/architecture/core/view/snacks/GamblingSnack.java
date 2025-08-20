package com.softlabs.bet20.architecture.core.view.snacks;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.skydoves.balloon.Balloon;
import com.skydoves.balloon.BalloonAnimation;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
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
/* compiled from: GamblingSnack.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/snacks/GamblingSnack;", "Lorg/koin/core/component/KoinComponent;", "()V", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourceProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourceProvider$delegate", "Lkotlin/Lazy;", "createBalloonSnack", "", "duration", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;", "snackHolder", "Landroid/view/View;", "action", "Lkotlin/Function0;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GamblingSnack implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy resourceProvider$delegate;

    public GamblingSnack() {
        final GamblingSnack gamblingSnack = this;
        this.resourceProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.core.view.snacks.GamblingSnack$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceProvider getResourceProvider() {
        return (ResourceProvider) this.resourceProvider$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createBalloonSnack$default(GamblingSnack gamblingSnack, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, View view, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        gamblingSnack.createBalloonSnack(lengthOfBalloonSnack, view, function0);
    }

    public final void createBalloonSnack(BalloonSnack.LengthOfBalloonSnack duration, View snackHolder, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(snackHolder, "snackHolder");
        Context context = snackHolder.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Balloon.Builder builder = new Balloon.Builder(context);
        builder.setVisibleArrow(false);
        builder.m6511setArrowSize(0);
        builder.setMarginHorizontal(14);
        builder.setDismissWhenTouchOutside(false);
        builder.setDismissWhenClicked(true);
        builder.setWidthRatio(1.0f);
        builder.setHeight(Integer.MIN_VALUE);
        builder.setBackgroundColor(getResourceProvider().getColor(R.color.transparent));
        builder.setBalloonAnimation(BalloonAnimation.FADE);
        builder.setLayout(R.layout.view_snackbar_gambling);
        builder.m6513setAutoDismissDuration(duration.getLength());
        builder.setLifecycleOwner(builder.getLifecycleOwner());
        final Balloon build = builder.build();
        ((TextView) build.getContentView().findViewById(R.id.titleText)).setText(getResourceProvider().getString(R.string.gambling_may_cause_an_addiction));
        ((TextView) build.getContentView().findViewById(R.id.subtitleText)).setText(getResourceProvider().getString(R.string.please_play_responsibly));
        TextView textView = (TextView) build.getContentView().findViewById(R.id.hintText);
        textView.setText(getResourceProvider().getString(R.string.press_here_for_exclusion));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.snacks.GamblingSnack$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GamblingSnack.createBalloonSnack$lambda$4$lambda$3(Function0.this, build, view);
            }
        });
        Balloon.showAlignTop$default(build, snackHolder, 0, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createBalloonSnack$lambda$4$lambda$3(Function0 function0, Balloon balloon, View view) {
        Intrinsics.checkNotNullParameter(balloon, "$balloon");
        if (function0 != null) {
            function0.invoke();
        }
        balloon.dismiss();
    }
}

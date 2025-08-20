package com.softlabs.bet20.architecture.features.couponView.presentation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.view.customViews.ShadowLayout;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.databinding.ViewCouponBinding;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.utils.FormatterUtilsKt;
import com.softlabs.core_ui.presentation.components.text.ComboBoostFlyingOdd;
import com.softlabs.core_ui.presentation.components.text.FlyingTextKt;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.preferences.AppPrefs;
import io.sentry.Session;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: CouponView.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002>?B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020\"H\u0002J\u0015\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020 J\b\u0010+\u001a\u00020%H\u0002J\u0006\u0010\u001f\u001a\u00020 J<\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 2\u0006\u00101\u001a\u0002022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020%04J\u0012\u00105\u001a\u00020%2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0014\u00108\u001a\u00020%2\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:J\b\u0010<\u001a\u00020%H\u0002J\u0006\u0010=\u001a\u00020%R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/couponView/presentation/CouponView;", "Landroid/widget/FrameLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "getAppPrefs", "()Lcom/softlabs/preferences/AppPrefs;", "appPrefs$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/ViewCouponBinding;", "bottomView", "Landroid/view/View;", "getBottomView", "()Landroid/view/View;", "setBottomView", "(Landroid/view/View;)V", "fab", "getFab", "setFab", "isShowedCoupon", "", GlobalKt.STORY_POSITION, "Lcom/softlabs/bet20/architecture/features/couponView/presentation/CouponView$CouponViewPosition;", "previousCount", "animatePosition", "", "changeCouponPositionForForecast", GlobalKt.ARG_TAB_POSITION, "(Ljava/lang/Integer;)V", "couponShadowLayoutIsVisible", "isVisible", "hideCouponAnim", "refreshData", "couponData", "Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponDomainModel;", "apiStatusIsEnabled", "isAuth", "oddsFormatType", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "fastBetStatus", "Lkotlin/Function1;", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "showComboBoostOdd", FullLeagueRepositoryKt.RELATION_ODDS, "", "Lcom/softlabs/core_ui/presentation/components/text/ComboBoostFlyingOdd;", "showCouponAnim", "updateCount", "CouponViewPosition", "ForecastScreenCouponState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponView extends FrameLayout implements KoinComponent {
    public static final int $stable = 8;
    private final String TAG;
    private final Lazy appPrefs$delegate;
    private final ViewCouponBinding binding;
    private View bottomView;
    private View fab;
    private boolean isShowedCoupon;
    private CouponViewPosition position;
    private int previousCount;

    /* compiled from: CouponView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CouponViewPosition.values().length];
            try {
                iArr[CouponViewPosition.FORECAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final AppPrefs getAppPrefs() {
        return (AppPrefs) this.appPrefs$delegate.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View getFab() {
        return this.fab;
    }

    public final void setFab(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.fab = view;
    }

    public final View getBottomView() {
        return this.bottomView;
    }

    public final void setBottomView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.bottomView = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "CouponView";
        this.isShowedCoupon = true;
        this.previousCount = -1;
        final CouponView couponView = this;
        this.appPrefs$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<AppPrefs>() { // from class: com.softlabs.bet20.architecture.features.couponView.presentation.CouponView$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.preferences.AppPrefs, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppPrefs invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), qualifier, function0);
            }
        });
        this.position = CouponViewPosition.DEFAULT;
        ViewCouponBinding inflate = ViewCouponBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.couponShadowLayout.setVisibility(8);
        hideCouponAnim();
        inflate.couponLayout.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        LinearLayout couponLayout = inflate.couponLayout;
        Intrinsics.checkNotNullExpressionValue(couponLayout, "couponLayout");
        this.fab = couponLayout;
        View bottomView = inflate.bottomView;
        Intrinsics.checkNotNullExpressionValue(bottomView, "bottomView");
        this.bottomView = bottomView;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.binding.couponLayout.setOnClickListener(onClickListener);
    }

    public final void changeCouponPositionForForecast(Integer num) {
        int position = ForecastScreenCouponState.FORECAST_WITH_BTN_COUPON_POS.getPosition();
        if (num != null && num.intValue() == position) {
            animatePosition(CouponViewPosition.FORECAST);
        } else {
            animatePosition(CouponViewPosition.DEFAULT);
        }
    }

    public final void updateCount() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CouponView$updateCount$1(this, null), 3, null);
    }

    public final void showComboBoostOdd(final List<ComboBoostFlyingOdd> odds) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        this.binding.comboBoostFlyingView.setContent(ComposableLambdaKt.composableLambdaInstance(-1856571560, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.couponView.presentation.CouponView$showComboBoostOdd$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1856571560, i, -1, "com.softlabs.bet20.architecture.features.couponView.presentation.CouponView.showComboBoostOdd.<anonymous> (CouponView.kt:89)");
                    }
                    final List<ComboBoostFlyingOdd> list = odds;
                    ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, -1606001371, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.couponView.presentation.CouponView$showComboBoostOdd$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 11) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1606001371, i2, -1, "com.softlabs.bet20.architecture.features.couponView.presentation.CouponView.showComboBoostOdd.<anonymous>.<anonymous> (CouponView.kt:90)");
                            }
                            List<ComboBoostFlyingOdd> list2 = list;
                            composer2.startReplaceableGroup(-492369756);
                            ComposerKt.sourceInformation(composer2, "CC(remember):Composables.kt#9igjgp");
                            Object rememberedValue = composer2.rememberedValue();
                            if (rememberedValue == Composer.Companion.getEmpty()) {
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list2, null, 2, null);
                                composer2.updateRememberedValue(rememberedValue);
                            }
                            composer2.endReplaceableGroup();
                            MutableState mutableState = (MutableState) rememberedValue;
                            mutableState.setValue(list);
                            FlyingTextKt.m7169FlyingTextContainerrAjV9yQ(mutableState, Dp.m5363constructorimpl(100), R.string.boost, composer2, 438);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }));
    }

    public final void refreshData(CouponDomainModel couponDomainModel, boolean z, boolean z2, OddsFormatType oddsFormatType, Function1<? super Boolean, Unit> fastBetStatus) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(oddsFormatType, "oddsFormatType");
        Intrinsics.checkNotNullParameter(fastBetStatus, "fastBetStatus");
        if (z2) {
            int betsCount = couponDomainModel != null ? couponDomainModel.getBetsCount() : 0;
            int i = this.previousCount;
            if (i == 1 && betsCount > 1) {
                bool = false;
            } else if (i == 1 && betsCount == 0) {
                bool = false;
            } else {
                bool = (i == 0 && betsCount == 1) ? true : null;
            }
            if (betsCount > 0) {
                this.binding.couponShadowLayout.setVisibility(0);
                if (this.isShowedCoupon) {
                    this.isShowedCoupon = false;
                    showCouponAnim();
                }
                String string = getContext().getString(betsCount == 1 ? R.string.outcome : R.string.outcomes);
                Intrinsics.checkNotNull(string);
                if (z) {
                    Integer valueOf = couponDomainModel != null ? Integer.valueOf(couponDomainModel.getOutcomesStatus()) : null;
                    if (valueOf != null && valueOf.intValue() == 2) {
                        this.binding.couponLayout.setBackgroundResource(R.drawable.bg_coupon_yellow);
                        this.binding.coefTextView.setText(R.string.outcomesOnPause);
                        TextView textView = this.binding.countTextView;
                        textView.setText(betsCount + " " + string);
                        if (bool != null) {
                            fastBetStatus.invoke(Boolean.valueOf(bool.booleanValue()));
                        }
                    } else if (valueOf != null && valueOf.intValue() == 3) {
                        this.binding.couponLayout.setBackgroundResource(R.drawable.bg_coupon_red);
                        this.binding.coefTextView.setText(R.string.deleteOutcomes);
                        this.binding.countTextView.setText(R.string.allOutcomesInactive);
                    } else {
                        this.binding.couponLayout.setBackgroundResource(R.drawable.bg_coupon_green);
                        this.binding.coefTextView.setText(FormatterUtilsKt.oddsToString(couponDomainModel != null ? Double.valueOf(couponDomainModel.getSumOddsCoupon()) : null, getAppPrefs().getOddsFormat().get()));
                        this.binding.coefTextView.setText(FormatterUtilsKt.oddsToString(couponDomainModel != null ? Double.valueOf(couponDomainModel.getSumOddsCoupon()) : null, oddsFormatType));
                        TextView textView2 = this.binding.countTextView;
                        textView2.setText(betsCount + " " + string);
                        if (bool != null) {
                            fastBetStatus.invoke(Boolean.valueOf(bool.booleanValue()));
                        }
                    }
                } else {
                    this.binding.couponLayout.setBackgroundResource(R.drawable.bg_coupon_yellow);
                    this.binding.coefTextView.setText(R.string.outcomesOnPause);
                    TextView textView3 = this.binding.countTextView;
                    textView3.setText(betsCount + " " + string);
                }
            } else if (!this.isShowedCoupon) {
                this.isShowedCoupon = true;
                hideCouponAnim();
                if (bool != null) {
                    fastBetStatus.invoke(Boolean.valueOf(bool.booleanValue()));
                }
            }
            this.previousCount = betsCount;
            return;
        }
        this.binding.couponShadowLayout.setVisibility(8);
    }

    public final void couponShadowLayoutIsVisible(boolean z) {
        ShadowLayout couponShadowLayout = this.binding.couponShadowLayout;
        Intrinsics.checkNotNullExpressionValue(couponShadowLayout, "couponShadowLayout");
        couponShadowLayout.setVisibility(z ? 0 : 8);
    }

    public final boolean isShowedCoupon() {
        return !this.isShowedCoupon;
    }

    private final void showCouponAnim() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.getRoot(), "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(400L);
        ofFloat.start();
    }

    private final void hideCouponAnim() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.getRoot(), "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(400L);
        ofFloat.start();
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.softlabs.bet20.architecture.features.couponView.presentation.CouponView$hideCouponAnim$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewCouponBinding viewCouponBinding;
                Intrinsics.checkNotNullParameter(animator, "animator");
                viewCouponBinding = CouponView.this.binding;
                ShadowLayout couponShadowLayout = viewCouponBinding.couponShadowLayout;
                Intrinsics.checkNotNullExpressionValue(couponShadowLayout, "couponShadowLayout");
                couponShadowLayout.setVisibility(8);
            }
        });
    }

    private final void animatePosition(CouponViewPosition couponViewPosition) {
        if (this.position != couponViewPosition) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.couponShadowLayout, "translationY", this.binding.couponShadowLayout.getTranslationY(), couponViewPosition.getMarginBottom() * (-1));
            ofFloat.setStartDelay(WhenMappings.$EnumSwitchMapping$0[couponViewPosition.ordinal()] == 1 ? 150L : 0L);
            ofFloat.setDuration(200L);
            ofFloat.start();
            this.position = couponViewPosition;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CouponView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/couponView/presentation/CouponView$CouponViewPosition;", "", "marginBottom", "", "(Ljava/lang/String;IF)V", "getMarginBottom", "()F", "DEFAULT", "FORECAST", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class CouponViewPosition {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CouponViewPosition[] $VALUES;
        public static final CouponViewPosition DEFAULT = new CouponViewPosition("DEFAULT", 0, 0.0f);
        public static final CouponViewPosition FORECAST = new CouponViewPosition("FORECAST", 1, MetricsUtilsKt.toDpi(72.0f));
        private final float marginBottom;

        private static final /* synthetic */ CouponViewPosition[] $values() {
            return new CouponViewPosition[]{DEFAULT, FORECAST};
        }

        public static EnumEntries<CouponViewPosition> getEntries() {
            return $ENTRIES;
        }

        public static CouponViewPosition valueOf(String str) {
            return (CouponViewPosition) Enum.valueOf(CouponViewPosition.class, str);
        }

        public static CouponViewPosition[] values() {
            return (CouponViewPosition[]) $VALUES.clone();
        }

        private CouponViewPosition(String str, int i, float f) {
            this.marginBottom = f;
        }

        public final float getMarginBottom() {
            return this.marginBottom;
        }

        static {
            CouponViewPosition[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CouponView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/couponView/presentation/CouponView$ForecastScreenCouponState;", "", GlobalKt.STORY_POSITION, "", "(Ljava/lang/String;II)V", "getPosition", "()I", "FORECAST_COUPON_DEFAULT_POS", "FORECAST_WITH_BTN_COUPON_POS", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ForecastScreenCouponState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ForecastScreenCouponState[] $VALUES;
        public static final ForecastScreenCouponState FORECAST_COUPON_DEFAULT_POS = new ForecastScreenCouponState("FORECAST_COUPON_DEFAULT_POS", 0, 1);
        public static final ForecastScreenCouponState FORECAST_WITH_BTN_COUPON_POS = new ForecastScreenCouponState("FORECAST_WITH_BTN_COUPON_POS", 1, 0);
        private final int position;

        private static final /* synthetic */ ForecastScreenCouponState[] $values() {
            return new ForecastScreenCouponState[]{FORECAST_COUPON_DEFAULT_POS, FORECAST_WITH_BTN_COUPON_POS};
        }

        public static EnumEntries<ForecastScreenCouponState> getEntries() {
            return $ENTRIES;
        }

        public static ForecastScreenCouponState valueOf(String str) {
            return (ForecastScreenCouponState) Enum.valueOf(ForecastScreenCouponState.class, str);
        }

        public static ForecastScreenCouponState[] values() {
            return (ForecastScreenCouponState[]) $VALUES.clone();
        }

        private ForecastScreenCouponState(String str, int i, int i2) {
            this.position = i2;
        }

        public final int getPosition() {
            return this.position;
        }

        static {
            ForecastScreenCouponState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

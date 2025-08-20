package com.softlabs.bet20.architecture.features.environmentControl;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: FeaturesControl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/FeaturesControl;", "", "()V", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeaturesControl {
    public static final int $stable = 0;
    public static final String BET_SHARE_FEATURE_KEY = "BET SHARE FEATURE KEY";
    public static final String CASHOUTS_FEATURE_KEY = "CASHOUTS FEATURE KEY";
    public static final Companion Companion;
    private static final boolean DEFAULT_BET_SHARE_VALUE = true;
    private static final boolean DEFAULT_CASHOUTS_FEATURE_VALUE = true;
    private static final boolean DEFAULT_EXCHANGE_FEATURE_VALUE = true;
    private static final boolean DEFAULT_FAST_BET_FEATURE_VALUE = true;
    private static final boolean DEFAULT_LATROBET_VALUE = true;
    private static final boolean DEFAULT_RED_CARDS_VALUE = true;
    private static final boolean DEFAULT_VIP_CASINO_FEATURE_VALUE = true;
    private static final boolean DEFAULT_VIP_SPORT_FEATURE_VALUE = true;
    public static final String EXCHANGE_FEATURE_KEY = "VIP SPORT FEATURE KEY";
    public static final String FAST_BET_FEATURE_KEY = "FAST BET FEATURE KEY";
    public static final String LATROBET_FEATURE_KEY = "LATROBET FEATURE KEY";
    public static final String RED_CARDS_FEATURE_KEY = "RED CARDS FEATURE KEY";
    public static final String VIP_CASINO_FEATURE_KEY = "VIP CASINO FEATURE KEY";
    public static final String VIP_SPORT_FEATURE_KEY = "VIP SPORT FEATURE KEY";
    private static boolean betShareFutureEnabled;
    private static boolean cashoutsFeatureEnabled;
    private static boolean exchangeFutureEnabled;
    private static boolean fastBetFeatureEnabled;
    private static final Lazy<FeaturesStorage> featuresStorage$delegate;
    private static boolean latrobetFutureEnabled;
    private static boolean redCardsFutureEnabled;
    private static boolean vipCasinoWidgetFeatureEnabled;
    private static boolean vipSportWidgetFeatureEnabled;

    /* compiled from: FeaturesControl.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010 \u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001a\u0010)\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\u001a\u0010,\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R\u001a\u0010/\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001a\u00102\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019¨\u00069"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/FeaturesControl$Companion;", "Lorg/koin/core/component/KoinComponent;", "()V", "BET_SHARE_FEATURE_KEY", "", "CASHOUTS_FEATURE_KEY", "DEFAULT_BET_SHARE_VALUE", "", "DEFAULT_CASHOUTS_FEATURE_VALUE", "DEFAULT_EXCHANGE_FEATURE_VALUE", "DEFAULT_FAST_BET_FEATURE_VALUE", "DEFAULT_LATROBET_VALUE", "DEFAULT_RED_CARDS_VALUE", "DEFAULT_VIP_CASINO_FEATURE_VALUE", "DEFAULT_VIP_SPORT_FEATURE_VALUE", "EXCHANGE_FEATURE_KEY", "FAST_BET_FEATURE_KEY", "LATROBET_FEATURE_KEY", "RED_CARDS_FEATURE_KEY", "VIP_CASINO_FEATURE_KEY", "VIP_SPORT_FEATURE_KEY", "betShareFutureEnabled", "getBetShareFutureEnabled", "()Z", "setBetShareFutureEnabled", "(Z)V", "cashoutsFeatureEnabled", "getCashoutsFeatureEnabled", "setCashoutsFeatureEnabled", "exchangeFutureEnabled", "getExchangeFutureEnabled", "setExchangeFutureEnabled", "fastBetFeatureEnabled", "getFastBetFeatureEnabled", "setFastBetFeatureEnabled", "featuresStorage", "Lcom/softlabs/bet20/architecture/features/environmentControl/FeaturesStorage;", "getFeaturesStorage", "()Lcom/softlabs/bet20/architecture/features/environmentControl/FeaturesStorage;", "featuresStorage$delegate", "Lkotlin/Lazy;", "latrobetFutureEnabled", "getLatrobetFutureEnabled", "setLatrobetFutureEnabled", "redCardsFutureEnabled", "getRedCardsFutureEnabled", "setRedCardsFutureEnabled", "vipCasinoWidgetFeatureEnabled", "getVipCasinoWidgetFeatureEnabled", "setVipCasinoWidgetFeatureEnabled", "vipSportWidgetFeatureEnabled", "getVipSportWidgetFeatureEnabled", "setVipSportWidgetFeatureEnabled", "setFeatureEnabled", "", "key", "value", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public Koin getKoin() {
            return KoinComponent.DefaultImpls.getKoin(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final FeaturesStorage getFeaturesStorage() {
            return (FeaturesStorage) FeaturesControl.featuresStorage$delegate.getValue();
        }

        public final boolean getCashoutsFeatureEnabled() {
            return FeaturesControl.cashoutsFeatureEnabled;
        }

        public final void setCashoutsFeatureEnabled(boolean z) {
            FeaturesControl.cashoutsFeatureEnabled = z;
        }

        public final boolean getFastBetFeatureEnabled() {
            return FeaturesControl.fastBetFeatureEnabled;
        }

        public final void setFastBetFeatureEnabled(boolean z) {
            FeaturesControl.fastBetFeatureEnabled = z;
        }

        public final boolean getVipSportWidgetFeatureEnabled() {
            return FeaturesControl.vipSportWidgetFeatureEnabled;
        }

        public final void setVipSportWidgetFeatureEnabled(boolean z) {
            FeaturesControl.vipSportWidgetFeatureEnabled = z;
        }

        public final boolean getVipCasinoWidgetFeatureEnabled() {
            return FeaturesControl.vipCasinoWidgetFeatureEnabled;
        }

        public final void setVipCasinoWidgetFeatureEnabled(boolean z) {
            FeaturesControl.vipCasinoWidgetFeatureEnabled = z;
        }

        public final boolean getExchangeFutureEnabled() {
            return FeaturesControl.exchangeFutureEnabled;
        }

        public final void setExchangeFutureEnabled(boolean z) {
            FeaturesControl.exchangeFutureEnabled = z;
        }

        public final boolean getBetShareFutureEnabled() {
            return FeaturesControl.betShareFutureEnabled;
        }

        public final void setBetShareFutureEnabled(boolean z) {
            FeaturesControl.betShareFutureEnabled = z;
        }

        public final boolean getRedCardsFutureEnabled() {
            return FeaturesControl.redCardsFutureEnabled;
        }

        public final void setRedCardsFutureEnabled(boolean z) {
            FeaturesControl.redCardsFutureEnabled = z;
        }

        public final boolean getLatrobetFutureEnabled() {
            return FeaturesControl.latrobetFutureEnabled;
        }

        public final void setLatrobetFutureEnabled(boolean z) {
            FeaturesControl.latrobetFutureEnabled = z;
        }

        public final void setFeatureEnabled(String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            getFeaturesStorage().setFeatureEnabled(key, z);
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        final Companion companion2 = companion;
        featuresStorage$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<FeaturesStorage>() { // from class: com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.features.environmentControl.FeaturesStorage, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final FeaturesStorage invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(FeaturesStorage.class), qualifier, function0);
            }
        });
        cashoutsFeatureEnabled = companion.getFeaturesStorage().featureEnabled(CASHOUTS_FEATURE_KEY, true);
        fastBetFeatureEnabled = companion.getFeaturesStorage().featureEnabled(FAST_BET_FEATURE_KEY, true);
        vipSportWidgetFeatureEnabled = companion.getFeaturesStorage().featureEnabled("VIP SPORT FEATURE KEY", true);
        vipCasinoWidgetFeatureEnabled = companion.getFeaturesStorage().featureEnabled(VIP_CASINO_FEATURE_KEY, true);
        exchangeFutureEnabled = companion.getFeaturesStorage().featureEnabled("VIP SPORT FEATURE KEY", true);
        betShareFutureEnabled = companion.getFeaturesStorage().featureEnabled(BET_SHARE_FEATURE_KEY, true);
        redCardsFutureEnabled = companion.getFeaturesStorage().featureEnabled(RED_CARDS_FEATURE_KEY, true);
        latrobetFutureEnabled = companion.getFeaturesStorage().featureEnabled(LATROBET_FEATURE_KEY, true);
    }
}

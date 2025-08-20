package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;
/* compiled from: AppsFlyerDeepLinkUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerDeepLinkUseCase;", "", "()V", "getAppsFlyerDeepLinkListener", "Lcom/appsflyer/deeplink/DeepLinkListener;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerDeepLinkUseCase {
    public static final int $stable = 0;

    public final DeepLinkListener getAppsFlyerDeepLinkListener() {
        return new DeepLinkListener() { // from class: com.softlabs.bet20.architecture.features.appsFlyer.domain.AppsFlyerDeepLinkUseCase$getAppsFlyerDeepLinkListener$1

            /* compiled from: AppsFlyerDeepLinkUseCase.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes5.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DeepLinkResult.Status.values().length];
                    try {
                        iArr[DeepLinkResult.Status.FOUND.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[DeepLinkResult.Status.NOT_FOUND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.appsflyer.deeplink.DeepLinkListener
            public void onDeepLinking(DeepLinkResult deepLinkResult) {
                Intrinsics.checkNotNullParameter(deepLinkResult, "deepLinkResult");
                int i = WhenMappings.$EnumSwitchMapping$0[deepLinkResult.getStatus().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG).w("Deep link not found", new Object[0]);
                        return;
                    }
                    DeepLinkResult.Error error = deepLinkResult.getError();
                    Timber.Tree tag = Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG);
                    tag.e("There was an error getting Deep Link data: " + error, new Object[0]);
                    return;
                }
                Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG).d("Deep link found", new Object[0]);
                DeepLink deepLink = deepLinkResult.getDeepLink();
                Intrinsics.checkNotNullExpressionValue(deepLink, "getDeepLink(...)");
                try {
                    Timber.Tree tag2 = Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG);
                    tag2.d("The DeepLink data is: " + deepLink, new Object[0]);
                    if (Intrinsics.areEqual((Object) deepLink.isDeferred(), (Object) true)) {
                        Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG).d("This is a deferred deep link", new Object[0]);
                    } else {
                        Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG).d("This is a direct deep link", new Object[0]);
                    }
                    try {
                        String deepLinkValue = deepLink.getDeepLinkValue();
                        Timber.Tree tag3 = Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG);
                        tag3.d("The DeepLink will route to: " + deepLinkValue, new Object[0]);
                    } catch (Exception e) {
                        Timber.Tree tag4 = Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG);
                        tag4.e("There's been an error: " + e, new Object[0]);
                    }
                } catch (Exception unused) {
                    Timber.Forest.tag(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG).w("DeepLink data came back null", new Object[0]);
                }
            }
        };
    }
}

package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.auth0.android.jwt.JWT;
import com.softlabs.core.domain.UseCase;
import io.sentry.android.core.SentryLogcatAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: AppsFlyerSetCustomerUserIdUseCase.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerSetCustomerUserIdUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "", "()V", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerSetCustomerUserIdUseCase implements UseCase<String, Unit> {
    public static final int $stable = 0;

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(String str, Continuation<? super Unit> continuation) {
        if (AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID) == null) {
            try {
                AppsFlyerLib.getInstance().setCustomerUserId(String.valueOf(new JWT(str).getClaim("user_id").asLong()));
            } catch (Exception unused) {
                SentryLogcatAdapter.e(AppsFlyerPropertiesUseCaseKt.APPS_FLYER_LOG_TAG, "error to get userId form jwt token");
            }
        }
        return Unit.INSTANCE;
    }
}

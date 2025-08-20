package com.softlabs.bet20.architecture.core.common.workers;

import android.content.Context;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.auth0.android.jwt.JWT;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.domain.provider.UserTokenManager;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StartRefreshWorker.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u001e\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"startPeriodicRefreshTokenTask", "", "interval", "", "token", "", "context", "Landroid/content/Context;", "startRefreshWorker", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StartRefreshWorkerKt {
    public static final void startRefreshWorker(String token, UserTokenManager userTokenManager, Context context) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(context, "context");
        userTokenManager.saveToken(token);
        try {
            JWT jwt = new JWT(token);
            Long asLong = jwt.getClaim(GlobalKt.INITIALIZATION_TIME).asLong();
            Long asLong2 = jwt.getClaim(GlobalKt.EXPIRATION_TIME).asLong();
            Intrinsics.checkNotNull(asLong2);
            long longValue = asLong2.longValue();
            Intrinsics.checkNotNull(asLong);
            long longValue2 = longValue - asLong.longValue();
            long j = longValue2 > GlobalKt.EXPIRATION_OFFSET ? longValue2 - GlobalKt.EXPIRATION_OFFSET : 900L;
            if (j < 900) {
                j = 900;
            }
            startPeriodicRefreshTokenTask(j, token, context);
        } catch (Exception unused) {
            startPeriodicRefreshTokenTask(900L, token, context);
        }
    }

    private static final void startPeriodicRefreshTokenTask(long j, String str, Context context) {
        Data.Builder builder = new Data.Builder();
        builder.putString("token", str);
        Constraints build = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
        Data build2 = builder.build();
        Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(context.getApplicationInfo().uid + ":refresh-token-work", ExistingPeriodicWorkPolicy.REPLACE, new PeriodicWorkRequest.Builder(RefreshTokenWorker.class, j, TimeUnit.SECONDS).setInitialDelay(j, TimeUnit.SECONDS).setConstraints(build).setInputData(build2).build());
    }
}

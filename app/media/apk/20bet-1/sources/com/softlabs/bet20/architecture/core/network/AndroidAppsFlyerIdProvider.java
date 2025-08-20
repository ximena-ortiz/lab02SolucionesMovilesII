package com.softlabs.bet20.architecture.core.network;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import com.softlabs.network.domain.provider.AppsFlyerIdProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AndroidAppsFlyerIdProvider.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/AndroidAppsFlyerIdProvider;", "Lcom/softlabs/network/domain/provider/AppsFlyerIdProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getAppsFlyerId", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AndroidAppsFlyerIdProvider implements AppsFlyerIdProvider {
    public static final int $stable = 8;
    private final Context context;

    public AndroidAppsFlyerIdProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.softlabs.network.domain.provider.AppsFlyerIdProvider
    public String getAppsFlyerId() {
        String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(this.context);
        return appsFlyerUID == null ? "" : appsFlyerUID;
    }
}

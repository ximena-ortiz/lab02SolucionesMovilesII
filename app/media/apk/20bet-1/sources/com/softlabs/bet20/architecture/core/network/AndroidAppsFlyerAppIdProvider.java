package com.softlabs.bet20.architecture.core.network;

import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.network.domain.provider.AppsFlyerAppIdProvider;
import kotlin.Metadata;
/* compiled from: AndroidAppsFlyerAppIdProvider.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/AndroidAppsFlyerAppIdProvider;", "Lcom/softlabs/network/domain/provider/AppsFlyerAppIdProvider;", "()V", "getAppsFlyerAppId", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AndroidAppsFlyerAppIdProvider implements AppsFlyerAppIdProvider {
    public static final int $stable = 0;

    @Override // com.softlabs.network.domain.provider.AppsFlyerAppIdProvider
    public String getAppsFlyerAppId() {
        return EnvironmentControl.Companion.getCurrentEnvironment().getAppsFlyerAppId();
    }
}

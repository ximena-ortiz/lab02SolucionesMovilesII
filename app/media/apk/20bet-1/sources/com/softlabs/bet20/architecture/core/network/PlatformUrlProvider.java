package com.softlabs.bet20.architecture.core.network;

import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.core.domain.provider.BaseUrlProvider;
import kotlin.Metadata;
/* compiled from: PlatformUrlProvider.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/PlatformUrlProvider;", "Lcom/softlabs/core/domain/provider/BaseUrlProvider;", "()V", "url", "", "getUrl", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PlatformUrlProvider implements BaseUrlProvider {
    public static final int $stable = 8;
    private String url;

    @Override // com.softlabs.core.domain.provider.BaseUrlProvider
    public String getUrl() {
        String platformUrl = EnvironmentControl.Companion.getPlatformUrl();
        this.url = platformUrl;
        return platformUrl == null ? "" : platformUrl;
    }
}

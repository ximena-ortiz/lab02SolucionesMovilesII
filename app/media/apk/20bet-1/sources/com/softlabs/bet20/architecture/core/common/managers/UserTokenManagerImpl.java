package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
/* compiled from: TokenManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/UserTokenManagerImpl;", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "saveUserTokenUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/SaveUserTokenUseCase;", "appDispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/bet20/architecture/core/common/managers/SaveUserTokenUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;Lcom/softlabs/preferences/AppPrefs;)V", "clearToken", "", "getToken", "", "saveToken", "newToken", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserTokenManagerImpl implements UserTokenManager {
    public static final int $stable = 8;
    private final AppDispatchers appDispatchers;
    private final AppPrefs appPrefs;
    private final SaveUserTokenUseCase saveUserTokenUseCase;

    public UserTokenManagerImpl(SaveUserTokenUseCase saveUserTokenUseCase, AppDispatchers appDispatchers, AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(saveUserTokenUseCase, "saveUserTokenUseCase");
        Intrinsics.checkNotNullParameter(appDispatchers, "appDispatchers");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.saveUserTokenUseCase = saveUserTokenUseCase;
        this.appDispatchers = appDispatchers;
        this.appPrefs = appPrefs;
    }

    @Override // com.softlabs.network.domain.provider.UserTokenManager
    public String getToken() {
        return this.appPrefs.getUserToken().get();
    }

    @Override // com.softlabs.network.domain.provider.UserTokenManager
    public void saveToken(String newToken) {
        Intrinsics.checkNotNullParameter(newToken, "newToken");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.appDispatchers.getIo()), null, null, new UserTokenManagerImpl$saveToken$1(this, newToken, null), 3, null);
    }

    @Override // com.softlabs.network.domain.provider.UserTokenManager
    public void clearToken() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.appDispatchers.getIo()), null, null, new UserTokenManagerImpl$clearToken$1(this, null), 3, null);
    }
}

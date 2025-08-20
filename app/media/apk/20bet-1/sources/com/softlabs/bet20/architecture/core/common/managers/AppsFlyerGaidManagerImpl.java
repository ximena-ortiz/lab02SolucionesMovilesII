package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.domain.provider.AppsFlyerGaidManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
/* compiled from: AppsFlyerGaidManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/AppsFlyerGaidManagerImpl;", "Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;", "saveAppsFlyerGaidUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/SaveAppsFlyerGaidUseCase;", "getAppsFlyerGaidUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/GetAppsFlyerGaidUseCase;", "appDispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/core/common/managers/SaveAppsFlyerGaidUseCase;Lcom/softlabs/bet20/architecture/core/common/managers/GetAppsFlyerGaidUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "getGaid", "", "saveGaid", "", "gaid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerGaidManagerImpl implements AppsFlyerGaidManager {
    public static final int $stable = 8;
    private final AppDispatchers appDispatchers;
    private final GetAppsFlyerGaidUseCase getAppsFlyerGaidUseCase;
    private final SaveAppsFlyerGaidUseCase saveAppsFlyerGaidUseCase;

    public AppsFlyerGaidManagerImpl(SaveAppsFlyerGaidUseCase saveAppsFlyerGaidUseCase, GetAppsFlyerGaidUseCase getAppsFlyerGaidUseCase, AppDispatchers appDispatchers) {
        Intrinsics.checkNotNullParameter(saveAppsFlyerGaidUseCase, "saveAppsFlyerGaidUseCase");
        Intrinsics.checkNotNullParameter(getAppsFlyerGaidUseCase, "getAppsFlyerGaidUseCase");
        Intrinsics.checkNotNullParameter(appDispatchers, "appDispatchers");
        this.saveAppsFlyerGaidUseCase = saveAppsFlyerGaidUseCase;
        this.getAppsFlyerGaidUseCase = getAppsFlyerGaidUseCase;
        this.appDispatchers = appDispatchers;
    }

    @Override // com.softlabs.network.domain.provider.AppsFlyerGaidManager
    public String getGaid() {
        return (String) BuildersKt.runBlocking(this.appDispatchers.getIo(), new AppsFlyerGaidManagerImpl$getGaid$1(this, null));
    }

    @Override // com.softlabs.network.domain.provider.AppsFlyerGaidManager
    public Object saveGaid(String str, Continuation<? super Unit> continuation) {
        Object execute = this.saveAppsFlyerGaidUseCase.execute(str, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}

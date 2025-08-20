package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.bet20.architecture.features.appsFlyer.domain.AppsFlyerSetCustomerUserIdUseCase;
import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TokenManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/SaveUserTokenUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "appsFlyerSetCustomerUserIdUseCase", "Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerSetCustomerUserIdUseCase;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerSetCustomerUserIdUseCase;)V", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SaveUserTokenUseCase implements UseCase<String, Unit> {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final AppsFlyerSetCustomerUserIdUseCase appsFlyerSetCustomerUserIdUseCase;

    public SaveUserTokenUseCase(AppPrefs appPrefs, AppsFlyerSetCustomerUserIdUseCase appsFlyerSetCustomerUserIdUseCase) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(appsFlyerSetCustomerUserIdUseCase, "appsFlyerSetCustomerUserIdUseCase");
        this.appPrefs = appPrefs;
        this.appsFlyerSetCustomerUserIdUseCase = appsFlyerSetCustomerUserIdUseCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase$execute$1 r0 = (com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase$execute$1 r0 = new com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.preferences.AppPrefs r6 = r4.appPrefs
            com.fredporciuncula.flow.preferences.Preference r6 = r6.getUserToken()
            r6.set(r5)
            com.softlabs.bet20.architecture.features.appsFlyer.domain.AppsFlyerSetCustomerUserIdUseCase r6 = r4.appsFlyerSetCustomerUserIdUseCase
            r0.label = r3
            java.lang.Object r5 = r6.execute(r5, r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase.execute(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserAlreadyCreatePinUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyCreatePinUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/preferences/AppPrefs;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserAlreadyCreatePinUseCase implements UseCase<Unit, Boolean> {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;

    public UserAlreadyCreatePinUseCase(AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.appPrefs = appPrefs;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super Boolean> continuation) {
        String str = this.appPrefs.getPrivateKey().get();
        boolean z = false;
        if (!(str == null || str.length() == 0)) {
            String str2 = this.appPrefs.getPublicKey().get();
            if (!(str2 == null || str2.length() == 0)) {
                z = true;
            }
        }
        return Boxing.boxBoolean(z);
    }
}

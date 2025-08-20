package com.softlabs.userinfo.domain.user.domain.userCurrencyCode;

import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserCurrencyCodeManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/SaveUserCurrencyCodeUseCaseImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/SaveUserCurrencyCodeUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/preferences/AppPrefs;)V", "oldValue", "", "execute", "", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveUserCurrencyCodeUseCaseImpl implements SaveUserCurrencyCodeUseCase {
    private final AppPrefs appPrefs;
    private String oldValue;

    public SaveUserCurrencyCodeUseCaseImpl(AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.appPrefs = appPrefs;
        this.oldValue = "";
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(String str, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(str, this.oldValue)) {
            this.appPrefs.getUserCurrencyCode().set(str);
            this.oldValue = str;
        }
        return Unit.INSTANCE;
    }
}

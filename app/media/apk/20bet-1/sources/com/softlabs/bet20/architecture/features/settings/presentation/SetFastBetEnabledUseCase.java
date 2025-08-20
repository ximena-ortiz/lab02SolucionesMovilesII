package com.softlabs.bet20.architecture.features.settings.presentation;

import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.core.domain.UseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SetFastBetEnabledUseCase.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/presentation/SetFastBetEnabledUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "(Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;)V", "execute", "input", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SetFastBetEnabledUseCase implements UseCase<Boolean, Boolean> {
    public static final int $stable = 8;
    private final SettingsUseCase settingsUseCase;

    public SetFastBetEnabledUseCase(SettingsUseCase settingsUseCase) {
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        this.settingsUseCase = settingsUseCase;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Boolean bool, Continuation<? super Boolean> continuation) {
        return execute(bool.booleanValue(), continuation);
    }

    public Object execute(boolean z, Continuation<? super Boolean> continuation) {
        this.settingsUseCase.setFastBetEnabled(z);
        return Boxing.boxBoolean(z);
    }
}

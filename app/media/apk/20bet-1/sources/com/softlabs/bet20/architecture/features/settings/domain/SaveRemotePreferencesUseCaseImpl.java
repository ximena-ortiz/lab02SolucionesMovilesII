package com.softlabs.bet20.architecture.features.settings.domain;

import com.softlabs.bet20.architecture.features.settings.data.SettingsRepository;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RemoteSettingsUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/domain/SaveRemotePreferencesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/settings/domain/SaveRemotePreferencesUseCase;", "settingsRepository", "Lcom/softlabs/bet20/architecture/features/settings/data/SettingsRepository;", "(Lcom/softlabs/bet20/architecture/features/settings/data/SettingsRepository;)V", "execute", "", "input", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "(Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveRemotePreferencesUseCaseImpl implements SaveRemotePreferencesUseCase {
    public static final int $stable = 8;
    private final SettingsRepository settingsRepository;

    public SaveRemotePreferencesUseCaseImpl(SettingsRepository settingsRepository) {
        Intrinsics.checkNotNullParameter(settingsRepository, "settingsRepository");
        this.settingsRepository = settingsRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(UserRemotePreferences userRemotePreferences, Continuation<? super Boolean> continuation) {
        return this.settingsRepository.savePreferences(userRemotePreferences, continuation);
    }
}

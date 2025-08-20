package com.softlabs.bet20.architecture.features.language.presentation;

import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
/* compiled from: LanguageViewModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/presentation/LanguageViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "(Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;)V", "getLang", "", "ignoreSavedLanguage", "", "lang", "", "getPreviousLanguage", "saveLanguage", Device.JsonKeys.LOCALE, "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final SettingsUseCase settingsUseCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguageViewModel(AppLanguageManager appLanguageManager, SettingsUseCase settingsUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        this.appLanguageManager = appLanguageManager;
        this.settingsUseCase = settingsUseCase;
    }

    public final void saveLanguage(String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.settingsUseCase.saveLanguage(locale);
    }

    public final String getPreviousLanguage() {
        return this.settingsUseCase.getSavedLanguage();
    }

    public final void getLang(boolean z, String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LanguageViewModel$getLang$1(this, z, lang, null), 3, null);
    }
}

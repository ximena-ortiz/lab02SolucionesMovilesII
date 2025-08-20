package com.softlabs.bet20.architecture.features.fullEvent.utils;

import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConstGroupNameTranslations.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0005"}, d2 = {"getMainGroupTranslatedName", "", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "getOthersGroupTranslatedName", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ConstGroupNameTranslationsKt {
    public static final String getOthersGroupTranslatedName(AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        return AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "db column_._backoffice_._others", false, 2, null);
    }

    public static final String getMainGroupTranslatedName(AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        return AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "db column_._backoffice_._main", false, 2, null);
    }
}

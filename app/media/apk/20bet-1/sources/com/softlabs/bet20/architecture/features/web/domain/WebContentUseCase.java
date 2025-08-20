package com.softlabs.bet20.architecture.features.web.domain;

import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.web.data.WebContentRepository;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WebContentUseCase.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ:\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\fH\u0002J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/domain/WebContentUseCase;", "", "webContentRepository", "Lcom/softlabs/bet20/architecture/features/web/data/WebContentRepository;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "userCurrencyCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "(Lcom/softlabs/bet20/architecture/features/web/data/WebContentRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;)V", "createCashUrl", "", "userId", "sessionId", "merchantId", "paymentType", "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "currency", "bonus", "getCashInfo", "Lcom/softlabs/bet20/architecture/features/web/domain/PaymentSessionStatus;", "(Lcom/softlabs/bet20/architecture/features/web/domain/CashType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WebContentUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final AppTranslationsManager appTranslationsManager;
    private final UserCurrencyCodeManager userCurrencyCodeManager;
    private final WebContentRepository webContentRepository;

    public WebContentUseCase(WebContentRepository webContentRepository, AppLanguageManager appLanguageManager, UserCurrencyCodeManager userCurrencyCodeManager, AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(webContentRepository, "webContentRepository");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(userCurrencyCodeManager, "userCurrencyCodeManager");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        this.webContentRepository = webContentRepository;
        this.appLanguageManager = appLanguageManager;
        this.userCurrencyCodeManager = userCurrencyCodeManager;
        this.appTranslationsManager = appTranslationsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCashInfo(com.softlabs.bet20.architecture.features.web.domain.CashType r19, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.web.domain.PaymentSessionStatus> r20) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.web.domain.WebContentUseCase.getCashInfo(com.softlabs.bet20.architecture.features.web.domain.CashType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ String createCashUrl$default(WebContentUseCase webContentUseCase, String str, String str2, String str3, CashType cashType, String str4, String str5, int i, Object obj) {
        if ((i & 32) != 0) {
            str5 = "";
        }
        return webContentUseCase.createCashUrl(str, str2, str3, cashType, str4, str5);
    }

    private final String createCashUrl(String str, String str2, String str3, CashType cashType, String str4, String str5) {
        String lang = this.appLanguageManager.getCurrentAppLanguageSynchronously().getLang();
        String str6 = EnvironmentControl.Companion.getMainUrl() + lang + "/mobile-app/label-page/terms";
        String str7 = EnvironmentControl.Companion.getMainUrl() + "cabinet/deposit";
        return EnvironmentControl.Companion.getCashHostUrl() + "?userId=" + str + "&sessionId=" + str2 + "&merchantId=" + str3 + "&paymentType=" + cashType.getNameType() + "&currency=" + str4 + "&bonus=" + str5 + "&language=" + lang + "&termsUrl=" + str6 + "&platform=20bet&host=" + str7;
    }
}

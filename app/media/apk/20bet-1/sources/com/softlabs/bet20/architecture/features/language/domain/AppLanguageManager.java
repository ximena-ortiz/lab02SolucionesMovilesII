package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.core.data.models.ApplicationLanguageData;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: AppLanguageManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0004H&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0004H&J\u001e\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "", "languageFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "getLanguageFlow", "()Lkotlinx/coroutines/flow/Flow;", "changeAppLanguage", "", "ignoreSavedLanguage", "", "lang", "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentAppLanguageSynchronously", "getCurrentAppLocaleSynchronously", "Ljava/util/Locale;", "getDefaultAppLanguage", "getSavedOrDevicesLanguage", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface AppLanguageManager {
    Object changeAppLanguage(boolean z, String str, Continuation<? super Unit> continuation);

    ApplicationLanguageData getCurrentAppLanguageSynchronously();

    Locale getCurrentAppLocaleSynchronously();

    ApplicationLanguageData getDefaultAppLanguage();

    Flow<ApplicationLanguageData> getLanguageFlow();

    String getSavedOrDevicesLanguage(boolean z, String str);

    /* compiled from: AppLanguageManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object changeAppLanguage$default(AppLanguageManager appLanguageManager, boolean z, String str, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                return appLanguageManager.changeAppLanguage(z, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeAppLanguage");
        }

        public static /* synthetic */ String getSavedOrDevicesLanguage$default(AppLanguageManager appLanguageManager, boolean z, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                return appLanguageManager.getSavedOrDevicesLanguage(z, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSavedOrDevicesLanguage");
        }
    }
}

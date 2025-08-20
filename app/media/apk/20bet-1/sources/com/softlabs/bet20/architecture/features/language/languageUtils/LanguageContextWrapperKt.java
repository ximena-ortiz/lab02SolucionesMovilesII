package com.softlabs.bet20.architecture.features.language.languageUtils;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LanguageContextWrapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"wrapContext", "Lcom/softlabs/bet20/architecture/features/language/languageUtils/LanguageContextWrapper;", "context", "Landroid/content/Context;", "newLocale", "Ljava/util/Locale;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageContextWrapperKt {
    public static final LanguageContextWrapper wrapContext(LanguageContextWrapper languageContextWrapper, Context context, Locale locale) {
        Intrinsics.checkNotNullParameter(languageContextWrapper, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return new LanguageContextWrapper(createConfigurationContext);
    }
}

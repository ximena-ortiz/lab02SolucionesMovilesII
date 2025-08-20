package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import okhttp3.Response;
import retrofit2.HttpException;
/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", SentryEvent.JsonKeys.EXCEPTION, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerConversionUseCase$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ AppsFlyerConversionUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerConversionUseCase$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, AppsFlyerConversionUseCase appsFlyerConversionUseCase) {
        super(key);
        this.this$0 = appsFlyerConversionUseCase;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        String str;
        AppsFlyerPropertiesUseCase appsFlyerPropertiesUseCase;
        Response raw;
        if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            if (httpException.code() == 307) {
                retrofit2.Response<?> response = httpException.response();
                if (response == null || (raw = response.raw()) == null) {
                    str = null;
                } else {
                    Intrinsics.checkNotNull(raw);
                    str = Response.header$default(raw, FirebaseAnalytics.Param.LOCATION, null, 2, null);
                }
                String substringAfter$default = str != null ? StringsKt.substringAfter$default(str, "btag=", (String) null, 2, (Object) null) : null;
                if (substringAfter$default == null) {
                    substringAfter$default = "";
                }
                appsFlyerPropertiesUseCase = this.this$0.propertiesUseCase;
                appsFlyerPropertiesUseCase.saveBtag(substringAfter$default);
            }
        }
    }
}

package com.softlabs.bet20.architecture.core.network;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.appsflyer.AppsFlyerLib;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.network.domain.provider.AppsFlyerGaidManager;
import com.softlabs.network.domain.provider.UserTokenManager;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
/* compiled from: NetworkUtils.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\f0\rH\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a\u001a\u0010\u0011\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a\u001a\u0012\u0010\u001b\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"AUTHORIZATION", "", "BEARER_TOKEN", "HEADER_APPS_FLYER_APP_ID", "HEADER_APPS_FLYER_ID", "HEADER_GAID", SentryBaseEvent.JsonKeys.REQUEST, "Lcom/softlabs/network/retrofit/ApiResult;", ExifInterface.GPS_DIRECTION_TRUE, "emptyListIsNotError", "", "expectedErrorClass", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "(ZLjava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAppsFlyerInterceptors", "Lokhttp3/Request$Builder;", "context", "Landroid/content/Context;", "appsFlyerGaidManager", "Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;", "addBearerTokenInterceptor", "Lokhttp3/OkHttpClient$Builder;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "addChuckerInterceptor", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkUtilsKt {
    private static final String AUTHORIZATION = "Authorization";
    private static final String BEARER_TOKEN = "Bearer %s";
    private static final String HEADER_APPS_FLYER_APP_ID = "X-AppsFlyerAppID";
    private static final String HEADER_APPS_FLYER_ID = "X-AppsFlyerID";
    private static final String HEADER_GAID = "X-GAID";

    public static final OkHttpClient.Builder addChuckerInterceptor(OkHttpClient.Builder builder, Context context) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return builder;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085 A[Catch: HttpException -> 0x0036, Exception -> 0x015e, CancellationException -> 0x0184, TryCatch #2 {HttpException -> 0x0036, blocks: (B:12:0x002d, B:23:0x0059, B:26:0x0065, B:31:0x007d, B:33:0x0085, B:35:0x008b, B:38:0x0092, B:41:0x009a, B:42:0x00a7, B:44:0x00ad, B:46:0x00b3, B:49:0x00bb, B:52:0x00c2, B:54:0x00c8, B:55:0x00d7, B:57:0x00f7, B:60:0x00fd, B:68:0x011b, B:70:0x0123, B:63:0x0104, B:65:0x010c, B:71:0x012e, B:76:0x0137, B:79:0x013c), top: B:110:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad A[Catch: HttpException -> 0x0036, Exception -> 0x015e, CancellationException -> 0x0184, TryCatch #2 {HttpException -> 0x0036, blocks: (B:12:0x002d, B:23:0x0059, B:26:0x0065, B:31:0x007d, B:33:0x0085, B:35:0x008b, B:38:0x0092, B:41:0x009a, B:42:0x00a7, B:44:0x00ad, B:46:0x00b3, B:49:0x00bb, B:52:0x00c2, B:54:0x00c8, B:55:0x00d7, B:57:0x00f7, B:60:0x00fd, B:68:0x011b, B:70:0x0123, B:63:0x0104, B:65:0x010c, B:71:0x012e, B:76:0x0137, B:79:0x013c), top: B:110:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7 A[Catch: HttpException -> 0x0036, Exception -> 0x015e, CancellationException -> 0x0184, TryCatch #2 {HttpException -> 0x0036, blocks: (B:12:0x002d, B:23:0x0059, B:26:0x0065, B:31:0x007d, B:33:0x0085, B:35:0x008b, B:38:0x0092, B:41:0x009a, B:42:0x00a7, B:44:0x00ad, B:46:0x00b3, B:49:0x00bb, B:52:0x00c2, B:54:0x00c8, B:55:0x00d7, B:57:0x00f7, B:60:0x00fd, B:68:0x011b, B:70:0x0123, B:63:0x0104, B:65:0x010c, B:71:0x012e, B:76:0x0137, B:79:0x013c), top: B:110:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fd A[Catch: HttpException -> 0x0036, Exception -> 0x015e, CancellationException -> 0x0184, TryCatch #2 {HttpException -> 0x0036, blocks: (B:12:0x002d, B:23:0x0059, B:26:0x0065, B:31:0x007d, B:33:0x0085, B:35:0x008b, B:38:0x0092, B:41:0x009a, B:42:0x00a7, B:44:0x00ad, B:46:0x00b3, B:49:0x00bb, B:52:0x00c2, B:54:0x00c8, B:55:0x00d7, B:57:0x00f7, B:60:0x00fd, B:68:0x011b, B:70:0x0123, B:63:0x0104, B:65:0x010c, B:71:0x012e, B:76:0x0137, B:79:0x013c), top: B:110:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object request(boolean r29, java.lang.Object r30, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.core.network.BaseResponse<T>>, ? extends java.lang.Object> r31, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<? extends T>> r32) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.network.NetworkUtilsKt.request(boolean, java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[Catch: Exception -> 0x0119, CancellationException -> 0x013f, HttpException -> 0x015b, TryCatch #2 {CancellationException -> 0x013f, HttpException -> 0x015b, Exception -> 0x0119, blocks: (B:3:0x0002, B:6:0x0018, B:11:0x0030, B:13:0x0038, B:15:0x003e, B:18:0x0045, B:21:0x004d, B:22:0x005a, B:24:0x0060, B:26:0x0066, B:29:0x006e, B:32:0x0075, B:34:0x007b, B:35:0x008b, B:37:0x00ab, B:40:0x00b1, B:51:0x00e5, B:48:0x00d2, B:50:0x00da, B:43:0x00bb, B:45:0x00c3, B:52:0x00e9, B:57:0x00f2, B:61:0x00f8), top: B:89:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1 A[Catch: Exception -> 0x0119, CancellationException -> 0x013f, HttpException -> 0x015b, TryCatch #2 {CancellationException -> 0x013f, HttpException -> 0x015b, Exception -> 0x0119, blocks: (B:3:0x0002, B:6:0x0018, B:11:0x0030, B:13:0x0038, B:15:0x003e, B:18:0x0045, B:21:0x004d, B:22:0x005a, B:24:0x0060, B:26:0x0066, B:29:0x006e, B:32:0x0075, B:34:0x007b, B:35:0x008b, B:37:0x00ab, B:40:0x00b1, B:51:0x00e5, B:48:0x00d2, B:50:0x00da, B:43:0x00bb, B:45:0x00c3, B:52:0x00e9, B:57:0x00f2, B:61:0x00f8), top: B:89:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final <T> java.lang.Object request$$forInline(boolean r28, java.lang.Object r29, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.core.network.BaseResponse<T>>, ? extends java.lang.Object> r30, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<? extends T>> r31) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.network.NetworkUtilsKt.request$$forInline(boolean, java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0 A[Catch: Exception -> 0x0109, CancellationException -> 0x012f, HttpException -> 0x014b, TryCatch #2 {CancellationException -> 0x012f, HttpException -> 0x014b, Exception -> 0x0109, blocks: (B:11:0x0014, B:14:0x002a, B:19:0x0042, B:21:0x004a, B:23:0x0050, B:26:0x0057, B:29:0x005f, B:30:0x006c, B:32:0x0072, B:34:0x0078, B:37:0x0080, B:40:0x0087, B:42:0x008d, B:43:0x009c, B:45:0x00b0, B:48:0x00b6, B:56:0x00d0, B:58:0x00d8, B:51:0x00bd, B:53:0x00c5, B:59:0x00de, B:64:0x00e9, B:68:0x00ef), top: B:97:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[Catch: Exception -> 0x0109, CancellationException -> 0x012f, HttpException -> 0x014b, TryCatch #2 {CancellationException -> 0x012f, HttpException -> 0x014b, Exception -> 0x0109, blocks: (B:11:0x0014, B:14:0x002a, B:19:0x0042, B:21:0x004a, B:23:0x0050, B:26:0x0057, B:29:0x005f, B:30:0x006c, B:32:0x0072, B:34:0x0078, B:37:0x0080, B:40:0x0087, B:42:0x008d, B:43:0x009c, B:45:0x00b0, B:48:0x00b6, B:56:0x00d0, B:58:0x00d8, B:51:0x00bd, B:53:0x00c5, B:59:0x00de, B:64:0x00e9, B:68:0x00ef), top: B:97:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object request$default(boolean r29, java.lang.Object r30, kotlin.jvm.functions.Function1 r31, kotlin.coroutines.Continuation r32, int r33, java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.network.NetworkUtilsKt.request$default(boolean, java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation, int, java.lang.Object):java.lang.Object");
    }

    public static final OkHttpClient.Builder addBearerTokenInterceptor(OkHttpClient.Builder builder, final UserTokenManager userTokenManager) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        builder.addInterceptor(new Interceptor() { // from class: com.softlabs.bet20.architecture.core.network.NetworkUtilsKt$addBearerTokenInterceptor$1$interceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder newBuilder = chain.request().newBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("Bearer %s", Arrays.copyOf(new Object[]{UserTokenManager.this.getToken()}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                return chain.proceed(newBuilder.addHeader("Authorization", format).build());
            }
        });
        return builder;
    }

    public static final Request.Builder addAppsFlyerInterceptors(Request.Builder builder, Context context, AppsFlyerGaidManager appsFlyerGaidManager) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appsFlyerGaidManager, "appsFlyerGaidManager");
        Request.Builder addHeader = builder.addHeader(HEADER_GAID, appsFlyerGaidManager.getGaid());
        String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(context);
        if (appsFlyerUID == null) {
            appsFlyerUID = "";
        }
        addHeader.addHeader(HEADER_APPS_FLYER_ID, appsFlyerUID).addHeader(HEADER_APPS_FLYER_APP_ID, EnvironmentControl.Companion.getCurrentEnvironment().getAppsFlyerAppId()).build();
        return builder;
    }
}

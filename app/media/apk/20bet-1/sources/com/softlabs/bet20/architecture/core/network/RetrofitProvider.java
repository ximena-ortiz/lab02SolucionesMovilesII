package com.softlabs.bet20.architecture.core.network;

import android.content.Context;
import android.provider.Settings;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.network.domain.provider.AppsFlyerGaidManager;
import com.softlabs.network.domain.provider.UserTokenManager;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
/* compiled from: RetrofitProvider.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "appsFlyerGaidManager", "Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;", "(Landroid/content/Context;Lcom/google/gson/Gson;Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;)V", "retrofitPlatform", "Lretrofit2/Retrofit;", "getRetrofitPlatform", "()Lretrofit2/Retrofit;", "setRetrofitPlatform", "(Lretrofit2/Retrofit;)V", "retrofitSecure", "getRetrofitSecure", "setRetrofitSecure", "retrofitSite", "getRetrofitSite", "setRetrofitSite", TtmlNode.START, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RetrofitProvider {
    public static final int $stable = 8;
    private final AppsFlyerGaidManager appsFlyerGaidManager;
    private final Context context;
    private final Gson gson;
    public Retrofit retrofitPlatform;
    public Retrofit retrofitSecure;
    public Retrofit retrofitSite;
    private final UserTokenManager userTokenManager;

    public RetrofitProvider(Context context, Gson gson, UserTokenManager userTokenManager, AppsFlyerGaidManager appsFlyerGaidManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(appsFlyerGaidManager, "appsFlyerGaidManager");
        this.context = context;
        this.gson = gson;
        this.userTokenManager = userTokenManager;
        this.appsFlyerGaidManager = appsFlyerGaidManager;
        start();
    }

    public final Retrofit getRetrofitPlatform() {
        Retrofit retrofit = this.retrofitPlatform;
        if (retrofit != null) {
            return retrofit;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retrofitPlatform");
        return null;
    }

    public final void setRetrofitPlatform(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "<set-?>");
        this.retrofitPlatform = retrofit;
    }

    public final Retrofit getRetrofitSite() {
        Retrofit retrofit = this.retrofitSite;
        if (retrofit != null) {
            return retrofit;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retrofitSite");
        return null;
    }

    public final void setRetrofitSite(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "<set-?>");
        this.retrofitSite = retrofit;
    }

    public final Retrofit getRetrofitSecure() {
        Retrofit retrofit = this.retrofitSecure;
        if (retrofit != null) {
            return retrofit;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retrofitSecure");
        return null;
    }

    public final void setRetrofitSecure(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "<set-?>");
        this.retrofitSecure = retrofit;
    }

    public final void start() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        HttpLoggingInterceptor httpLoggingInterceptor2 = httpLoggingInterceptor;
        NetworkUtilsKt.addChuckerInterceptor(builder.addInterceptor(httpLoggingInterceptor2), this.context);
        builder.addNetworkInterceptor(new Interceptor() { // from class: com.softlabs.bet20.architecture.core.network.RetrofitProvider$start$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Context context;
                Context context2;
                AppsFlyerGaidManager appsFlyerGaidManager;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder addHeader = chain.request().newBuilder().addHeader("User-Agent", "com.softlabs.bet20-Android@1.19.1.223524");
                context = RetrofitProvider.this.context;
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Request.Builder addHeader2 = addHeader.addHeader(GlobalKt.HEADER_DEVICE_ID, string);
                context2 = RetrofitProvider.this.context;
                appsFlyerGaidManager = RetrofitProvider.this.appsFlyerGaidManager;
                return chain.proceed(NetworkUtilsKt.addAppsFlyerInterceptors(addHeader2, context2, appsFlyerGaidManager).build());
            }
        }).connectTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).build();
        Retrofit.Builder builder2 = new Retrofit.Builder();
        String platformUrl = EnvironmentControl.Companion.getPlatformUrl();
        Retrofit build = builder2.baseUrl(platformUrl + "api/").addConverterFactory(GsonConverterFactory.create(this.gson)).client(builder.build()).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        setRetrofitPlatform(build);
        Retrofit build2 = new Retrofit.Builder().baseUrl(EnvironmentControl.Companion.getMainUrl()).addConverterFactory(GsonConverterFactory.create(this.gson)).client(builder.build()).build();
        Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
        setRetrofitSite(build2);
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
        OkHttpClient build3 = NetworkUtilsKt.addChuckerInterceptor(new OkHttpClient.Builder(), this.context).addInterceptor(new Interceptor() { // from class: com.softlabs.bet20.architecture.core.network.RetrofitProvider$start$client$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                UserTokenManager userTokenManager;
                Context context;
                Context context2;
                AppsFlyerGaidManager appsFlyerGaidManager;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder newBuilder = chain.request().newBuilder();
                userTokenManager = RetrofitProvider.this.userTokenManager;
                String token = userTokenManager.getToken();
                Request.Builder addHeader = newBuilder.addHeader("Authorization", "Bearer " + token);
                context = RetrofitProvider.this.context;
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Request.Builder addHeader2 = addHeader.addHeader(GlobalKt.HEADER_DEVICE_ID, string).addHeader("User-Agent", "com.softlabs.bet20-Android@1.19.1.223524");
                context2 = RetrofitProvider.this.context;
                appsFlyerGaidManager = RetrofitProvider.this.appsFlyerGaidManager;
                return chain.proceed(NetworkUtilsKt.addAppsFlyerInterceptors(addHeader2, context2, appsFlyerGaidManager).build());
            }
        }).connectTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).addInterceptor(httpLoggingInterceptor2).build();
        Retrofit.Builder builder3 = new Retrofit.Builder();
        String platformUrl2 = EnvironmentControl.Companion.getPlatformUrl();
        Retrofit build4 = builder3.baseUrl(platformUrl2 + "api/").client(build3).addConverterFactory(GsonConverterFactory.create(this.gson)).build();
        Intrinsics.checkNotNullExpressionValue(build4, "build(...)");
        setRetrofitSecure(build4);
    }
}

package com.softlabs.network.api.language;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.language.SupportedLanguage;
import com.softlabs.network.model.response.language.Translations;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* compiled from: LanguageApi.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/network/api/language/LanguageApi;", "Lcom/softlabs/network/Api;", "loadAppTranslation", "Lretrofit2/Response;", "Lcom/softlabs/network/model/response/language/Translations;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSupportedLanguages", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface LanguageApi extends Api {
    @GET("translation/get")
    Object loadAppTranslation(@Query("lang") String str, Continuation<? super Response<Translations>> continuation);

    @GET("supported-languages/list")
    Object loadSupportedLanguages(Continuation<? super Response<List<SupportedLanguage>>> continuation);
}

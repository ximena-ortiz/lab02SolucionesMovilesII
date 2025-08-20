package com.softlabs.bet20.architecture.features.language.data;

import com.softlabs.network.model.response.language.SupportedLanguage;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
/* compiled from: LanguageRepository.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/data/AppSupportLanguagesRepository;", "", "loadSupportedLanguages", "Lretrofit2/Response;", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface AppSupportLanguagesRepository {
    Object loadSupportedLanguages(Continuation<? super Response<List<SupportedLanguage>>> continuation);
}

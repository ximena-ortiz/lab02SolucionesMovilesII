package com.softlabs.bet20.architecture.features.configuration.data;

import com.softlabs.network.model.response.loginConfiguration.LoginConfigurationResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: LoadLoginConfigurationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/data/LoadLoginConfigurationRepository;", "", "loadLoginConfiguration", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/loginConfiguration/LoginConfigurationResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LoadLoginConfigurationRepository {
    Object loadLoginConfiguration(Continuation<? super ApiResult<LoginConfigurationResponse>> continuation);
}

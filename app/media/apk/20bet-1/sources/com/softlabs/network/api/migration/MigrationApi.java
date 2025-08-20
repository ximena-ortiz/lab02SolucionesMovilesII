package com.softlabs.network.api.migration;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.migration.MigrationRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.migration.DocumentTypesResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
/* compiled from: MigrationApi.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/network/api/migration/MigrationApi;", "Lcom/softlabs/network/Api;", "completeMigration", "Lcom/softlabs/network/model/response/BaseApiResponse;", "", "data", "Lcom/softlabs/network/model/request/migration/MigrationRequest;", "(Lcom/softlabs/network/model/request/migration/MigrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocumentTypes", "Lcom/softlabs/network/model/response/migration/DocumentTypesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface MigrationApi extends Api {
    @POST("v2/user/complete-migration")
    Object completeMigration(@Body MigrationRequest migrationRequest, Continuation<? super BaseApiResponse<Unit>> continuation);

    @GET("v2/registration-document-types/list")
    Object getDocumentTypes(Continuation<? super BaseApiResponse<DocumentTypesResponse>> continuation);
}

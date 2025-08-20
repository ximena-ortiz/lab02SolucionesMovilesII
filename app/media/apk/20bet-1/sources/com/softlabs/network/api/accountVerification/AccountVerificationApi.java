package com.softlabs.network.api.accountVerification;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.accountVerification.RequestUserFile;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.accountVerification.UserDocument;
import com.softlabs.network.model.response.accountVerification.UserDocuments;
import com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
/* compiled from: AccountVerificationApi.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\f\u001a\u00020\rH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0011H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/api/accountVerification/AccountVerificationApi;", "Lcom/softlabs/network/Api;", "loadUserDocuments", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/accountVerification/UserDocuments;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUserUnwatchedDocumentsCount", "Lcom/softlabs/network/model/response/accountVerification/UserUnwatchedDocument;", "resetUserUnwatchedDocumentsCount", "", "sendUserDocument", "Lcom/softlabs/network/model/response/accountVerification/UserDocument;", "userFile", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUserMultiDocument", "userFiles", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AccountVerificationApi extends Api {
    @GET("user/documents/list/v2")
    Object loadUserDocuments(Continuation<? super BaseApiResponse<UserDocuments>> continuation);

    @GET("user/documents/unwatched-changes")
    Object loadUserUnwatchedDocumentsCount(Continuation<? super BaseApiResponse<UserUnwatchedDocument>> continuation);

    @PUT("user/documents/last-seen-unwatched-changes")
    Object resetUserUnwatchedDocumentsCount(Continuation<? super Unit> continuation);

    @POST("user/documents/upload/v2")
    Object sendUserDocument(@Body RequestUserFile requestUserFile, Continuation<? super BaseApiResponse<UserDocument>> continuation);

    @POST("user/documents/upload-multiple/v2")
    Object sendUserMultiDocument(@Body RequestUserFiles requestUserFiles, Continuation<? super BaseApiResponse<UserDocuments>> continuation);
}

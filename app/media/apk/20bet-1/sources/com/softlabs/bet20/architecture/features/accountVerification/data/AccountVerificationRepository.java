package com.softlabs.bet20.architecture.features.accountVerification.data;

import com.softlabs.network.model.request.accountVerification.RequestUserFile;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import com.softlabs.network.model.response.accountVerification.UserDocument;
import com.softlabs.network.model.response.accountVerification.UserDocuments;
import com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: AccountVerificationRepository.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;", "", "loadUserDocuments", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/accountVerification/UserDocuments;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUserUnwatchedDocumentsCount", "Lcom/softlabs/network/model/response/accountVerification/UserUnwatchedDocument;", "resetUserUnwatchedDocumentsCount", "", "sendUserDocument", "Lcom/softlabs/network/model/response/accountVerification/UserDocument;", "userFile", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUserMultiDocument", "userFiles", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface AccountVerificationRepository {
    Object loadUserDocuments(Continuation<? super ApiResult<UserDocuments>> continuation);

    Object loadUserUnwatchedDocumentsCount(Continuation<? super ApiResult<UserUnwatchedDocument>> continuation);

    Object resetUserUnwatchedDocumentsCount(Continuation<? super Unit> continuation);

    Object sendUserDocument(RequestUserFile requestUserFile, Continuation<? super ApiResult<UserDocument>> continuation);

    Object sendUserMultiDocument(RequestUserFiles requestUserFiles, Continuation<? super ApiResult<UserDocuments>> continuation);
}

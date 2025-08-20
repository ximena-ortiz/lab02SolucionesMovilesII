package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.network.model.request.accountVerification.RequestUserFile;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: UserDocumentsManager.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001b\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001aR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentsManager;", "", "userDocumentsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "getUserDocumentsFlow", "()Lkotlinx/coroutines/flow/Flow;", "deleteDocumentById", "", "documentId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDocumentByLocalId", "localDocumentId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDocumentByLocaleAddedDocument", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadDocument", "sendUserDocument", "userFile", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUserMultiDocument", "userFiles", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UserDocumentsManager {
    Object deleteDocumentById(int i, Continuation<? super Unit> continuation);

    Object deleteDocumentByLocalId(String str, Continuation<? super Unit> continuation);

    Object deleteDocumentByLocaleAddedDocument(Continuation<? super Unit> continuation);

    Flow<OperationStatus> getUserDocumentsFlow();

    Object loadDocument(Continuation<? super Unit> continuation);

    Object sendUserDocument(RequestUserFile requestUserFile, Continuation<? super Unit> continuation);

    Object sendUserMultiDocument(RequestUserFiles requestUserFiles, Continuation<? super Unit> continuation);
}

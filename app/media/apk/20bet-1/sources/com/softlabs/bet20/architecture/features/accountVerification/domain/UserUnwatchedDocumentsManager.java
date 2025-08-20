package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: UserUnwatchedDocumentsManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0007\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserUnwatchedDocumentsManager;", "", "userUnwatchedDocumentsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/network/model/response/accountVerification/UserUnwatchedDocument;", "getUserUnwatchedDocumentsFlow", "()Lkotlinx/coroutines/flow/Flow;", "loadUserDocumentsCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetUserDocumentsCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UserUnwatchedDocumentsManager {
    Flow<UserUnwatchedDocument> getUserUnwatchedDocumentsFlow();

    Object loadUserDocumentsCount(Continuation<? super Unit> continuation);

    Object resetUserDocumentsCount(Continuation<? super Unit> continuation);
}

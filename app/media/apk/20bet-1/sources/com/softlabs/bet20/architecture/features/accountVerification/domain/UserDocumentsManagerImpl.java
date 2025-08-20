package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragmentKt;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import com.softlabs.network.model.request.accountVerification.UserFile;
import com.softlabs.network.model.response.accountVerification.UserDocument;
import com.softlabs.network.model.response.accountVerification.UserDocumentItem;
import com.softlabs.network.model.response.accountVerification.UserDocuments;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: UserDocumentsManager.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0019\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u0011\u0010#\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010$J\u0011\u0010%\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010$J\u0019\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0019\u0010*\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010+J#\u0010,\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010.H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010/J#\u00100\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u000101H\u0082@ø\u0001\u0000¢\u0006\u0002\u00102J\u0012\u00103\u001a\b\u0012\u0004\u0012\u00020\u001104*\u00020\u000bH\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentsManagerImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentsManager;", "loadUserDocumentsUseCase", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserDocumentsUseCase;", "sendUserDocumentUseCase", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserDocumentUseCase;", "sendUserMultiDocumentUseCase", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserMultiDocumentUseCase;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserDocumentsUseCase;Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserDocumentUseCase;Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserMultiDocumentUseCase;)V", "_userDocumentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "userDocumentsFlow", "Lkotlinx/coroutines/flow/Flow;", "getUserDocumentsFlow", "()Lkotlinx/coroutines/flow/Flow;", "createDocument", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentDomain;", "uploadName", "", "localeId", "createDocumentAndAddToFlowToFirstPosition", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDocuments", "", "userFiles", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "deleteDocumentById", "documentId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDocumentByLocalId", "localDocumentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDocumentByLocaleAddedDocument", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadDocument", "sendUserDocument", "userFile", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUserMultiDocument", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDocumentData", "sentDocument", "Lcom/softlabs/network/model/response/accountVerification/UserDocument;", "(Ljava/lang/String;Lcom/softlabs/network/model/response/accountVerification/UserDocument;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDocumentsData", "Lcom/softlabs/network/model/response/accountVerification/UserDocuments;", "(Ljava/lang/String;Lcom/softlabs/network/model/response/accountVerification/UserDocuments;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocuments", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserDocumentsManagerImpl implements UserDocumentsManager {
    public static final int $stable = 8;
    private final MutableStateFlow<OperationStatus> _userDocumentsFlow;
    private final LoadUserDocumentsUseCase loadUserDocumentsUseCase;
    private final SendUserDocumentUseCase sendUserDocumentUseCase;
    private final SendUserMultiDocumentUseCase sendUserMultiDocumentUseCase;

    public UserDocumentsManagerImpl(LoadUserDocumentsUseCase loadUserDocumentsUseCase, SendUserDocumentUseCase sendUserDocumentUseCase, SendUserMultiDocumentUseCase sendUserMultiDocumentUseCase) {
        Intrinsics.checkNotNullParameter(loadUserDocumentsUseCase, "loadUserDocumentsUseCase");
        Intrinsics.checkNotNullParameter(sendUserDocumentUseCase, "sendUserDocumentUseCase");
        Intrinsics.checkNotNullParameter(sendUserMultiDocumentUseCase, "sendUserMultiDocumentUseCase");
        this.loadUserDocumentsUseCase = loadUserDocumentsUseCase;
        this.sendUserDocumentUseCase = sendUserDocumentUseCase;
        this.sendUserMultiDocumentUseCase = sendUserMultiDocumentUseCase;
        this._userDocumentsFlow = StateFlowKt.MutableStateFlow(OperationStatus.Loading.INSTANCE);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    public Flow<OperationStatus> getUserDocumentsFlow() {
        return this._userDocumentsFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadDocument(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$loadDocument$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$loadDocument$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$loadDocument$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$loadDocument$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$loadDocument$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus> r2 = r6._userDocumentsFlow
            com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCase r7 = r6.loadUserDocumentsUseCase
            com.softlabs.core.domain.UseCase r7 = (com.softlabs.core.domain.UseCase) r7
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.execute(r5, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r7 = r2.emit(r7, r0)
            if (r7 != r1) goto L5f
            return r1
        L5f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl.loadDocument(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    public Object deleteDocumentById(int i, Continuation<? super Unit> continuation) {
        MutableStateFlow<OperationStatus> mutableStateFlow = this._userDocumentsFlow;
        ArrayList arrayList = new ArrayList();
        for (Object obj : getDocuments(mutableStateFlow.getValue())) {
            Integer id = ((UserDocumentDomain) obj).getId();
            if (id == null || id.intValue() != i) {
                arrayList.add(obj);
            }
        }
        Object emit = mutableStateFlow.emit(new OperationStatus.Success(arrayList), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    public Object deleteDocumentByLocalId(String str, Continuation<? super Unit> continuation) {
        MutableStateFlow<OperationStatus> mutableStateFlow = this._userDocumentsFlow;
        ArrayList arrayList = new ArrayList();
        for (Object obj : getDocuments(mutableStateFlow.getValue())) {
            if (!Intrinsics.areEqual(((UserDocumentDomain) obj).getLocaleId(), str)) {
                arrayList.add(obj);
            }
        }
        Object emit = mutableStateFlow.emit(new OperationStatus.Success(arrayList), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    public Object deleteDocumentByLocaleAddedDocument(Continuation<? super Unit> continuation) {
        MutableStateFlow<OperationStatus> mutableStateFlow = this._userDocumentsFlow;
        ArrayList arrayList = new ArrayList();
        for (Object obj : getDocuments(mutableStateFlow.getValue())) {
            if (!((UserDocumentDomain) obj).getLocalAddedDocument()) {
                arrayList.add(obj);
            }
        }
        Object emit = mutableStateFlow.emit(new OperationStatus.Success(arrayList), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    private final UserDocumentDomain createDocument(String str, String str2) {
        return new UserDocumentDomain(null, str, VerificationStatus.LOADING, AccountVerificationFragmentKt.getCurrentDate(new Date()), true, null, true, 0, str2, 128, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createDocumentAndAddToFlowToFirstPosition(String str, String str2, Continuation<? super Unit> continuation) {
        List<UserDocumentDomain> documents = getDocuments(this._userDocumentsFlow.getValue());
        documents.add(0, createDocument(str, str2));
        Object emit = this._userDocumentsFlow.emit(new OperationStatus.Success(documents), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateDocumentData(String str, UserDocument userDocument, Continuation<? super Unit> continuation) {
        UserDocumentItem item;
        UserDocumentItem item2;
        UserDocumentItem item3;
        UserDocumentItem item4;
        List<UserDocumentDomain> documents = getDocuments(this._userDocumentsFlow.getValue());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(documents, 10));
        for (UserDocumentDomain userDocumentDomain : documents) {
            if (Intrinsics.areEqual(userDocumentDomain.getLocaleId(), str)) {
                String str2 = null;
                Integer id = (userDocument == null || (item4 = userDocument.getItem()) == null) ? null : item4.getId();
                VerificationStatus fromValue = VerificationStatus.Companion.fromValue((userDocument == null || (item3 = userDocument.getItem()) == null) ? VerificationStatus.PENDING.getId() : item3.getStatus());
                if (userDocument != null && (item2 = userDocument.getItem()) != null) {
                    str2 = item2.getUpdatedAt();
                }
                String str3 = str2;
                boolean z = false;
                if (userDocument != null && (item = userDocument.getItem()) != null && item.getStatus() == VerificationStatus.ERROR.getId()) {
                    z = true;
                }
                userDocumentDomain = userDocumentDomain.copy((r20 & 1) != 0 ? userDocumentDomain.id : id, (r20 & 2) != 0 ? userDocumentDomain.uploadName : null, (r20 & 4) != 0 ? userDocumentDomain.status : fromValue, (r20 & 8) != 0 ? userDocumentDomain.updatedAt : str3, (r20 & 16) != 0 ? userDocumentDomain.showLoading : false, (r20 & 32) != 0 ? userDocumentDomain.rejectReason : null, (r20 & 64) != 0 ? userDocumentDomain.localAddedDocument : z, (r20 & 128) != 0 ? userDocumentDomain.loadingProgress : 0, (r20 & 256) != 0 ? userDocumentDomain.localeId : null);
            }
            arrayList.add(userDocumentDomain);
        }
        Object emit = this._userDocumentsFlow.emit(new OperationStatus.Success(arrayList), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateDocumentsData(String str, UserDocuments userDocuments, Continuation<? super Unit> continuation) {
        List<UserDocumentItem> items;
        List<UserDocumentDomain> documents = getDocuments(this._userDocumentsFlow.getValue());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(documents, 10));
        int i = 0;
        for (Object obj : documents) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserDocumentDomain userDocumentDomain = (UserDocumentDomain) obj;
            String localeId = userDocumentDomain.getLocaleId();
            if (Intrinsics.areEqual(localeId, i + str)) {
                UserDocumentItem userDocumentItem = (userDocuments == null || (items = userDocuments.getItems()) == null) ? null : items.get(i);
                userDocumentDomain = userDocumentDomain.copy((r20 & 1) != 0 ? userDocumentDomain.id : userDocumentItem != null ? userDocumentItem.getId() : null, (r20 & 2) != 0 ? userDocumentDomain.uploadName : null, (r20 & 4) != 0 ? userDocumentDomain.status : VerificationStatus.Companion.fromValue(userDocumentItem != null ? userDocumentItem.getStatus() : VerificationStatus.PENDING.getId()), (r20 & 8) != 0 ? userDocumentDomain.updatedAt : userDocumentItem != null ? userDocumentItem.getUpdatedAt() : null, (r20 & 16) != 0 ? userDocumentDomain.showLoading : false, (r20 & 32) != 0 ? userDocumentDomain.rejectReason : userDocumentItem != null ? userDocumentItem.getRejectReason() : null, (r20 & 64) != 0 ? userDocumentDomain.localAddedDocument : userDocumentItem != null && userDocumentItem.getStatus() == VerificationStatus.ERROR.getId(), (r20 & 128) != 0 ? userDocumentDomain.loadingProgress : 0, (r20 & 256) != 0 ? userDocumentDomain.localeId : userDocumentItem != null ? userDocumentItem.getLocaleId() : null);
            }
            arrayList.add(userDocumentDomain);
            i = i2;
        }
        Object emit = this._userDocumentsFlow.emit(new OperationStatus.Success(arrayList), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    private final List<UserDocumentDomain> createDocuments(RequestUserFiles requestUserFiles, String str) {
        List<UserFile> files = requestUserFiles.getFiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
        int i = 0;
        for (Object obj : files) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String name = ((UserFile) obj).getName();
            VerificationStatus verificationStatus = VerificationStatus.LOADING;
            String currentDate = AccountVerificationFragmentKt.getCurrentDate(new Date());
            arrayList.add(new UserDocumentDomain(null, name, verificationStatus, currentDate, true, null, true, 0, i + str, 128, null));
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8 A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendUserDocument(com.softlabs.network.model.request.accountVerification.RequestUserFile r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserDocument$1
            if (r0 == 0) goto L14
            r0 = r11
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserDocument$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserDocument$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserDocument$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserDocument$1
            r0.<init>(r9, r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L59
            if (r2 == r5) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            kotlin.ResultKt.throwOnFailure(r11)
            goto La9
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            java.lang.Object r10 = r0.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl r2 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9a
        L46:
            java.lang.Object r10 = r0.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r0.L$1
            com.softlabs.network.model.request.accountVerification.RequestUserFile r2 = (com.softlabs.network.model.request.accountVerification.RequestUserFile) r2
            java.lang.Object r5 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl r5 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl) r5
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            r10 = r2
            r2 = r5
            goto L81
        L59:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.UUID r11 = java.util.UUID.randomUUID()
            java.lang.String r11 = r11.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            com.softlabs.network.model.request.accountVerification.UserFile r2 = r10.getFile()
            java.lang.String r2 = r2.getName()
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r11
            r0.label = r5
            java.lang.Object r2 = r9.createDocumentAndAddToFlowToFirstPosition(r2, r11, r0)
            if (r2 != r1) goto L80
            return r1
        L80:
            r2 = r9
        L81:
            com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCase r5 = r2.sendUserDocumentUseCase
            com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData r7 = new com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData
            r7.<init>(r10, r11)
            r0.L$0 = r2
            r0.L$1 = r11
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r10 = r5.execute(r7, r0)
            if (r10 != r1) goto L97
            return r1
        L97:
            r8 = r11
            r11 = r10
            r10 = r8
        L9a:
            com.softlabs.network.model.response.accountVerification.UserDocument r11 = (com.softlabs.network.model.response.accountVerification.UserDocument) r11
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r10 = r2.updateDocumentData(r10, r11, r0)
            if (r10 != r1) goto La9
            return r1
        La9:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl.sendUserDocument(com.softlabs.network.model.request.accountVerification.RequestUserFile, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0 A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendUserMultiDocument(com.softlabs.network.model.request.accountVerification.RequestUserFiles r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserMultiDocument$1
            if (r0 == 0) goto L14
            r0 = r13
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserMultiDocument$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserMultiDocument$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserMultiDocument$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl$sendUserMultiDocument$1
            r0.<init>(r11, r13)
        L19:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L5a
            if (r2 == r5) goto L47
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc1
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3a:
            java.lang.Object r12 = r0.L$1
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl r2 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl) r2
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lb2
        L47:
            java.lang.Object r12 = r0.L$2
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r2 = r0.L$1
            com.softlabs.network.model.request.accountVerification.RequestUserFiles r2 = (com.softlabs.network.model.request.accountVerification.RequestUserFiles) r2
            java.lang.Object r5 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl r5 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            r12 = r2
            r2 = r5
            goto L99
        L5a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.UUID r13 = java.util.UUID.randomUUID()
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.util.List r2 = r11.createDocuments(r12, r13)
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus> r7 = r11._userDocumentsFlow
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus$Success r8 = new com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus$Success
            java.util.Collection r2 = (java.util.Collection) r2
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus> r9 = r11._userDocumentsFlow
            java.lang.Object r9 = r9.getValue()
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus r9 = (com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus) r9
            java.util.List r9 = r11.getDocuments(r9)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r2, r9)
            r8.<init>(r2)
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r13
            r0.label = r5
            java.lang.Object r2 = r7.emit(r8, r0)
            if (r2 != r1) goto L98
            return r1
        L98:
            r2 = r11
        L99:
            com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserMultiDocumentUseCase r5 = r2.sendUserMultiDocumentUseCase
            com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentsData r7 = new com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentsData
            r7.<init>(r12, r13)
            r0.L$0 = r2
            r0.L$1 = r13
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r12 = r5.execute(r7, r0)
            if (r12 != r1) goto Laf
            return r1
        Laf:
            r10 = r13
            r13 = r12
            r12 = r10
        Lb2:
            com.softlabs.network.model.response.accountVerification.UserDocuments r13 = (com.softlabs.network.model.response.accountVerification.UserDocuments) r13
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r12 = r2.updateDocumentsData(r12, r13, r0)
            if (r12 != r1) goto Lc1
            return r1
        Lc1:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl.sendUserMultiDocument(com.softlabs.network.model.request.accountVerification.RequestUserFiles, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final List<UserDocumentDomain> getDocuments(OperationStatus operationStatus) {
        if (operationStatus instanceof OperationStatus.Success) {
            return CollectionsKt.toMutableList((Collection) ((OperationStatus.Success) operationStatus).getUserDocuments());
        }
        return new ArrayList();
    }
}

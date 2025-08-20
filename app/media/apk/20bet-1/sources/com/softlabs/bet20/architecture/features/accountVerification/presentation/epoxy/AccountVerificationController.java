package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModel_;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus;
import com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentDomain;
import com.softlabs.bet20.architecture.features.accountVerification.domain.UserItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AccountVerificationController.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/AccountVerificationController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "clickedDocumentItem", "Lkotlin/Function0;", "", "clickedChooseFile", "clickedCancelLoading", "clickedTrash", "Lkotlin/Function2;", "", "", "clickedRefresh", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "buildModels", "data", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AccountVerificationController extends TypedEpoxyController<OperationStatus> {
    public static final int $stable = 0;
    private final Function0<Unit> clickedCancelLoading;
    private final Function0<Unit> clickedChooseFile;
    private final Function0<Unit> clickedDocumentItem;
    private final Function0<Unit> clickedRefresh;
    private final Function2<Integer, String, Unit> clickedTrash;

    public AccountVerificationController() {
        this(null, null, null, null, null, 31, null);
    }

    public /* synthetic */ AccountVerificationController(Function0 function0, Function0 function02, Function0 function03, Function2 function2, Function0 function04, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0, (i & 2) != 0 ? null : function02, (i & 4) != 0 ? null : function03, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : function04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountVerificationController(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function2<? super Integer, ? super String, Unit> function2, Function0<Unit> function04) {
        this.clickedDocumentItem = function0;
        this.clickedChooseFile = function02;
        this.clickedCancelLoading = function03;
        this.clickedTrash = function2;
        this.clickedRefresh = function04;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(OperationStatus data) {
        String localeId;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof OperationStatus.Success) {
            AccountVerificationController accountVerificationController = this;
            UploadDocumentsEpoxyModelModel_ uploadDocumentsEpoxyModelModel_ = new UploadDocumentsEpoxyModelModel_();
            UploadDocumentsEpoxyModelModel_ uploadDocumentsEpoxyModelModel_2 = uploadDocumentsEpoxyModelModel_;
            uploadDocumentsEpoxyModelModel_2.mo6666id((CharSequence) "UPLOAD_DOCUMENTS_ID");
            uploadDocumentsEpoxyModelModel_2.clickUploadAction(this.clickedChooseFile);
            accountVerificationController.add(uploadDocumentsEpoxyModelModel_);
            OperationStatus.Success success = (OperationStatus.Success) data;
            for (UserDocumentDomain userDocumentDomain : success.getUserDocuments()) {
                UserItem userItem = new UserItem(userDocumentDomain.getId(), userDocumentDomain.getLocaleId(), this.clickedTrash);
                if (userDocumentDomain.getId() != null) {
                    localeId = userDocumentDomain.getId().toString();
                } else {
                    localeId = userDocumentDomain.getLocaleId();
                }
                DocumentItemModel_ documentItemModel_ = new DocumentItemModel_();
                DocumentItemModel_ documentItemModel_2 = documentItemModel_;
                documentItemModel_2.mo6654id((CharSequence) "documentItem", localeId);
                documentItemModel_2.title((CharSequence) userDocumentDomain.getUploadName());
                documentItemModel_2.updateAt((CharSequence) userDocumentDomain.getUpdatedAt());
                documentItemModel_2.status(userDocumentDomain.getStatus());
                documentItemModel_2.isShowAnimation(Boolean.valueOf(userDocumentDomain.getShowLoading()));
                documentItemModel_2.clickDocumentItem(this.clickedDocumentItem);
                documentItemModel_2.clickRemoveCircle(this.clickedCancelLoading);
                documentItemModel_2.clickRefreshIcon(this.clickedRefresh);
                documentItemModel_2.clickTrashIcon(userItem);
                documentItemModel_2.clickQuestionIcon(userDocumentDomain.getRejectReason());
                accountVerificationController.add(documentItemModel_);
            }
            if (success.getUserDocuments().isEmpty()) {
                PlaceHolderModel placeHolderModel = new PlaceHolderModel(PlaceHoldersUIData.ACCOUNT_VERIFICATION_PLACEHOLDER, null, null, null, null, null, 62, null);
                PlaceHolderModelWHModel_ placeHolderModelWHModel_ = new PlaceHolderModelWHModel_();
                PlaceHolderModelWHModel_ placeHolderModelWHModel_2 = placeHolderModelWHModel_;
                placeHolderModelWHModel_2.mo6603id((CharSequence) "PLACEHOLDER_EMPTY");
                placeHolderModelWHModel_2.data(placeHolderModel);
                accountVerificationController.add(placeHolderModelWHModel_);
            }
        } else if (data instanceof OperationStatus.Loading) {
            for (int i = 0; i < 11; i++) {
                LoaderDocumentItemModel_ loaderDocumentItemModel_ = new LoaderDocumentItemModel_();
                loaderDocumentItemModel_.mo6662id(new Number[0]);
                add(loaderDocumentItemModel_);
            }
        }
    }
}

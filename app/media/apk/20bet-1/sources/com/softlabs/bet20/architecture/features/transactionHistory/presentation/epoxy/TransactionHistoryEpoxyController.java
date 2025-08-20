package com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy;

import com.airbnb.epoxy.EpoxyController;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModel_;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionHistoryEpoxyController.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u001f\u001a\u00020\u0004H\u0014R0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/epoxy/TransactionHistoryEpoxyController;", "Lcom/airbnb/epoxy/EpoxyController;", "onEmptyClick", "Lkotlin/Function0;", "", "onActionClick", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "value", "", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", "data", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "", "isLoading", "()Z", "setLoading", "(Z)V", "getOnActionClick", "()Lkotlin/jvm/functions/Function1;", "getOnEmptyClick", "()Lkotlin/jvm/functions/Function0;", "type", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "buildModels", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryEpoxyController extends EpoxyController {
    public static final int $stable = 8;
    private List<TransactionHistoryPresentationModel> data;
    private boolean isLoading;
    private final Function1<String, Unit> onActionClick;
    private final Function0<Unit> onEmptyClick;
    private String type;

    public /* synthetic */ TransactionHistoryEpoxyController(Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0, function1);
    }

    public final Function0<Unit> getOnEmptyClick() {
        return this.onEmptyClick;
    }

    public final Function1<String, Unit> getOnActionClick() {
        return this.onActionClick;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransactionHistoryEpoxyController(Function0<Unit> function0, Function1<? super String, Unit> onActionClick) {
        Intrinsics.checkNotNullParameter(onActionClick, "onActionClick");
        this.onEmptyClick = function0;
        this.onActionClick = onActionClick;
        this.data = CollectionsKt.emptyList();
        this.type = "0";
    }

    public final List<TransactionHistoryPresentationModel> getData() {
        return this.data;
    }

    public final void setData(List<TransactionHistoryPresentationModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.data = value;
        setLoading(false);
        requestModelBuild();
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final void setLoading(boolean z) {
        this.isLoading = z;
        if (z) {
            requestModelBuild();
        }
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.type = value;
        setLoading(true);
    }

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        if (this.isLoading) {
            TransactionHistoryEpoxyControllerKt.getLoader(this);
        } else if (this.data.isEmpty()) {
            if (Intrinsics.areEqual(this.type, "0") || Intrinsics.areEqual(this.type, "1")) {
                PlaceHolderModel placeHolderModel = new PlaceHolderModel(PlaceHoldersUIData.TRANSACTION_DEPOSIT_PLACEHOLDER, null, Integer.valueOf((int) R.string.goToDeposit), this.onEmptyClick, null, null, 50, null);
                PlaceHolderModelMHModel_ placeHolderModelMHModel_ = new PlaceHolderModelMHModel_();
                PlaceHolderModelMHModel_ placeHolderModelMHModel_2 = placeHolderModelMHModel_;
                placeHolderModelMHModel_2.mo6596id((CharSequence) "PLACEHOLDER");
                placeHolderModelMHModel_2.data(placeHolderModel);
                add(placeHolderModelMHModel_);
                return;
            }
            PlaceHolderModelMHModel_ placeHolderModelMHModel_3 = new PlaceHolderModelMHModel_();
            PlaceHolderModelMHModel_ placeHolderModelMHModel_4 = placeHolderModelMHModel_3;
            placeHolderModelMHModel_4.mo6596id((CharSequence) "PLACEHOLDER");
            placeHolderModelMHModel_4.data(new PlaceHolderModel(PlaceHoldersUIData.TRANSACTION_DEFAULT_PLACEHOLDER, null, null, null, null, null, 62, null));
            add(placeHolderModelMHModel_3);
        } else {
            for (TransactionHistoryPresentationModel transactionHistoryPresentationModel : this.data) {
                new TransactionHistoryEpoxyModel(false, transactionHistoryPresentationModel, this.onActionClick).id(transactionHistoryPresentationModel.getId()).addTo(this);
            }
        }
    }
}

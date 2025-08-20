package com.softlabs.bet20.architecture.core.common.base;

import androidx.exifinterface.media.ExifInterface;
import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModel_;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BaseEpoxyController.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0014J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u0006\u0010\u0016\u001a\u00020\u000fJ\b\u0010\u0017\u001a\u00020\u000fH\u0002J\u0014\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/base/BaseEpoxyController;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "errorModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "emptyModel", "(Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;)V", "getEmptyModel", "()Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "getErrorModel", "isError", "", "isNeedLoading", "buildLoading", "", "buildModels", "data", "constructList", "getEmptyDataView", "getErrorDataView", "hideLoading", "showError", "showLoading", "updateData", "dateList", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseEpoxyController<T> extends TypedEpoxyController<List<? extends T>> {
    public static final int $stable = 8;
    private final PlaceHolderModel emptyModel;
    private final PlaceHolderModel errorModel;
    private boolean isError;
    private boolean isNeedLoading;

    public BaseEpoxyController() {
        this(null, null, 3, null);
    }

    public abstract void constructList(List<? extends T> list);

    public /* synthetic */ BaseEpoxyController(PlaceHolderModel placeHolderModel, PlaceHolderModel placeHolderModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : placeHolderModel, (i & 2) != 0 ? null : placeHolderModel2);
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Object obj) {
        buildModels((List) ((List) obj));
    }

    public final PlaceHolderModel getErrorModel() {
        return this.errorModel;
    }

    public final PlaceHolderModel getEmptyModel() {
        return this.emptyModel;
    }

    public BaseEpoxyController(PlaceHolderModel placeHolderModel, PlaceHolderModel placeHolderModel2) {
        this.errorModel = placeHolderModel;
        this.emptyModel = placeHolderModel2;
    }

    protected void buildModels(List<? extends T> list) {
        if (this.isNeedLoading) {
            buildLoading();
        }
        Boolean valueOf = list != null ? Boolean.valueOf(!list.isEmpty()) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.booleanValue()) {
            this.isError = false;
        }
        if (list.isEmpty()) {
            getEmptyDataView();
        }
        if (this.isError) {
            getErrorDataView();
        } else {
            constructList(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateData(List<? extends T> dateList) {
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        setData(dateList);
        hideLoading();
    }

    private final void hideLoading() {
        this.isNeedLoading = false;
    }

    private final void showLoading() {
        this.isNeedLoading = true;
        setData(CollectionsKt.emptyList());
    }

    public void buildLoading() {
        for (int i = 0; i < 10; i++) {
            LoadingPreMatchModelModel_ loadingPreMatchModelModel_ = new LoadingPreMatchModelModel_();
            loadingPreMatchModelModel_.mo6969id(Integer.valueOf(i));
            add(loadingPreMatchModelModel_);
        }
    }

    public final void showError() {
        hideLoading();
        this.isError = true;
        setData(CollectionsKt.emptyList());
    }

    protected void getErrorDataView() {
        if (this.errorModel != null) {
            PlaceHolderModelMHModel_ placeHolderModelMHModel_ = new PlaceHolderModelMHModel_();
            PlaceHolderModelMHModel_ placeHolderModelMHModel_2 = placeHolderModelMHModel_;
            placeHolderModelMHModel_2.mo6596id((CharSequence) "PLACEHOLDER_ERROR");
            placeHolderModelMHModel_2.data(this.errorModel);
            add(placeHolderModelMHModel_);
        }
    }

    protected void getEmptyDataView() {
        if (this.emptyModel != null) {
            PlaceHolderModelMHModel_ placeHolderModelMHModel_ = new PlaceHolderModelMHModel_();
            PlaceHolderModelMHModel_ placeHolderModelMHModel_2 = placeHolderModelMHModel_;
            placeHolderModelMHModel_2.mo6596id((CharSequence) "PLACEHOLDER_EMPTY");
            placeHolderModelMHModel_2.data(this.emptyModel);
            add(placeHolderModelMHModel_);
        }
    }
}

package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.accountVerification.domain.UserItem;
import com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface DocumentItemModelBuilder {
    DocumentItemModelBuilder clickDocumentItem(Function0<Unit> clickDocumentItem);

    DocumentItemModelBuilder clickQuestionIcon(String clickQuestionIcon);

    DocumentItemModelBuilder clickRefreshIcon(Function0<Unit> clickRefreshIcon);

    DocumentItemModelBuilder clickRemoveCircle(Function0<Unit> clickRemoveCircle);

    DocumentItemModelBuilder clickTrashIcon(UserItem clickTrashIcon);

    /* renamed from: id */
    DocumentItemModelBuilder mo6650id(long p0);

    /* renamed from: id */
    DocumentItemModelBuilder mo6651id(long p0, long p1);

    /* renamed from: id */
    DocumentItemModelBuilder mo6652id(CharSequence p0);

    /* renamed from: id */
    DocumentItemModelBuilder mo6653id(CharSequence p0, long p1);

    /* renamed from: id */
    DocumentItemModelBuilder mo6654id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    DocumentItemModelBuilder mo6655id(Number... p0);

    DocumentItemModelBuilder isShowAnimation(Boolean isShowAnimation);

    DocumentItemModelBuilder onBind(OnModelBoundListener<DocumentItemModel_, DocumentItem> listener);

    DocumentItemModelBuilder onUnbind(OnModelUnboundListener<DocumentItemModel_, DocumentItem> listener);

    DocumentItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<DocumentItemModel_, DocumentItem> listener);

    DocumentItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<DocumentItemModel_, DocumentItem> listener);

    /* renamed from: spanSizeOverride */
    DocumentItemModelBuilder mo6656spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    DocumentItemModelBuilder status(VerificationStatus status);

    DocumentItemModelBuilder title(int stringRes);

    DocumentItemModelBuilder title(int stringRes, Object... formatArgs);

    DocumentItemModelBuilder title(CharSequence title);

    DocumentItemModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    DocumentItemModelBuilder updateAt(int stringRes);

    DocumentItemModelBuilder updateAt(int stringRes, Object... formatArgs);

    DocumentItemModelBuilder updateAt(CharSequence updateAt);

    DocumentItemModelBuilder updateAtQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}

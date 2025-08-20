package com.softlabs.bet20.architecture.features.betslip.presentation;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface OutcomeViewItemModelBuilder {
    OutcomeViewItemModelBuilder acceptAction(Function0<Unit> acceptAction);

    OutcomeViewItemModelBuilder clickAction(Function0<Unit> clickAction);

    OutcomeViewItemModelBuilder deleteAction(Function0<Unit> deleteAction);

    OutcomeViewItemModelBuilder disableView(boolean disableView);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6685id(long p0);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6686id(long p0, long p1);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6687id(CharSequence p0);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6688id(CharSequence p0, long p1);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6689id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    OutcomeViewItemModelBuilder mo6690id(Number... p0);

    OutcomeViewItemModelBuilder isHadToAccept(boolean isHadToAccept);

    OutcomeViewItemModelBuilder isNeedTouch(boolean isNeedTouch);

    OutcomeViewItemModelBuilder isPlayAnimation(boolean isPlayAnimation);

    OutcomeViewItemModelBuilder isSeparatorVisible(boolean isSeparatorVisible);

    OutcomeViewItemModelBuilder itemChosen(Boolean itemChosen);

    OutcomeViewItemModelBuilder odd(Pair<OutcomePresentationModel.Odd, Boolean> odd);

    OutcomeViewItemModelBuilder onBind(OnModelBoundListener<OutcomeViewItemModel_, OutcomeViewItem> listener);

    OutcomeViewItemModelBuilder onUnbind(OnModelUnboundListener<OutcomeViewItemModel_, OutcomeViewItem> listener);

    OutcomeViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OutcomeViewItemModel_, OutcomeViewItem> listener);

    OutcomeViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OutcomeViewItemModel_, OutcomeViewItem> listener);

    OutcomeViewItemModelBuilder outcomeStatus(OutcomePresentationModel.OutcomeStatus outcomeStatus);

    OutcomeViewItemModelBuilder score(int stringRes);

    OutcomeViewItemModelBuilder score(int stringRes, Object... formatArgs);

    OutcomeViewItemModelBuilder score(CharSequence score);

    OutcomeViewItemModelBuilder scoreQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: spanSizeOverride */
    OutcomeViewItemModelBuilder mo6691spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    OutcomeViewItemModelBuilder staticData(OutcomePresentationModel.StaticData staticData);

    OutcomeViewItemModelBuilder time(int stringRes);

    OutcomeViewItemModelBuilder time(int stringRes, Object... formatArgs);

    OutcomeViewItemModelBuilder time(CharSequence time);

    OutcomeViewItemModelBuilder timeQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}

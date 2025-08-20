package com.softlabs.bet20.architecture.core.common.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BasePlaceHolder.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J`\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "", "uiData", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHoldersUIData;", "errorDescription", "", "actionText", "", "action", "Lkotlin/Function0;", "", "secondaryActionText", "secondaryAction", "(Lcom/softlabs/bet20/architecture/core/common/base/PlaceHoldersUIData;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "getAction", "()Lkotlin/jvm/functions/Function0;", "getActionText", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorDescription", "()Ljava/lang/String;", "getSecondaryAction", "getSecondaryActionText", "getUiData", "()Lcom/softlabs/bet20/architecture/core/common/base/PlaceHoldersUIData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/softlabs/bet20/architecture/core/common/base/PlaceHoldersUIData;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PlaceHolderModel {
    public static final int $stable = 0;
    private final Function0<Unit> action;
    private final Integer actionText;
    private final String errorDescription;
    private final Function0<Unit> secondaryAction;
    private final Integer secondaryActionText;
    private final PlaceHoldersUIData uiData;

    public PlaceHolderModel() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ PlaceHolderModel copy$default(PlaceHolderModel placeHolderModel, PlaceHoldersUIData placeHoldersUIData, String str, Integer num, Function0 function0, Integer num2, Function0 function02, int i, Object obj) {
        if ((i & 1) != 0) {
            placeHoldersUIData = placeHolderModel.uiData;
        }
        if ((i & 2) != 0) {
            str = placeHolderModel.errorDescription;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            num = placeHolderModel.actionText;
        }
        Integer num3 = num;
        Function0<Unit> function03 = function0;
        if ((i & 8) != 0) {
            function03 = placeHolderModel.action;
        }
        Function0 function04 = function03;
        if ((i & 16) != 0) {
            num2 = placeHolderModel.secondaryActionText;
        }
        Integer num4 = num2;
        Function0<Unit> function05 = function02;
        if ((i & 32) != 0) {
            function05 = placeHolderModel.secondaryAction;
        }
        return placeHolderModel.copy(placeHoldersUIData, str2, num3, function04, num4, function05);
    }

    public final PlaceHoldersUIData component1() {
        return this.uiData;
    }

    public final String component2() {
        return this.errorDescription;
    }

    public final Integer component3() {
        return this.actionText;
    }

    public final Function0<Unit> component4() {
        return this.action;
    }

    public final Integer component5() {
        return this.secondaryActionText;
    }

    public final Function0<Unit> component6() {
        return this.secondaryAction;
    }

    public final PlaceHolderModel copy(PlaceHoldersUIData uiData, String str, Integer num, Function0<Unit> function0, Integer num2, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        return new PlaceHolderModel(uiData, str, num, function0, num2, function02);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlaceHolderModel) {
            PlaceHolderModel placeHolderModel = (PlaceHolderModel) obj;
            return this.uiData == placeHolderModel.uiData && Intrinsics.areEqual(this.errorDescription, placeHolderModel.errorDescription) && Intrinsics.areEqual(this.actionText, placeHolderModel.actionText) && Intrinsics.areEqual(this.action, placeHolderModel.action) && Intrinsics.areEqual(this.secondaryActionText, placeHolderModel.secondaryActionText) && Intrinsics.areEqual(this.secondaryAction, placeHolderModel.secondaryAction);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.uiData.hashCode() * 31;
        String str = this.errorDescription;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.actionText;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Function0<Unit> function0 = this.action;
        int hashCode4 = (hashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Integer num2 = this.secondaryActionText;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function0<Unit> function02 = this.secondaryAction;
        return hashCode5 + (function02 != null ? function02.hashCode() : 0);
    }

    public String toString() {
        PlaceHoldersUIData placeHoldersUIData = this.uiData;
        String str = this.errorDescription;
        Integer num = this.actionText;
        Function0<Unit> function0 = this.action;
        Integer num2 = this.secondaryActionText;
        Function0<Unit> function02 = this.secondaryAction;
        return "PlaceHolderModel(uiData=" + placeHoldersUIData + ", errorDescription=" + str + ", actionText=" + num + ", action=" + function0 + ", secondaryActionText=" + num2 + ", secondaryAction=" + function02 + ")";
    }

    public PlaceHolderModel(PlaceHoldersUIData uiData, String str, Integer num, Function0<Unit> function0, Integer num2, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        this.uiData = uiData;
        this.errorDescription = str;
        this.actionText = num;
        this.action = function0;
        this.secondaryActionText = num2;
        this.secondaryAction = function02;
    }

    public /* synthetic */ PlaceHolderModel(PlaceHoldersUIData placeHoldersUIData, String str, Integer num, Function0 function0, Integer num2, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PlaceHoldersUIData.DEFAULT_EMPTY_PLACEHOLDER : placeHoldersUIData, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : num2, (i & 32) == 0 ? function02 : null);
    }

    public final PlaceHoldersUIData getUiData() {
        return this.uiData;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final Integer getActionText() {
        return this.actionText;
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }

    public final Integer getSecondaryActionText() {
        return this.secondaryActionText;
    }

    public final Function0<Unit> getSecondaryAction() {
        return this.secondaryAction;
    }
}

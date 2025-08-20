package com.softlabs.bet20.architecture.core.view.dialogs.dialogModels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: WarningDialogModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/CancelButtonParameters;", "", "nameResource", "", "onClick", "Lkotlin/Function0;", "", "(ILkotlin/jvm/functions/Function0;)V", "getNameResource", "()I", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelButtonParameters {
    public static final int $stable = 0;
    private final int nameResource;
    private final Function0<Unit> onClick;

    public CancelButtonParameters(int i, Function0<Unit> function0) {
        this.nameResource = i;
        this.onClick = function0;
    }

    public /* synthetic */ CancelButtonParameters(int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : function0);
    }

    public final int getNameResource() {
        return this.nameResource;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }
}

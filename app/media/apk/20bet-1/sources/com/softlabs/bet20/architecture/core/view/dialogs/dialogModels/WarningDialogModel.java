package com.softlabs.bet20.architecture.core.view.dialogs.dialogModels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WarningDialogModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/WarningDialogModel;", "", "mainTextResource", "", "descriptionTextResource", "errorAnimationResource", "cancelButton", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/CancelButtonParameters;", "confirmButton", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ConfirmButtonParameters;", "(IILjava/lang/Integer;Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/CancelButtonParameters;Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ConfirmButtonParameters;)V", "getCancelButton", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/CancelButtonParameters;", "getConfirmButton", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ConfirmButtonParameters;", "getDescriptionTextResource", "()I", "getErrorAnimationResource", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMainTextResource", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WarningDialogModel {
    public static final int $stable = 0;
    private final CancelButtonParameters cancelButton;
    private final ConfirmButtonParameters confirmButton;
    private final int descriptionTextResource;
    private final Integer errorAnimationResource;
    private final int mainTextResource;

    public WarningDialogModel(int i, int i2, Integer num, CancelButtonParameters cancelButton, ConfirmButtonParameters confirmButton) {
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(confirmButton, "confirmButton");
        this.mainTextResource = i;
        this.descriptionTextResource = i2;
        this.errorAnimationResource = num;
        this.cancelButton = cancelButton;
        this.confirmButton = confirmButton;
    }

    public final int getMainTextResource() {
        return this.mainTextResource;
    }

    public final int getDescriptionTextResource() {
        return this.descriptionTextResource;
    }

    public final Integer getErrorAnimationResource() {
        return this.errorAnimationResource;
    }

    public final CancelButtonParameters getCancelButton() {
        return this.cancelButton;
    }

    public final ConfirmButtonParameters getConfirmButton() {
        return this.confirmButton;
    }
}

package com.softlabs.bet20.architecture.core.view.dialogs.dialogModels;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DefaultDialogModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;", "", "mainTextResource", "", "descriptionTextResource", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;", "animationResource", "cancelButton", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ButtonParameters;", "confirmButton", "(ILcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;Ljava/lang/Integer;Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ButtonParameters;Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ButtonParameters;)V", "getAnimationResource", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCancelButton", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/ButtonParameters;", "getConfirmButton", "getDescriptionTextResource", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;", "getMainTextResource", "()I", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefaultDialogModel {
    public static final int $stable = 8;
    private final Integer animationResource;
    private final ButtonParameters cancelButton;
    private final ButtonParameters confirmButton;
    private final DescriptionText descriptionTextResource;
    private final int mainTextResource;

    public DefaultDialogModel(int i, DescriptionText descriptionTextResource, Integer num, ButtonParameters cancelButton, ButtonParameters confirmButton) {
        Intrinsics.checkNotNullParameter(descriptionTextResource, "descriptionTextResource");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(confirmButton, "confirmButton");
        this.mainTextResource = i;
        this.descriptionTextResource = descriptionTextResource;
        this.animationResource = num;
        this.cancelButton = cancelButton;
        this.confirmButton = confirmButton;
    }

    public /* synthetic */ DefaultDialogModel(int i, DescriptionText descriptionText, Integer num, ButtonParameters buttonParameters, ButtonParameters buttonParameters2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, descriptionText, (i2 & 4) != 0 ? null : num, buttonParameters, buttonParameters2);
    }

    public final int getMainTextResource() {
        return this.mainTextResource;
    }

    public final DescriptionText getDescriptionTextResource() {
        return this.descriptionTextResource;
    }

    public final Integer getAnimationResource() {
        return this.animationResource;
    }

    public final ButtonParameters getCancelButton() {
        return this.cancelButton;
    }

    public final ButtonParameters getConfirmButton() {
        return this.confirmButton;
    }
}

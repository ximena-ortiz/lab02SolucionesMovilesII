package com.softlabs.bet20.architecture.core.view.dialogs.dialogModels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DefaultDialogModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;", "", "DescriptionTextResource", "DescriptionTextString", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText$DescriptionTextResource;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText$DescriptionTextString;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface DescriptionText {

    /* compiled from: DefaultDialogModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText$DescriptionTextResource;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;", "descriptionText", "", "(I)V", "getDescriptionText", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DescriptionTextResource implements DescriptionText {
        public static final int $stable = 0;
        private final int descriptionText;

        public static /* synthetic */ DescriptionTextResource copy$default(DescriptionTextResource descriptionTextResource, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = descriptionTextResource.descriptionText;
            }
            return descriptionTextResource.copy(i);
        }

        public final int component1() {
            return this.descriptionText;
        }

        public final DescriptionTextResource copy(int i) {
            return new DescriptionTextResource(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DescriptionTextResource) && this.descriptionText == ((DescriptionTextResource) obj).descriptionText;
        }

        public int hashCode() {
            return this.descriptionText;
        }

        public String toString() {
            int i = this.descriptionText;
            return "DescriptionTextResource(descriptionText=" + i + ")";
        }

        public DescriptionTextResource(int i) {
            this.descriptionText = i;
        }

        public final int getDescriptionText() {
            return this.descriptionText;
        }
    }

    /* compiled from: DefaultDialogModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText$DescriptionTextString;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DescriptionText;", "descriptionText", "", "(Ljava/lang/String;)V", "getDescriptionText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DescriptionTextString implements DescriptionText {
        public static final int $stable = 0;
        private final String descriptionText;

        public static /* synthetic */ DescriptionTextString copy$default(DescriptionTextString descriptionTextString, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = descriptionTextString.descriptionText;
            }
            return descriptionTextString.copy(str);
        }

        public final String component1() {
            return this.descriptionText;
        }

        public final DescriptionTextString copy(String descriptionText) {
            Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
            return new DescriptionTextString(descriptionText);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DescriptionTextString) && Intrinsics.areEqual(this.descriptionText, ((DescriptionTextString) obj).descriptionText);
        }

        public int hashCode() {
            return this.descriptionText.hashCode();
        }

        public String toString() {
            String str = this.descriptionText;
            return "DescriptionTextString(descriptionText=" + str + ")";
        }

        public DescriptionTextString(String descriptionText) {
            Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
            this.descriptionText = descriptionText;
        }

        public final String getDescriptionText() {
            return this.descriptionText;
        }
    }
}

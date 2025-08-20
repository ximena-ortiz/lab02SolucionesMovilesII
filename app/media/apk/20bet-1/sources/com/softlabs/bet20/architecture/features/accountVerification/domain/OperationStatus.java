package com.softlabs.bet20.architecture.features.accountVerification.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OperationStatus.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "", "()V", "Error", "Loading", "Success", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Error;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Loading;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class OperationStatus {
    public static final int $stable = 0;

    public /* synthetic */ OperationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: OperationStatus.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Success;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "userDocuments", "", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentDomain;", "(Ljava/util/List;)V", "getUserDocuments", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Success extends OperationStatus {
        public static final int $stable = 8;
        private final List<UserDocumentDomain> userDocuments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.userDocuments;
            }
            return success.copy(list);
        }

        public final List<UserDocumentDomain> component1() {
            return this.userDocuments;
        }

        public final Success copy(List<UserDocumentDomain> userDocuments) {
            Intrinsics.checkNotNullParameter(userDocuments, "userDocuments");
            return new Success(userDocuments);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.userDocuments, ((Success) obj).userDocuments);
        }

        public int hashCode() {
            return this.userDocuments.hashCode();
        }

        public String toString() {
            List<UserDocumentDomain> list = this.userDocuments;
            return "Success(userDocuments=" + list + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<UserDocumentDomain> userDocuments) {
            super(null);
            Intrinsics.checkNotNullParameter(userDocuments, "userDocuments");
            this.userDocuments = userDocuments;
        }

        public final List<UserDocumentDomain> getUserDocuments() {
            return this.userDocuments;
        }
    }

    private OperationStatus() {
    }

    /* compiled from: OperationStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Loading;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Loading extends OperationStatus {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* compiled from: OperationStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus$Error;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Error extends OperationStatus {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }
}

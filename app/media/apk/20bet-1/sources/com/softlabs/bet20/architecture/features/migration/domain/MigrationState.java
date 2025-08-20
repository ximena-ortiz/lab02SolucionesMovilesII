package com.softlabs.bet20.architecture.features.migration.domain;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CompleteMigrationUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState;", "", "BaseError", "FieldsError", "Success", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$BaseError;", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$FieldsError;", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface MigrationState {

    /* compiled from: CompleteMigrationUseCase.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$Success;", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success implements MigrationState {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Success) {
                Success success = (Success) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return -1853525956;
        }

        public String toString() {
            return "Success";
        }

        private Success() {
        }
    }

    /* compiled from: CompleteMigrationUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$BaseError;", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BaseError implements MigrationState {
        public static final int $stable = 0;
        private final String error;

        public static /* synthetic */ BaseError copy$default(BaseError baseError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = baseError.error;
            }
            return baseError.copy(str);
        }

        public final String component1() {
            return this.error;
        }

        public final BaseError copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new BaseError(error);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BaseError) && Intrinsics.areEqual(this.error, ((BaseError) obj).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            String str = this.error;
            return "BaseError(error=" + str + ")";
        }

        public BaseError(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }
    }

    /* compiled from: CompleteMigrationUseCase.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0015\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState$FieldsError;", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState;", "errorData", "Ljava/util/HashMap;", "", "(Ljava/util/HashMap;)V", "getErrorData", "()Ljava/util/HashMap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class FieldsError implements MigrationState {
        public static final int $stable = 8;
        private final HashMap<String, String> errorData;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FieldsError copy$default(FieldsError fieldsError, HashMap hashMap, int i, Object obj) {
            if ((i & 1) != 0) {
                hashMap = fieldsError.errorData;
            }
            return fieldsError.copy(hashMap);
        }

        public final HashMap<String, String> component1() {
            return this.errorData;
        }

        public final FieldsError copy(HashMap<String, String> errorData) {
            Intrinsics.checkNotNullParameter(errorData, "errorData");
            return new FieldsError(errorData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FieldsError) && Intrinsics.areEqual(this.errorData, ((FieldsError) obj).errorData);
        }

        public int hashCode() {
            return this.errorData.hashCode();
        }

        public String toString() {
            HashMap<String, String> hashMap = this.errorData;
            return "FieldsError(errorData=" + hashMap + ")";
        }

        public FieldsError(HashMap<String, String> errorData) {
            Intrinsics.checkNotNullParameter(errorData, "errorData");
            this.errorData = errorData;
        }

        public final HashMap<String, String> getErrorData() {
            return this.errorData;
        }
    }
}

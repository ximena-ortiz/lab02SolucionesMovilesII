package com.softlabs.bet20.architecture.features.userInfo.domain;

import io.sentry.Session;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserInfoUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "", "()V", "DefaultError", "ErrorWithFields", "ErrorWithMessage", "Success", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$DefaultError;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$ErrorWithFields;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$ErrorWithMessage;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class SaveUserInfoState {
    public static final int $stable = 0;

    public /* synthetic */ SaveUserInfoState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$Success;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success extends SaveUserInfoState {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    private SaveUserInfoState() {
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$ErrorWithFields;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", Session.JsonKeys.ERRORS, "", "", "(Ljava/util/Map;)V", "getErrors", "()Ljava/util/Map;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ErrorWithFields extends SaveUserInfoState {
        public static final int $stable = 8;
        private final Map<String, String> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorWithFields(Map<String, String> errors) {
            super(null);
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
        }

        public final Map<String, String> getErrors() {
            return this.errors;
        }
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$ErrorWithMessage;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ErrorWithMessage extends SaveUserInfoState {
        public static final int $stable = 0;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorWithMessage(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState$DefaultError;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultError extends SaveUserInfoState {
        public static final int $stable = 0;
        public static final DefaultError INSTANCE = new DefaultError();

        private DefaultError() {
            super(null);
        }
    }
}

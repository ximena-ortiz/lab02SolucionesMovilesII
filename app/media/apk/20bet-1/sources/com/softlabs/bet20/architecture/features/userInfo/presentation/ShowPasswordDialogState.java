package com.softlabs.bet20.architecture.features.userInfo.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: UserInfoViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState;", "", "()V", "ShowDialog", "SkipDialog", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState$ShowDialog;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState$SkipDialog;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class ShowPasswordDialogState {
    public static final int $stable = 0;

    public /* synthetic */ ShowPasswordDialogState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: UserInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState$ShowDialog;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ShowDialog extends ShowPasswordDialogState {
        public static final int $stable = 0;
        public static final ShowDialog INSTANCE = new ShowDialog();

        private ShowDialog() {
            super(null);
        }
    }

    private ShowPasswordDialogState() {
    }

    /* compiled from: UserInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState$SkipDialog;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/ShowPasswordDialogState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class SkipDialog extends ShowPasswordDialogState {
        public static final int $stable = 0;
        public static final SkipDialog INSTANCE = new SkipDialog();

        private SkipDialog() {
            super(null);
        }
    }
}

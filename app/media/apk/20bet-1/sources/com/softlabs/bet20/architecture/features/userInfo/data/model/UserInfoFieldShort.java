package com.softlabs.bet20.architecture.features.userInfo.data.model;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.preferences.data.DateData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: UserInfoFieldModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort;", "", "()V", "DateField", "UsualField", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort$DateField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort$UsualField;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class UserInfoFieldShort {
    public static final int $stable = 0;

    public /* synthetic */ UserInfoFieldShort(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: UserInfoFieldModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort$UsualField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort;", "text", "", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class UsualField extends UserInfoFieldShort {
        public static final int $stable = 0;
        private final String text;

        public UsualField(String str) {
            super(null);
            this.text = str;
        }

        public final String getText() {
            return this.text;
        }
    }

    private UserInfoFieldShort() {
    }

    /* compiled from: UserInfoFieldModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort$DateField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldShort;", GlobalKt.ARG_DATE, "Lcom/softlabs/preferences/data/DateData;", "(Lcom/softlabs/preferences/data/DateData;)V", "getDate", "()Lcom/softlabs/preferences/data/DateData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DateField extends UserInfoFieldShort {
        public static final int $stable = 8;
        private final DateData date;

        public DateField(DateData dateData) {
            super(null);
            this.date = dateData;
        }

        public final DateData getDate() {
            return this.date;
        }
    }
}

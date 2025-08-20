package com.softlabs.bet20.architecture.features.userInfo.data.model;

import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.preferences.data.DateData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserInfoFieldModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel;", "", "()V", "isEnabled", "", "()Z", "setEnabled", "(Z)V", "isVisible", "setVisible", "PhoneField", "UsualField", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$PhoneField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$UsualField;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class UserInfoFieldModel {
    public static final int $stable = 8;
    private boolean isEnabled;
    private boolean isVisible;

    public /* synthetic */ UserInfoFieldModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UserInfoFieldModel() {
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    /* compiled from: UserInfoFieldModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$UsualField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel;", "hint", "", "text", "", "maxLength", "minLength", "id", "onlyNumbersForbidden", "", "onlyLettersForbidden", "allowSpecialCharacters", "inputType", "onClick", "Lkotlin/Function1;", "", "dateData", "Lcom/softlabs/preferences/data/DateData;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZZZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lcom/softlabs/preferences/data/DateData;)V", "getAllowSpecialCharacters", "()Z", "getDateData", "()Lcom/softlabs/preferences/data/DateData;", "setDateData", "(Lcom/softlabs/preferences/data/DateData;)V", "getHint", "()I", "getId", "()Ljava/lang/String;", "getInputType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxLength", "getMinLength", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "setOnClick", "(Lkotlin/jvm/functions/Function1;)V", "getOnlyLettersForbidden", "getOnlyNumbersForbidden", "getText", "setText", "(Ljava/lang/String;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class UsualField extends UserInfoFieldModel {
        public static final int $stable = 8;
        private final boolean allowSpecialCharacters;
        private DateData dateData;
        private final int hint;
        private final String id;
        private final Integer inputType;
        private final Integer maxLength;
        private final Integer minLength;
        private Function1<? super String, Unit> onClick;
        private final boolean onlyLettersForbidden;
        private final boolean onlyNumbersForbidden;
        private String text;

        public UsualField() {
            this(0, null, null, null, null, false, false, false, null, null, null, 2047, null);
        }

        public /* synthetic */ UsualField(int i, String str, Integer num, Integer num2, String str2, boolean z, boolean z2, boolean z3, Integer num3, Function1 function1, DateData dateData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) == 0 ? z3 : false, (i2 & 256) != 0 ? null : num3, (i2 & 512) != 0 ? null : function1, (i2 & 1024) == 0 ? dateData : null);
        }

        public final int getHint() {
            return this.hint;
        }

        public final String getText() {
            return this.text;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final Integer getMaxLength() {
            return this.maxLength;
        }

        public final Integer getMinLength() {
            return this.minLength;
        }

        public final String getId() {
            return this.id;
        }

        public final boolean getOnlyNumbersForbidden() {
            return this.onlyNumbersForbidden;
        }

        public final boolean getOnlyLettersForbidden() {
            return this.onlyLettersForbidden;
        }

        public final boolean getAllowSpecialCharacters() {
            return this.allowSpecialCharacters;
        }

        public final Integer getInputType() {
            return this.inputType;
        }

        public final Function1<String, Unit> getOnClick() {
            return this.onClick;
        }

        public final void setOnClick(Function1<? super String, Unit> function1) {
            this.onClick = function1;
        }

        public final DateData getDateData() {
            return this.dateData;
        }

        public final void setDateData(DateData dateData) {
            this.dateData = dateData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UsualField(int i, String str, Integer num, Integer num2, String id, boolean z, boolean z2, boolean z3, Integer num3, Function1<? super String, Unit> function1, DateData dateData) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.hint = i;
            this.text = str;
            this.maxLength = num;
            this.minLength = num2;
            this.id = id;
            this.onlyNumbersForbidden = z;
            this.onlyLettersForbidden = z2;
            this.allowSpecialCharacters = z3;
            this.inputType = num3;
            this.onClick = function1;
            this.dateData = dateData;
        }
    }

    /* compiled from: UserInfoFieldModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$PhoneField;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel;", "phoneData", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "(Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;)V", "getPhoneData", "()Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class PhoneField extends UserInfoFieldModel {
        public static final int $stable = 8;
        private final PhoneData phoneData;

        public static /* synthetic */ PhoneField copy$default(PhoneField phoneField, PhoneData phoneData, int i, Object obj) {
            if ((i & 1) != 0) {
                phoneData = phoneField.phoneData;
            }
            return phoneField.copy(phoneData);
        }

        public final PhoneData component1() {
            return this.phoneData;
        }

        public final PhoneField copy(PhoneData phoneData) {
            Intrinsics.checkNotNullParameter(phoneData, "phoneData");
            return new PhoneField(phoneData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PhoneField) && Intrinsics.areEqual(this.phoneData, ((PhoneField) obj).phoneData);
        }

        public int hashCode() {
            return this.phoneData.hashCode();
        }

        public String toString() {
            PhoneData phoneData = this.phoneData;
            return "PhoneField(phoneData=" + phoneData + ")";
        }

        public final PhoneData getPhoneData() {
            return this.phoneData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhoneField(PhoneData phoneData) {
            super(null);
            Intrinsics.checkNotNullParameter(phoneData, "phoneData");
            this.phoneData = phoneData;
        }
    }
}

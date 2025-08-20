package com.softlabs.bet20.architecture.features.userInfo.presentation;

import com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/FieldsPresentationModel;", "", "fields", "", "", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel;", "isAllSet", "", "(Ljava/util/Map;Z)V", "getFields", "()Ljava/util/Map;", "()Z", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FieldsPresentationModel {
    public static final int $stable = 8;
    private final Map<String, UserInfoFieldModel> fields;
    private final boolean isAllSet;

    /* JADX WARN: Multi-variable type inference failed */
    public FieldsPresentationModel(Map<String, ? extends UserInfoFieldModel> fields, boolean z) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.fields = fields;
        this.isAllSet = z;
    }

    public final Map<String, UserInfoFieldModel> getFields() {
        return this.fields;
    }

    public final boolean isAllSet() {
        return this.isAllSet;
    }
}

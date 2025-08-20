package com.softlabs.bet20.architecture.features.accountVerification.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserDocumentDomain.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0013\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JH\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R)\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserItem;", "", "id", "", "localId", "", "action", "Lkotlin/Function2;", "", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "getAction", "()Lkotlin/jvm/functions/Function2;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLocalId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserItem;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserItem {
    public static final int $stable = 0;
    private final Function2<Integer, String, Unit> action;
    private final Integer id;
    private final String localId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserItem copy$default(UserItem userItem, Integer num, String str, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = userItem.id;
        }
        if ((i & 2) != 0) {
            str = userItem.localId;
        }
        if ((i & 4) != 0) {
            function2 = userItem.action;
        }
        return userItem.copy(num, str, function2);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.localId;
    }

    public final Function2<Integer, String, Unit> component3() {
        return this.action;
    }

    public final UserItem copy(Integer num, String str, Function2<? super Integer, ? super String, Unit> function2) {
        return new UserItem(num, str, function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserItem) {
            UserItem userItem = (UserItem) obj;
            return Intrinsics.areEqual(this.id, userItem.id) && Intrinsics.areEqual(this.localId, userItem.localId) && Intrinsics.areEqual(this.action, userItem.action);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.localId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function2<Integer, String, Unit> function2 = this.action;
        return hashCode2 + (function2 != null ? function2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.localId;
        Function2<Integer, String, Unit> function2 = this.action;
        return "UserItem(id=" + num + ", localId=" + str + ", action=" + function2 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserItem(Integer num, String str, Function2<? super Integer, ? super String, Unit> function2) {
        this.id = num;
        this.localId = str;
        this.action = function2;
    }

    public /* synthetic */ UserItem(Integer num, String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, (i & 4) != 0 ? null : function2);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final Function2<Integer, String, Unit> getAction() {
        return this.action;
    }
}

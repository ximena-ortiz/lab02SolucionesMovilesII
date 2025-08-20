package com.softlabs.bet20.model.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Message.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/model/auth/Message;", "", "messages", "token", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getMessages", "()Ljava/lang/Object;", "getToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Message {
    public static final int $stable = 8;
    private final Object messages;
    private final String token;

    public Message() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ Message copy$default(Message message, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = message.messages;
        }
        if ((i & 2) != 0) {
            str = message.token;
        }
        return message.copy(obj, str);
    }

    public final Object component1() {
        return this.messages;
    }

    public final String component2() {
        return this.token;
    }

    public final Message copy(Object obj, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new Message(obj, token);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Message) {
            Message message = (Message) obj;
            return Intrinsics.areEqual(this.messages, message.messages) && Intrinsics.areEqual(this.token, message.token);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.messages;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.token.hashCode();
    }

    public String toString() {
        Object obj = this.messages;
        String str = this.token;
        return "Message(messages=" + obj + ", token=" + str + ")";
    }

    public Message(Object obj, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.messages = obj;
        this.token = token;
    }

    public /* synthetic */ Message(Object obj, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? "" : str);
    }

    public final Object getMessages() {
        return this.messages;
    }

    public final String getToken() {
        return this.token;
    }
}

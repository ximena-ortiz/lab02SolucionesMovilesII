package com.softlabs.socket.logger;

import com.google.firebase.messaging.Constants;
import com.softlabs.socket.SocketLifeCycleState;
import kotlin.Metadata;
/* compiled from: SocketLogger.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/softlabs/socket/logger/SocketLogger;", "", "closeLog", "", "closeReasonServer", "", "closeReasonClient", "closedByServer", "", "errorLog", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "showCommonLog", "log", "showMessageLog", "message", "isSending", "showStateLog", "state", "Lcom/softlabs/socket/SocketLifeCycleState;", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SocketLogger {
    void closeLog(String str, String str2, boolean z);

    void errorLog(String str);

    void showCommonLog(String str);

    void showMessageLog(String str, boolean z);

    void showStateLog(SocketLifeCycleState socketLifeCycleState);
}

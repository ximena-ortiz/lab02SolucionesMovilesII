package com.softlabs.socket.logger;

import com.google.firebase.messaging.Constants;
import com.softlabs.socket.SocketLifeCycleState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import timber.log.Timber;
/* compiled from: SocketLogger.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/softlabs/socket/logger/SocketLoggerImpl;", "Lcom/softlabs/socket/logger/SocketLogger;", "()V", "webSocketLogIsEnabled", "", "getWebSocketLogIsEnabled", "()Z", "setWebSocketLogIsEnabled", "(Z)V", "closeLog", "", "closeReasonServer", "", "closeReasonClient", "closedByServer", "errorLog", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "showCommonLog", "log", "showMessageLog", "message", "isSending", "showStateLog", "state", "Lcom/softlabs/socket/SocketLifeCycleState;", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SocketLoggerImpl implements SocketLogger {
    private boolean webSocketLogIsEnabled = true;

    public final boolean getWebSocketLogIsEnabled() {
        return this.webSocketLogIsEnabled;
    }

    public final void setWebSocketLogIsEnabled(boolean z) {
        this.webSocketLogIsEnabled = z;
    }

    @Override // com.softlabs.socket.logger.SocketLogger
    public void showMessageLog(String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.webSocketLogIsEnabled) {
            if (z) {
                Timber.Forest.d("sentMessage :", new Object[0]);
                Timber.Forest forest = Timber.Forest;
                forest.d(" -->  " + message, new Object[0]);
                return;
            }
            Timber.Forest.d("receivedMessage :", new Object[0]);
            Timber.Forest forest2 = Timber.Forest;
            forest2.d("<--   " + message, new Object[0]);
        }
    }

    @Override // com.softlabs.socket.logger.SocketLogger
    public void showStateLog(SocketLifeCycleState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.webSocketLogIsEnabled) {
            Timber.Forest forest = Timber.Forest;
            String name = state.name();
            forest.d("socketStateChanged to: " + name, new Object[0]);
        }
    }

    @Override // com.softlabs.socket.logger.SocketLogger
    public void closeLog(String str, String str2, boolean z) {
        if (this.webSocketLogIsEnabled) {
            Timber.Forest forest = Timber.Forest;
            forest.d("Socket closed - ServerReason : " + str + ", clientReason : " + str2 + ", closedByServer : " + z, new Object[0]);
        }
    }

    @Override // com.softlabs.socket.logger.SocketLogger
    public void errorLog(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.webSocketLogIsEnabled) {
            Timber.Forest forest = Timber.Forest;
            forest.e("Socket error : " + error, new Object[0]);
        }
    }

    @Override // com.softlabs.socket.logger.SocketLogger
    public void showCommonLog(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        if (!StringsKt.contains$default((CharSequence) log, (CharSequence) "feed-is-up", false, 2, (Object) null) && this.webSocketLogIsEnabled) {
            Timber.Forest.d(log, new Object[0]);
        }
    }
}

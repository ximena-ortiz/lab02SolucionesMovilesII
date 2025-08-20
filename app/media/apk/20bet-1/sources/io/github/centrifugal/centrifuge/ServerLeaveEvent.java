package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class ServerLeaveEvent {
    private String channel;
    private ClientInfo info;

    public String getChannel() {
        return this.channel;
    }

    public ClientInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerLeaveEvent(String str, ClientInfo clientInfo) {
        this.channel = str;
        this.info = clientInfo;
    }
}

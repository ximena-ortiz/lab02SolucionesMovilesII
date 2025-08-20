package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class ServerUnsubscribeEvent {
    private String channel;

    public String getChannel() {
        return this.channel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerUnsubscribeEvent(String str) {
        this.channel = str;
    }
}

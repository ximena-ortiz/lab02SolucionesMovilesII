package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class ServerSubscribeEvent {
    private String channel;
    private Boolean isResubscribe;
    private Boolean recovered;

    public Boolean getRecovered() {
        return this.recovered;
    }

    public Boolean getIsResubscribe() {
        return this.isResubscribe;
    }

    public String getChannel() {
        return this.channel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerSubscribeEvent(String str, Boolean bool, Boolean bool2) {
        this.channel = str;
        this.isResubscribe = bool;
        this.recovered = bool2;
    }
}

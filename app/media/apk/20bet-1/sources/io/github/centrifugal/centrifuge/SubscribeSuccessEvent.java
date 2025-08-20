package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class SubscribeSuccessEvent {
    private Boolean isResubscribe;
    private Boolean recovered;

    public Boolean getRecovered() {
        return this.recovered;
    }

    public Boolean getIsResubscribe() {
        return this.isResubscribe;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubscribeSuccessEvent(Boolean bool, Boolean bool2) {
        this.isResubscribe = bool;
        this.recovered = bool2;
    }
}

package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class ConnectEvent {
    private String client;
    private byte[] data;

    public String getClient() {
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setClient(String str) {
        this.client = str;
    }

    public byte[] getData() {
        return this.data;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setData(byte[] bArr) {
        this.data = bArr;
    }
}

package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class RPCResult {
    private byte[] data;
    private ReplyError error;

    public ReplyError getError() {
        return this.error;
    }

    public void setError(ReplyError replyError) {
        this.error = replyError;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }
}

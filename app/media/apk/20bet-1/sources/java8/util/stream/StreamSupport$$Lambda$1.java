package java8.util.stream;
/* loaded from: classes6.dex */
final /* synthetic */ class StreamSupport$$Lambda$1 implements Runnable {
    private final BaseStream arg$1;

    private StreamSupport$$Lambda$1(BaseStream baseStream) {
        this.arg$1 = baseStream;
    }

    public static Runnable lambdaFactory$(BaseStream baseStream) {
        return new StreamSupport$$Lambda$1(baseStream);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.arg$1.close();
    }
}

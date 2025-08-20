package java8.util.stream;

import java8.util.function.Consumer;
import java8.util.stream.StreamSpliterators;
/* loaded from: classes6.dex */
final /* synthetic */ class StreamSpliterators$SliceSpliterator$OfRef$$Lambda$2 implements Consumer {
    private static final StreamSpliterators$SliceSpliterator$OfRef$$Lambda$2 instance = new StreamSpliterators$SliceSpliterator$OfRef$$Lambda$2();

    private StreamSpliterators$SliceSpliterator$OfRef$$Lambda$2() {
    }

    public static Consumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Consumer
    public void accept(Object obj) {
        StreamSpliterators.SliceSpliterator.OfRef.lambda$forEachRemaining$149(obj);
    }
}

package java8.util.stream;

import java8.util.stream.Sink;
/* loaded from: classes6.dex */
final class SinkDefaults {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class OfInt {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static void accept(Sink.OfInt ofInt, Integer num) {
            ofInt.accept(num.intValue());
        }

        private OfInt() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class OfLong {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static void accept(Sink.OfLong ofLong, Long l) {
            ofLong.accept(l.longValue());
        }

        private OfLong() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class OfDouble {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static void accept(Sink.OfDouble ofDouble, Double d) {
            ofDouble.accept(d.doubleValue());
        }

        private OfDouble() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void reject() {
        throw new IllegalStateException("called wrong accept method");
    }

    private SinkDefaults() {
    }
}

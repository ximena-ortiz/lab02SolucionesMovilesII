package java8.util.stream;

import java8.lang.Longs;
import java8.util.J8Arrays;
import java8.util.Objects;
import java8.util.Spliterators;
import java8.util.function.LongConsumer;
import java8.util.function.LongPredicate;
import java8.util.function.LongSupplier;
import java8.util.function.LongUnaryOperator;
import java8.util.stream.LongStream;
import java8.util.stream.StreamSpliterators;
import java8.util.stream.Streams;
import java8.util.stream.WhileOps;
/* loaded from: classes6.dex */
public final class LongStreams {
    /* JADX WARN: Type inference failed for: r1v0, types: [java8.util.Spliterator$OfLong] */
    public static LongStream takeWhile(LongStream longStream, LongPredicate longPredicate) {
        Objects.requireNonNull(longStream);
        Objects.requireNonNull(longPredicate);
        return StreamSupport.longStream(new WhileOps.UnorderedWhileSpliterator.OfLong.Taking(longStream.spliterator(), true, longPredicate), longStream.isParallel()).onClose(StreamSupport.closeHandler(longStream));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java8.util.Spliterator$OfLong] */
    public static LongStream dropWhile(LongStream longStream, LongPredicate longPredicate) {
        Objects.requireNonNull(longStream);
        Objects.requireNonNull(longPredicate);
        return StreamSupport.longStream(new WhileOps.UnorderedWhileSpliterator.OfLong.Dropping(longStream.spliterator(), true, longPredicate), longStream.isParallel()).onClose(StreamSupport.closeHandler(longStream));
    }

    public static LongStream.Builder builder() {
        return new Streams.LongStreamBuilderImpl();
    }

    public static LongStream empty() {
        return StreamSupport.longStream(Spliterators.emptyLongSpliterator(), false);
    }

    public static LongStream of(long j) {
        return StreamSupport.longStream(new Streams.LongStreamBuilderImpl(j), false);
    }

    public static LongStream of(long... jArr) {
        return J8Arrays.stream(jArr);
    }

    public static LongStream iterate(final long j, final LongUnaryOperator longUnaryOperator) {
        Objects.requireNonNull(longUnaryOperator);
        return StreamSupport.longStream(new Spliterators.AbstractLongSpliterator(Long.MAX_VALUE, 1296) { // from class: java8.util.stream.LongStreams.1
            long prev;
            boolean started;

            @Override // java8.util.Spliterator.OfPrimitive
            public boolean tryAdvance(LongConsumer longConsumer) {
                long j2;
                Objects.requireNonNull(longConsumer);
                if (this.started) {
                    j2 = longUnaryOperator.applyAsLong(this.prev);
                } else {
                    j2 = j;
                    this.started = true;
                }
                this.prev = j2;
                longConsumer.accept(j2);
                return true;
            }
        }, false);
    }

    public static LongStream iterate(final long j, final LongPredicate longPredicate, final LongUnaryOperator longUnaryOperator) {
        Objects.requireNonNull(longUnaryOperator);
        Objects.requireNonNull(longPredicate);
        return StreamSupport.longStream(new Spliterators.AbstractLongSpliterator(Long.MAX_VALUE, 1296) { // from class: java8.util.stream.LongStreams.2
            boolean finished;
            long prev;
            boolean started;

            @Override // java8.util.Spliterator.OfPrimitive
            public boolean tryAdvance(LongConsumer longConsumer) {
                long j2;
                Objects.requireNonNull(longConsumer);
                if (this.finished) {
                    return false;
                }
                if (this.started) {
                    j2 = longUnaryOperator.applyAsLong(this.prev);
                } else {
                    j2 = j;
                    this.started = true;
                }
                if (!longPredicate.test(j2)) {
                    this.finished = true;
                    return false;
                }
                this.prev = j2;
                longConsumer.accept(j2);
                return true;
            }

            @Override // java8.util.Spliterators.AbstractLongSpliterator, java8.util.Spliterator.OfPrimitive
            public void forEachRemaining(LongConsumer longConsumer) {
                Objects.requireNonNull(longConsumer);
                if (this.finished) {
                    return;
                }
                this.finished = true;
                long applyAsLong = this.started ? longUnaryOperator.applyAsLong(this.prev) : j;
                while (longPredicate.test(applyAsLong)) {
                    longConsumer.accept(applyAsLong);
                    applyAsLong = longUnaryOperator.applyAsLong(applyAsLong);
                }
            }
        }, false);
    }

    public static LongStream generate(LongSupplier longSupplier) {
        Objects.requireNonNull(longSupplier);
        return StreamSupport.longStream(new StreamSpliterators.InfiniteSupplyingSpliterator.OfLong(Long.MAX_VALUE, longSupplier), false);
    }

    public static LongStream range(long j, long j2) {
        if (j >= j2) {
            return empty();
        }
        long j3 = j2 - j;
        if (j3 < 0) {
            long divideUnsigned = Longs.divideUnsigned(j3, 2L) + j + 1;
            return concat(range(j, divideUnsigned), range(divideUnsigned, j2));
        }
        return StreamSupport.longStream(new Streams.RangeLongSpliterator(j, j2, false), false);
    }

    public static LongStream rangeClosed(long j, long j2) {
        if (j > j2) {
            return empty();
        }
        long j3 = j2 - j;
        if (j3 + 1 <= 0) {
            long divideUnsigned = Longs.divideUnsigned(j3, 2L) + j + 1;
            return concat(range(j, divideUnsigned), rangeClosed(divideUnsigned, j2));
        }
        return StreamSupport.longStream(new Streams.RangeLongSpliterator(j, j2, true), false);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java8.util.Spliterator$OfLong] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java8.util.Spliterator$OfLong] */
    public static LongStream concat(LongStream longStream, LongStream longStream2) {
        Objects.requireNonNull(longStream);
        Objects.requireNonNull(longStream2);
        return StreamSupport.longStream(new Streams.ConcatSpliterator.OfLong(longStream.spliterator(), longStream2.spliterator()), longStream.isParallel() || longStream2.isParallel()).onClose(Streams.composedClose(longStream, longStream2));
    }

    private LongStreams() {
    }
}

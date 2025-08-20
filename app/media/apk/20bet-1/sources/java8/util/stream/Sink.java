package java8.util.stream;

import java8.util.Objects;
import java8.util.function.Consumer;
import java8.util.function.DoubleConsumer;
import java8.util.function.IntConsumer;
import java8.util.function.LongConsumer;
import java8.util.stream.SinkDefaults;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public interface Sink<T> extends Consumer<T> {

    /* loaded from: classes6.dex */
    public interface OfDouble extends Sink<Double>, DoubleConsumer {
        @Override // java8.util.stream.Sink
        void accept(double d);

        void accept(Double d);
    }

    /* loaded from: classes6.dex */
    public interface OfInt extends Sink<Integer>, IntConsumer {
        @Override // java8.util.stream.Sink
        void accept(int i);

        void accept(Integer num);
    }

    /* loaded from: classes6.dex */
    public interface OfLong extends Sink<Long>, LongConsumer {
        @Override // java8.util.stream.Sink
        void accept(long j);

        void accept(Long l);
    }

    void accept(double d);

    void accept(int i);

    void accept(long j);

    void begin(long j);

    boolean cancellationRequested();

    void end();

    /* loaded from: classes6.dex */
    public static abstract class ChainedReference<T, E_OUT> implements Sink<T> {
        protected final Sink<? super E_OUT> downstream;

        public ChainedReference(Sink<? super E_OUT> sink) {
            this.downstream = (Sink) Objects.requireNonNull(sink);
        }

        @Override // java8.util.stream.Sink
        public void begin(long j) {
            this.downstream.begin(j);
        }

        @Override // java8.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java8.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }

        @Override // java8.util.stream.Sink
        public void accept(int i) {
            SinkDefaults.reject();
        }

        @Override // java8.util.stream.Sink
        public void accept(long j) {
            SinkDefaults.reject();
        }

        @Override // java8.util.stream.Sink
        public void accept(double d) {
            SinkDefaults.reject();
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class ChainedInt<E_OUT> implements OfInt {
        protected final Sink<? super E_OUT> downstream;

        public ChainedInt(Sink<? super E_OUT> sink) {
            this.downstream = (Sink) Objects.requireNonNull(sink);
        }

        @Override // java8.util.stream.Sink
        public void begin(long j) {
            this.downstream.begin(j);
        }

        @Override // java8.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java8.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }

        @Override // java8.util.stream.Sink
        public void accept(long j) {
            SinkDefaults.reject();
        }

        @Override // java8.util.stream.Sink
        public void accept(double d) {
            SinkDefaults.reject();
        }

        @Override // java8.util.function.Consumer
        public void accept(Integer num) {
            SinkDefaults.OfInt.accept(this, num);
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class ChainedLong<E_OUT> implements OfLong {
        protected final Sink<? super E_OUT> downstream;

        public ChainedLong(Sink<? super E_OUT> sink) {
            this.downstream = (Sink) Objects.requireNonNull(sink);
        }

        @Override // java8.util.stream.Sink
        public void begin(long j) {
            this.downstream.begin(j);
        }

        @Override // java8.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java8.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }

        @Override // java8.util.stream.Sink
        public void accept(int i) {
            SinkDefaults.reject();
        }

        @Override // java8.util.function.Consumer
        public void accept(Long l) {
            SinkDefaults.OfLong.accept(this, l);
        }

        @Override // java8.util.stream.Sink
        public void accept(double d) {
            SinkDefaults.reject();
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class ChainedDouble<E_OUT> implements OfDouble {
        protected final Sink<? super E_OUT> downstream;

        public ChainedDouble(Sink<? super E_OUT> sink) {
            this.downstream = (Sink) Objects.requireNonNull(sink);
        }

        @Override // java8.util.stream.Sink
        public void begin(long j) {
            this.downstream.begin(j);
        }

        @Override // java8.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java8.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }

        @Override // java8.util.stream.Sink
        public void accept(int i) {
            SinkDefaults.reject();
        }

        @Override // java8.util.stream.Sink
        public void accept(long j) {
            SinkDefaults.reject();
        }

        @Override // java8.util.function.Consumer
        public void accept(Double d) {
            SinkDefaults.OfDouble.accept(this, d);
        }
    }
}

package java8.util;

import java.util.Comparator;
import java8.util.function.Consumer;
import java8.util.function.Consumers;
/* loaded from: classes6.dex */
final class DelegatingSpliterator<T> implements Spliterator<T> {
    private final java.util.Spliterator<T> spliter;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DelegatingSpliterator(java.util.Spliterator<T> spliterator) {
        Objects.requireNonNull(spliterator);
        this.spliter = spliterator;
    }

    @Override // java8.util.Spliterator
    public boolean tryAdvance(Consumer<? super T> consumer) {
        boolean tryAdvance;
        tryAdvance = this.spliter.tryAdvance(new ConsumerDelegate(consumer));
        return tryAdvance;
    }

    @Override // java8.util.Spliterator
    public Spliterator<T> trySplit() {
        java.util.Spliterator trySplit;
        trySplit = this.spliter.trySplit();
        if (trySplit == null) {
            return null;
        }
        return new DelegatingSpliterator(trySplit);
    }

    @Override // java8.util.Spliterator
    public long estimateSize() {
        long estimateSize;
        estimateSize = this.spliter.estimateSize();
        return estimateSize;
    }

    @Override // java8.util.Spliterator
    public int characteristics() {
        int characteristics;
        characteristics = this.spliter.characteristics();
        return characteristics;
    }

    @Override // java8.util.Spliterator
    public void forEachRemaining(Consumer<? super T> consumer) {
        this.spliter.forEachRemaining(new ConsumerDelegate(consumer));
    }

    @Override // java8.util.Spliterator
    public long getExactSizeIfKnown() {
        long exactSizeIfKnown;
        exactSizeIfKnown = this.spliter.getExactSizeIfKnown();
        return exactSizeIfKnown;
    }

    @Override // java8.util.Spliterator
    public boolean hasCharacteristics(int i) {
        boolean hasCharacteristics;
        hasCharacteristics = this.spliter.hasCharacteristics(i);
        return hasCharacteristics;
    }

    @Override // java8.util.Spliterator
    public Comparator<? super T> getComparator() {
        Comparator<? super T> comparator;
        comparator = this.spliter.getComparator();
        return comparator;
    }

    /* loaded from: classes6.dex */
    private static final class ConsumerDelegate<T> implements java.util.function.Consumer<T> {
        private final Consumer<T> delegate;

        ConsumerDelegate(Consumer<T> consumer) {
            Objects.requireNonNull(consumer);
            this.delegate = consumer;
        }

        @Override // java.util.function.Consumer
        public void accept(T t) {
            this.delegate.accept(t);
        }

        @Override // java.util.function.Consumer
        public java.util.function.Consumer<T> andThen(final java.util.function.Consumer<? super T> consumer) {
            Objects.requireNonNull(consumer);
            return new ConsumerDelegate(Consumers.andThen(this.delegate, new Consumer<T>() { // from class: java8.util.DelegatingSpliterator.ConsumerDelegate.1
                @Override // java8.util.function.Consumer
                public void accept(T t) {
                    consumer.accept(t);
                }
            }));
        }
    }
}

package com.airbnb.epoxy;

import android.view.ViewParent;
import com.airbnb.epoxy.EpoxyHolder;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class EpoxyModelWithHolder<T extends EpoxyHolder> extends EpoxyModel<T> {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract T createNewHolder(ViewParent viewParent);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void bind(Object obj) {
        bind((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void bind(Object obj, EpoxyModel epoxyModel) {
        bind((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj), (EpoxyModel<?>) epoxyModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void bind(Object obj, List list) {
        bind((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj), (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ boolean onFailedToRecycleView(Object obj) {
        return onFailedToRecycleView((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(Object obj) {
        onViewAttachedToWindow((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(Object obj) {
        onViewDetachedFromWindow((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void onVisibilityChanged(float f, float f2, int i, int i2, Object obj) {
        onVisibilityChanged(f, f2, i, i2, (int) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void onVisibilityStateChanged(int i, Object obj) {
        onVisibilityStateChanged(i, (int) ((EpoxyHolder) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void unbind(Object obj) {
        unbind((EpoxyModelWithHolder<T>) ((EpoxyHolder) obj));
    }

    public EpoxyModelWithHolder() {
    }

    public EpoxyModelWithHolder(long j) {
        super(j);
    }

    public void bind(T t) {
        super.bind((EpoxyModelWithHolder<T>) t);
    }

    public void bind(T t, List<Object> list) {
        super.bind((EpoxyModelWithHolder<T>) t, list);
    }

    public void bind(T t, EpoxyModel<?> epoxyModel) {
        super.bind((EpoxyModelWithHolder<T>) t, epoxyModel);
    }

    public void unbind(T t) {
        super.unbind((EpoxyModelWithHolder<T>) t);
    }

    public void onVisibilityStateChanged(int i, T t) {
        super.onVisibilityStateChanged(i, (int) t);
    }

    public void onVisibilityChanged(float f, float f2, int i, int i2, T t) {
        super.onVisibilityChanged(f, f2, i, i2, (int) t);
    }

    public boolean onFailedToRecycleView(T t) {
        return super.onFailedToRecycleView((EpoxyModelWithHolder<T>) t);
    }

    public void onViewAttachedToWindow(T t) {
        super.onViewAttachedToWindow((EpoxyModelWithHolder<T>) t);
    }

    public void onViewDetachedFromWindow(T t) {
        super.onViewDetachedFromWindow((EpoxyModelWithHolder<T>) t);
    }
}

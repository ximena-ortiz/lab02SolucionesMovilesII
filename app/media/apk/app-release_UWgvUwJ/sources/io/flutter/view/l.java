package io.flutter.view;

import android.view.View;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final View f5239a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5240b;

    public l(View view, int i3) {
        this.f5239a = view;
        this.f5240b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f5240b == lVar.f5240b && this.f5239a.equals(lVar.f5239a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5239a.hashCode() + 31) * 31) + this.f5240b;
    }
}

package n;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
/* renamed from: n.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640e {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f5442a;

    /* renamed from: b  reason: collision with root package name */
    public final Configuration f5443b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5444c;

    public C0640e(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int hashCode;
        this.f5442a = colorStateList;
        this.f5443b = configuration;
        if (theme == null) {
            hashCode = 0;
        } else {
            hashCode = theme.hashCode();
        }
        this.f5444c = hashCode;
    }
}

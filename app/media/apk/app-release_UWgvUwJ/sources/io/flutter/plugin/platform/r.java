package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
/* loaded from: classes.dex */
public final class r extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final y f5109a;

    /* renamed from: b  reason: collision with root package name */
    public y f5110b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f5111c;

    public r(Context context, y yVar, Context context2) {
        super(context);
        this.f5109a = yVar;
        this.f5111c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("window".equals(str)) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i3 = 0; i3 < stackTrace.length && i3 < 11; i3++) {
                if (stackTrace[i3].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i3].getMethodName().equals("<init>")) {
                    return this.f5111c.getSystemService(str);
                }
            }
            if (this.f5110b == null) {
                this.f5110b = this.f5109a;
            }
            return this.f5110b;
        }
        return super.getSystemService(str);
    }
}

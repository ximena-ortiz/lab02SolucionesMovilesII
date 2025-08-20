package Z1;

import Y1.AbstractC0216v;
import Y1.Q;
import Y1.S;
import android.content.Context;
/* loaded from: classes.dex */
public final class d extends AbstractC0216v {

    /* renamed from: a  reason: collision with root package name */
    public final S f2687a;

    /* renamed from: b  reason: collision with root package name */
    public Context f2688b;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:14:0x002f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    static {
        /*
            java.lang.String r0 = "AndroidChannelBuilder"
            java.lang.Class<b2.h> r1 = b2.C0352h.class
            java.lang.Class<Y1.T> r2 = Y1.T.class
            java.lang.Class r1 = r1.asSubclass(r2)     // Catch: java.lang.ClassCastException -> L28
            r2 = 0
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch: java.lang.Exception -> L21
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Exception -> L21
            Y1.T r1 = (Y1.T) r1     // Catch: java.lang.Exception -> L21
            boolean r1 = r1.b()
            if (r1 != 0) goto L35
            java.lang.String r1 = "OkHttpChannelProvider.isAvailable() returned false"
            android.util.Log.w(r0, r1)
            goto L35
        L21:
            r1 = move-exception
            java.lang.String r2 = "Failed to construct OkHttpChannelProvider"
            android.util.Log.w(r0, r2, r1)
            goto L35
        L28:
            r1 = move-exception
            java.lang.String r2 = "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider"
            android.util.Log.w(r0, r2, r1)
            goto L35
        L2f:
            r1 = move-exception
            java.lang.String r2 = "Failed to find OkHttpChannelProvider"
            android.util.Log.w(r0, r2, r1)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.d.<clinit>():void");
    }

    public d(S s2) {
        this.f2687a = s2;
    }

    @Override // Y1.AbstractC0215u, Y1.S
    public final Q a() {
        return new c(this.f2687a.a(), this.f2688b);
    }

    @Override // Y1.AbstractC0215u
    public final S d() {
        return this.f2687a;
    }
}

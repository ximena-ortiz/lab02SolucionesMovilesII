package B2;

import java.util.concurrent.CancellationException;
import l2.InterfaceC0625d;
import l2.InterfaceC0628g;
/* renamed from: B2.e0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0011e0 extends InterfaceC0628g {
    InterfaceC0024o attachChild(InterfaceC0026q interfaceC0026q);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    z2.b getChildren();

    O invokeOnCompletion(u2.l lVar);

    O invokeOnCompletion(boolean z3, boolean z4, u2.l lVar);

    boolean isActive();

    Object join(InterfaceC0625d interfaceC0625d);

    boolean start();
}

package c;

import java.util.ListIterator;
import k2.C0602e;
import y.C0837B;
/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.j implements u2.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f3651b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(x xVar, int i3) {
        super(0);
        this.f3650a = i3;
        this.f3651b = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // u2.a
    public final Object invoke() {
        ?? r3;
        switch (this.f3650a) {
            case 0:
                this.f3651b.a();
                return j2.i.f5311a;
            case 1:
                x xVar = this.f3651b;
                C0837B c0837b = xVar.f3665c;
                if (c0837b == null) {
                    C0602e c0602e = xVar.f3664b;
                    ListIterator listIterator = c0602e.listIterator(c0602e.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((C0837B) r3).f5963a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    c0837b = r3;
                }
                xVar.f3665c = null;
                if (c0837b != null) {
                    c0837b.a();
                }
                return j2.i.f5311a;
            default:
                this.f3651b.a();
                return j2.i.f5311a;
        }
    }
}

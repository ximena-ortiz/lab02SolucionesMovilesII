package Y0;

import java.util.HashMap;
import y0.C0881n;
/* renamed from: Y0.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0191s implements InterfaceC0174a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2376a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2377b;

    public C0191s(int i3) {
        switch (i3) {
            case 1:
                this.f2376a = new HashMap();
                this.f2377b = new HashMap();
                return;
            default:
                this.f2376a = new HashMap();
                this.f2377b = new HashMap();
                return;
        }
    }

    public void a(C0881n c0881n) {
        HashMap hashMap = this.f2377b;
        Object obj = hashMap.get(c0881n);
        hashMap.remove(c0881n);
        this.f2376a.remove(obj);
    }

    @Override // Y0.InterfaceC0174a
    public V0.e b(String str) {
        return (V0.e) this.f2376a.get(str);
    }

    @Override // Y0.InterfaceC0174a
    public V0.i d(String str) {
        return (V0.i) this.f2377b.get(str);
    }

    @Override // Y0.InterfaceC0174a
    public void e(V0.e eVar) {
        this.f2376a.put(eVar.f1741a, eVar);
    }

    @Override // Y0.InterfaceC0174a
    public void f(V0.i iVar) {
        this.f2377b.put(iVar.f1755a, iVar);
    }
}

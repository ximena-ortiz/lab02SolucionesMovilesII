package Q1;

import W1.C0170w;
import W1.s0;
import W1.x0;
import java.util.ArrayList;
import java.util.List;
import n0.AbstractC0644a;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class x implements x0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1460a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1461b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ B.d f1462c;

    public /* synthetic */ x(ArrayList arrayList, B.d dVar, int i3) {
        this.f1460a = i3;
        this.f1461b = arrayList;
        this.f1462c = dVar;
    }

    @Override // W1.x0
    public void a(Object obj) {
        switch (this.f1460a) {
            case 2:
                ArrayList arrayList = this.f1461b;
                arrayList.add(0, (H) obj);
                this.f1462c.b(arrayList);
                return;
            case 3:
            case 27:
            default:
                ArrayList arrayList2 = this.f1461b;
                arrayList2.add(0, (s0) obj);
                this.f1462c.b(arrayList2);
                return;
            case 4:
                Void r3 = (Void) obj;
                ArrayList arrayList3 = this.f1461b;
                arrayList3.add(0, null);
                this.f1462c.b(arrayList3);
                return;
            case 5:
                Void r32 = (Void) obj;
                ArrayList arrayList4 = this.f1461b;
                arrayList4.add(0, null);
                this.f1462c.b(arrayList4);
                return;
            case 6:
                Void r33 = (Void) obj;
                ArrayList arrayList5 = this.f1461b;
                arrayList5.add(0, null);
                this.f1462c.b(arrayList5);
                return;
            case 7:
                ArrayList arrayList6 = this.f1461b;
                arrayList6.add(0, (R1.j) obj);
                this.f1462c.b(arrayList6);
                return;
            case 8:
                ArrayList arrayList7 = this.f1461b;
                arrayList7.add(0, (List) obj);
                this.f1462c.b(arrayList7);
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                ArrayList arrayList8 = this.f1461b;
                arrayList8.add(0, (R1.i) obj);
                this.f1462c.b(arrayList8);
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                ArrayList arrayList9 = this.f1461b;
                arrayList9.add(0, (S1.r) obj);
                this.f1462c.b(arrayList9);
                return;
            case 11:
                Void r34 = (Void) obj;
                ArrayList arrayList10 = this.f1461b;
                arrayList10.add(0, null);
                this.f1462c.b(arrayList10);
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                Void r35 = (Void) obj;
                ArrayList arrayList11 = this.f1461b;
                arrayList11.add(0, null);
                this.f1462c.b(arrayList11);
                return;
            case 13:
                ArrayList arrayList12 = this.f1461b;
                arrayList12.add(0, (S1.r) obj);
                this.f1462c.b(arrayList12);
                return;
            case 14:
                Void r36 = (Void) obj;
                ArrayList arrayList13 = this.f1461b;
                arrayList13.add(0, null);
                this.f1462c.b(arrayList13);
                return;
            case 15:
                ArrayList arrayList14 = this.f1461b;
                arrayList14.add(0, (S1.v) obj);
                this.f1462c.b(arrayList14);
                return;
            case 16:
                ArrayList arrayList15 = this.f1461b;
                arrayList15.add(0, (List) obj);
                this.f1462c.b(arrayList15);
                return;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Void r37 = (Void) obj;
                ArrayList arrayList16 = this.f1461b;
                arrayList16.add(0, null);
                this.f1462c.b(arrayList16);
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                Void r38 = (Void) obj;
                ArrayList arrayList17 = this.f1461b;
                arrayList17.add(0, null);
                this.f1462c.b(arrayList17);
                return;
            case 19:
                ArrayList arrayList18 = this.f1461b;
                arrayList18.add(0, (S1.v) obj);
                this.f1462c.b(arrayList18);
                return;
            case 20:
                Void r39 = (Void) obj;
                ArrayList arrayList19 = this.f1461b;
                arrayList19.add(0, null);
                this.f1462c.b(arrayList19);
                return;
            case 21:
                Void r310 = (Void) obj;
                ArrayList arrayList20 = this.f1461b;
                arrayList20.add(0, null);
                this.f1462c.b(arrayList20);
                return;
            case 22:
                Void r311 = (Void) obj;
                ArrayList arrayList21 = this.f1461b;
                arrayList21.add(0, null);
                this.f1462c.b(arrayList21);
                return;
            case 23:
                Void r312 = (Void) obj;
                ArrayList arrayList22 = this.f1461b;
                arrayList22.add(0, null);
                this.f1462c.b(arrayList22);
                return;
            case 24:
                Void r313 = (Void) obj;
                ArrayList arrayList23 = this.f1461b;
                arrayList23.add(0, null);
                this.f1462c.b(arrayList23);
                return;
            case 25:
                Void r314 = (Void) obj;
                ArrayList arrayList24 = this.f1461b;
                arrayList24.add(0, null);
                this.f1462c.b(arrayList24);
                return;
            case 26:
                Void r315 = (Void) obj;
                ArrayList arrayList25 = this.f1461b;
                arrayList25.add(0, null);
                this.f1462c.b(arrayList25);
                return;
            case 28:
                ArrayList arrayList26 = this.f1461b;
                arrayList26.add(0, (byte[]) obj);
                this.f1462c.b(arrayList26);
                return;
        }
    }

    @Override // W1.x0
    public void b(C0170w c0170w) {
        switch (this.f1460a) {
            case 28:
                this.f1462c.b(n1.C.B(c0170w));
                return;
            default:
                this.f1462c.b(n1.C.B(c0170w));
                return;
        }
    }

    public void c(Exception exc) {
        switch (this.f1460a) {
            case 0:
                this.f1462c.b(AbstractC0832d.D(exc));
                return;
            case 1:
                this.f1462c.b(AbstractC0832d.D(exc));
                return;
            case 2:
                this.f1462c.b(AbstractC0832d.D(exc));
                return;
            case 3:
                this.f1462c.b(AbstractC0832d.D(exc));
                return;
            case 4:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case 5:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case 6:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case 7:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case 8:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                this.f1462c.b(AbstractC0644a.P(exc));
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 11:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 13:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 14:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 15:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 16:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 19:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 20:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 21:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 22:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 23:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 24:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            case 25:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
            default:
                this.f1462c.b(AbstractC0708h.a0(exc));
                return;
        }
    }

    public void d() {
        switch (this.f1460a) {
            case 0:
                ArrayList arrayList = this.f1461b;
                arrayList.add(0, null);
                this.f1462c.b(arrayList);
                return;
            case 1:
                ArrayList arrayList2 = this.f1461b;
                arrayList2.add(0, null);
                this.f1462c.b(arrayList2);
                return;
            case 2:
            default:
                ArrayList arrayList3 = this.f1461b;
                arrayList3.add(0, null);
                this.f1462c.b(arrayList3);
                return;
            case 3:
                ArrayList arrayList4 = this.f1461b;
                arrayList4.add(0, null);
                this.f1462c.b(arrayList4);
                return;
        }
    }
}

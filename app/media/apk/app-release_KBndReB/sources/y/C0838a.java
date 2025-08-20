package y;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import n1.H0;
import z.AbstractC0898d;
/* renamed from: y.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0838a implements G {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6057a;

    /* renamed from: b  reason: collision with root package name */
    public int f6058b;

    /* renamed from: c  reason: collision with root package name */
    public int f6059c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f6060e;

    /* renamed from: f  reason: collision with root package name */
    public int f6061f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6062g;

    /* renamed from: h  reason: collision with root package name */
    public String f6063h;

    /* renamed from: i  reason: collision with root package name */
    public int f6064i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f6065j;

    /* renamed from: k  reason: collision with root package name */
    public int f6066k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f6067l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f6068m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f6069n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f6070o;

    /* renamed from: p  reason: collision with root package name */
    public final J f6071p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6072q;

    /* renamed from: r  reason: collision with root package name */
    public int f6073r;

    public C0838a(J j3) {
        j3.H();
        C0858v c0858v = j3.f6008v;
        if (c0858v != null) {
            c0858v.f6178h.getClassLoader();
        }
        this.f6057a = new ArrayList();
        this.f6070o = false;
        this.f6073r = -1;
        this.f6071p = j3;
    }

    @Override // y.G
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f6062g) {
            this.f6071p.d.add(this);
            return true;
        }
        return true;
    }

    public final void b(P p3) {
        this.f6057a.add(p3);
        p3.d = this.f6058b;
        p3.f6045e = this.f6059c;
        p3.f6046f = this.d;
        p3.f6047g = this.f6060e;
    }

    public final void c(int i3) {
        P p3;
        if (!this.f6062g) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
        }
        ArrayList arrayList = this.f6057a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((P) arrayList.get(i4)).f6043b;
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.f6167r += i3;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Bump nesting of " + p3.f6043b + " to " + p3.f6043b.f6167r);
                }
            }
        }
    }

    public final int d(boolean z3) {
        if (!this.f6072q) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new S());
                f("  ", printWriter, true);
                printWriter.close();
            }
            this.f6072q = true;
            boolean z4 = this.f6062g;
            J j3 = this.f6071p;
            if (z4) {
                this.f6073r = j3.f5997j.getAndIncrement();
            } else {
                this.f6073r = -1;
            }
            j3.y(this, z3);
            return this.f6073r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void e(int i3, AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t, String str) {
        String str2 = abstractComponentCallbacksC0856t.f6145K;
        if (str2 != null) {
            AbstractC0898d.c(abstractComponentCallbacksC0856t, str2);
        }
        Class<?> cls = abstractComponentCallbacksC0856t.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = abstractComponentCallbacksC0856t.f6173y;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC0856t + ": was " + abstractComponentCallbacksC0856t.f6173y + " now " + str);
                }
                abstractComponentCallbacksC0856t.f6173y = str;
            }
            if (i3 != 0) {
                if (i3 != -1) {
                    int i4 = abstractComponentCallbacksC0856t.f6171w;
                    if (i4 != 0 && i4 != i3) {
                        throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC0856t + ": was " + abstractComponentCallbacksC0856t.f6171w + " now " + i3);
                    }
                    abstractComponentCallbacksC0856t.f6171w = i3;
                    abstractComponentCallbacksC0856t.f6172x = i3;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC0856t + " with tag " + str + " to container view with no id");
                }
            }
            b(new P(1, abstractComponentCallbacksC0856t));
            abstractComponentCallbacksC0856t.f6168s = this.f6071p;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f6063h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f6073r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f6072q);
            if (this.f6061f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f6061f));
            }
            if (this.f6058b != 0 || this.f6059c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6058b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6059c));
            }
            if (this.d != 0 || this.f6060e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6060e));
            }
            if (this.f6064i != 0 || this.f6065j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6064i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f6065j);
            }
            if (this.f6066k != 0 || this.f6067l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6066k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f6067l);
            }
        }
        ArrayList arrayList = this.f6057a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                P p3 = (P) arrayList.get(i3);
                switch (p3.f6042a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + p3.f6042a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(p3.f6043b);
                if (z3) {
                    if (p3.d != 0 || p3.f6045e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(p3.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(p3.f6045e));
                    }
                    if (p3.f6046f != 0 || p3.f6047g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(p3.f6046f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(p3.f6047g));
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f6073r >= 0) {
            sb.append(" #");
            sb.append(this.f6073r);
        }
        if (this.f6063h != null) {
            sb.append(" ");
            sb.append(this.f6063h);
        }
        sb.append("}");
        return sb.toString();
    }
}

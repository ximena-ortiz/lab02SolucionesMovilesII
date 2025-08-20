package Y1;

import a.AbstractC0221a;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class Y {
    public static final BitSet d;

    /* renamed from: a  reason: collision with root package name */
    public final String f2436a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f2437b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2438c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            bitSet.set(c3);
        }
        for (char c4 = 'a'; c4 <= 'z'; c4 = (char) (c4 + 1)) {
            bitSet.set(c4);
        }
        d = bitSet;
    }

    public Y(Object obj, String str, boolean z3) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC0832d.h(lowerCase, "name");
        AbstractC0832d.d("token must have at least 1 tchar", !lowerCase.isEmpty());
        if (lowerCase.equals("connection")) {
            b0.f2443c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i3 = 0; i3 < lowerCase.length(); i3++) {
            char charAt = lowerCase.charAt(i3);
            if ((!z3 || charAt != ':' || i3 != 0) && !d.get(charAt)) {
                throw new IllegalArgumentException(AbstractC0221a.q("Invalid character '%s' in key name '%s'", Character.valueOf(charAt), lowerCase));
            }
        }
        this.f2436a = lowerCase;
        this.f2437b = lowerCase.getBytes(E0.c.f486a);
        this.f2438c = obj;
    }

    public abstract Object a(byte[] bArr);

    public abstract byte[] b(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.f2436a.equals(((Y) obj).f2436a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2436a.hashCode();
    }

    public final String toString() {
        return W0.z.h(new StringBuilder("Key{name='"), this.f2436a, "'}");
    }
}

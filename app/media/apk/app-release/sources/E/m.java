package E;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final int f474a;

    /* renamed from: b  reason: collision with root package name */
    public final int f475b;

    /* renamed from: c  reason: collision with root package name */
    public final long f476c;
    public final long d;

    public m(int i3, int i4, long j3, long j4) {
        this.f474a = i3;
        this.f475b = i4;
        this.f476c = j3;
        this.d = j4;
    }

    public static m a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            m mVar = new m(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return mVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f474a);
            dataOutputStream.writeInt(this.f475b);
            dataOutputStream.writeLong(this.f476c);
            dataOutputStream.writeLong(this.d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f475b == mVar.f475b && this.f476c == mVar.f476c && this.f474a == mVar.f474a && this.d == mVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f475b), Long.valueOf(this.f476c), Integer.valueOf(this.f474a), Long.valueOf(this.d));
    }
}

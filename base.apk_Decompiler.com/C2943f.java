package y0;

import W1.l;
import android.database.Cursor;
import com.google.android.gms.internal.measurement.C2051g2;
import java.util.Arrays;
import n5.h;

/* renamed from: y0.f  reason: case insensitive filesystem */
public final class C2943f extends C2945h {

    /* renamed from: u  reason: collision with root package name */
    public int[] f23125u;

    /* renamed from: v  reason: collision with root package name */
    public long[] f23126v;

    /* renamed from: w  reason: collision with root package name */
    public double[] f23127w;

    /* renamed from: x  reason: collision with root package name */
    public String[] f23128x;

    /* renamed from: y  reason: collision with root package name */
    public byte[][] f23129y;

    /* renamed from: z  reason: collision with root package name */
    public Cursor f23130z;

    public static void p(Cursor cursor, int i6) {
        if (i6 < 0 || i6 >= cursor.getColumnCount()) {
            C2051g2.u(25, "column index out of range");
            throw null;
        }
    }

    public final long E(int i6) {
        a();
        Cursor r6 = r();
        p(r6, i6);
        return r6.getLong(i6);
    }

    public final void G(int i6, String str) {
        h.e("value", str);
        a();
        b(3, i6);
        this.f23125u[i6] = 3;
        this.f23128x[i6] = str;
    }

    public final boolean M(int i6) {
        a();
        Cursor r6 = r();
        p(r6, i6);
        return r6.isNull(i6);
    }

    public final String N(int i6) {
        a();
        f();
        Cursor cursor = this.f23130z;
        if (cursor != null) {
            p(cursor, i6);
            String columnName = cursor.getColumnName(i6);
            h.d("getColumnName(...)", columnName);
            return columnName;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final boolean O() {
        a();
        f();
        Cursor cursor = this.f23130z;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void b(int i6, int i7) {
        int i8 = i7 + 1;
        int[] iArr = this.f23125u;
        if (iArr.length < i8) {
            int[] copyOf = Arrays.copyOf(iArr, i8);
            h.d("copyOf(...)", copyOf);
            this.f23125u = copyOf;
        }
        if (i6 == 1) {
            long[] jArr = this.f23126v;
            if (jArr.length < i8) {
                long[] copyOf2 = Arrays.copyOf(jArr, i8);
                h.d("copyOf(...)", copyOf2);
                this.f23126v = copyOf2;
            }
        } else if (i6 == 2) {
            double[] dArr = this.f23127w;
            if (dArr.length < i8) {
                double[] copyOf3 = Arrays.copyOf(dArr, i8);
                h.d("copyOf(...)", copyOf3);
                this.f23127w = copyOf3;
            }
        } else if (i6 == 3) {
            String[] strArr = this.f23128x;
            if (strArr.length < i8) {
                Object[] copyOf4 = Arrays.copyOf(strArr, i8);
                h.d("copyOf(...)", copyOf4);
                this.f23128x = (String[]) copyOf4;
            }
        } else if (i6 == 4) {
            byte[][] bArr = this.f23129y;
            if (bArr.length < i8) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i8);
                h.d("copyOf(...)", copyOf5);
                this.f23129y = (byte[][]) copyOf5;
            }
        }
    }

    public final void c(int i6) {
        a();
        b(5, i6);
        this.f23125u[i6] = 5;
    }

    public final void close() {
        if (!this.f23134t) {
            a();
            this.f23125u = new int[0];
            this.f23126v = new long[0];
            this.f23127w = new double[0];
            this.f23128x = new String[0];
            this.f23129y = new byte[0][];
            reset();
        }
        this.f23134t = true;
    }

    public final void d(long j, int i6) {
        a();
        b(1, i6);
        this.f23125u[i6] = 1;
        this.f23126v[i6] = j;
    }

    public final void f() {
        if (this.f23130z == null) {
            this.f23130z = this.f23132r.l(new l(24, (Object) this));
        }
    }

    public final void g(int i6, byte[] bArr) {
        a();
        b(4, i6);
        this.f23125u[i6] = 4;
        this.f23129y[i6] = bArr;
    }

    public final String j(int i6) {
        a();
        Cursor r6 = r();
        p(r6, i6);
        String string = r6.getString(i6);
        h.d("getString(...)", string);
        return string;
    }

    public final int k() {
        a();
        f();
        Cursor cursor = this.f23130z;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    public final Cursor r() {
        Cursor cursor = this.f23130z;
        if (cursor != null) {
            return cursor;
        }
        C2051g2.u(21, "no row");
        throw null;
    }

    public final void reset() {
        a();
        Cursor cursor = this.f23130z;
        if (cursor != null) {
            cursor.close();
        }
        this.f23130z = null;
    }

    public final byte[] x(int i6) {
        a();
        Cursor r6 = r();
        p(r6, i6);
        byte[] blob = r6.getBlob(i6);
        h.d("getBlob(...)", blob);
        return blob;
    }
}

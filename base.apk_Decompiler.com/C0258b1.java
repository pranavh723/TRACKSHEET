package O4;

import B2.B;
import P4.t;
import java.io.OutputStream;
import java.util.ArrayList;

/* renamed from: O4.b1  reason: case insensitive filesystem */
public final class C0258b1 extends OutputStream {

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f4055r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    public t f4056s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0264d1 f4057t;

    public C0258b1(C0264d1 d1Var) {
        this.f4057t = d1Var;
    }

    public final void write(int i6) {
        t tVar = this.f4056s;
        if (tVar == null || tVar.f4926b <= 0) {
            write(new byte[]{(byte) i6}, 0, 1);
            return;
        }
        tVar.f4925a.c0((byte) i6);
        tVar.f4926b--;
        tVar.f4927c++;
    }

    public final void write(byte[] bArr, int i6, int i7) {
        t tVar = this.f4056s;
        ArrayList arrayList = this.f4055r;
        C0264d1 d1Var = this.f4057t;
        if (tVar == null) {
            d1Var.f4094x.getClass();
            t f6 = B.f(i7);
            this.f4056s = f6;
            arrayList.add(f6);
        }
        while (i7 > 0) {
            int min = Math.min(i7, this.f4056s.f4926b);
            if (min == 0) {
                int max = Math.max(i7, this.f4056s.f4927c * 2);
                d1Var.f4094x.getClass();
                t f7 = B.f(max);
                this.f4056s = f7;
                arrayList.add(f7);
            } else {
                this.f4056s.a(bArr, i6, min);
                i6 += min;
                i7 -= min;
            }
        }
    }
}

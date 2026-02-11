package O4;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* renamed from: O4.z  reason: case insensitive filesystem */
public final class C0327z extends C0259c {

    /* renamed from: v  reason: collision with root package name */
    public static final d2 f4306v = new d2(2);

    /* renamed from: w  reason: collision with root package name */
    public static final d2 f4307w = new d2(3);

    /* renamed from: x  reason: collision with root package name */
    public static final d2 f4308x = new d2(4);

    /* renamed from: y  reason: collision with root package name */
    public static final d2 f4309y = new d2(5);

    /* renamed from: z  reason: collision with root package name */
    public static final d2 f4310z = new d2(6);

    /* renamed from: r  reason: collision with root package name */
    public final ArrayDeque f4311r;

    /* renamed from: s  reason: collision with root package name */
    public ArrayDeque f4312s;

    /* renamed from: t  reason: collision with root package name */
    public int f4313t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f4314u;

    public C0327z() {
        new ArrayDeque(2);
        this.f4311r = new ArrayDeque();
    }

    public final int B() {
        return this.f4313t;
    }

    public final void D(int i6) {
        R(f4307w, i6, (Object) null, 0);
    }

    public final void F(C0259c cVar) {
        boolean z3;
        boolean z6 = this.f4314u;
        ArrayDeque arrayDeque = this.f4311r;
        if (!z6 || !arrayDeque.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!(cVar instanceof C0327z)) {
            arrayDeque.add(cVar);
            this.f4313t = cVar.B() + this.f4313t;
        } else {
            C0327z zVar = (C0327z) cVar;
            while (!zVar.f4311r.isEmpty()) {
                arrayDeque.add((C0259c) zVar.f4311r.remove());
            }
            this.f4313t += zVar.f4313t;
            zVar.f4313t = 0;
            zVar.close();
        }
        if (z3) {
            ((C0259c) arrayDeque.peek()).b();
        }
    }

    public final void L() {
        boolean z3 = this.f4314u;
        ArrayDeque arrayDeque = this.f4311r;
        if (z3) {
            this.f4312s.add((C0259c) arrayDeque.remove());
            C0259c cVar = (C0259c) arrayDeque.peek();
            if (cVar != null) {
                cVar.b();
                return;
            }
            return;
        }
        ((C0259c) arrayDeque.remove()).close();
    }

    public final int P(C0324y yVar, int i6, Object obj, int i7) {
        a(i6);
        ArrayDeque arrayDeque = this.f4311r;
        if (!arrayDeque.isEmpty() && ((C0259c) arrayDeque.peek()).B() == 0) {
            L();
        }
        while (i6 > 0 && !arrayDeque.isEmpty()) {
            C0259c cVar = (C0259c) arrayDeque.peek();
            int min = Math.min(i6, cVar.B());
            i7 = yVar.b(cVar, min, obj, i7);
            i6 -= min;
            this.f4313t -= min;
            if (((C0259c) arrayDeque.peek()).B() == 0) {
                L();
            }
        }
        if (i6 <= 0) {
            return i7;
        }
        throw new AssertionError("Failed executing read operation");
    }

    public final int R(d2 d2Var, int i6, Object obj, int i7) {
        try {
            return P(d2Var, i6, obj, i7);
        } catch (IOException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void b() {
        ArrayDeque arrayDeque = this.f4312s;
        ArrayDeque arrayDeque2 = this.f4311r;
        if (arrayDeque == null) {
            this.f4312s = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f4312s.isEmpty()) {
            ((C0259c) this.f4312s.remove()).close();
        }
        this.f4314u = true;
        C0259c cVar = (C0259c) arrayDeque2.peek();
        if (cVar != null) {
            cVar.b();
        }
    }

    public final void close() {
        while (true) {
            ArrayDeque arrayDeque = this.f4311r;
            if (arrayDeque.isEmpty()) {
                break;
            }
            ((C0259c) arrayDeque.remove()).close();
        }
        if (this.f4312s != null) {
            while (!this.f4312s.isEmpty()) {
                ((C0259c) this.f4312s.remove()).close();
            }
        }
    }

    public final boolean f() {
        Iterator it = this.f4311r.iterator();
        while (it.hasNext()) {
            if (!((C0259c) it.next()).f()) {
                return false;
            }
        }
        return true;
    }

    public final C0259c p(int i6) {
        C0259c cVar;
        int i7;
        C0259c cVar2;
        if (i6 <= 0) {
            return C0317v1.f4281a;
        }
        a(i6);
        this.f4313t -= i6;
        C0327z zVar = null;
        C0327z zVar2 = null;
        while (true) {
            ArrayDeque arrayDeque = this.f4311r;
            C0259c cVar3 = (C0259c) arrayDeque.peek();
            int B6 = cVar3.B();
            if (B6 > i6) {
                cVar = cVar3.p(i6);
                i7 = 0;
            } else {
                if (this.f4314u) {
                    cVar2 = cVar3.p(B6);
                    L();
                } else {
                    cVar2 = (C0259c) arrayDeque.poll();
                }
                C0259c cVar4 = cVar2;
                i7 = i6 - B6;
                cVar = cVar4;
            }
            if (zVar == null) {
                zVar = cVar;
            } else {
                if (zVar2 == null) {
                    int i8 = 2;
                    if (i7 != 0) {
                        i8 = Math.min(arrayDeque.size() + 2, 16);
                    }
                    zVar2 = new C0327z(i8);
                    zVar2.F(zVar);
                    zVar = zVar2;
                }
                zVar2.F(cVar);
            }
            if (i7 <= 0) {
                return zVar;
            }
            i6 = i7;
        }
    }

    public final void r(OutputStream outputStream, int i6) {
        P(f4310z, i6, outputStream, 0);
    }

    public final void reset() {
        if (this.f4314u) {
            ArrayDeque arrayDeque = this.f4311r;
            C0259c cVar = (C0259c) arrayDeque.peek();
            if (cVar != null) {
                int B6 = cVar.B();
                cVar.reset();
                this.f4313t = (cVar.B() - B6) + this.f4313t;
            }
            while (true) {
                C0259c cVar2 = (C0259c) this.f4312s.pollLast();
                if (cVar2 != null) {
                    cVar2.reset();
                    arrayDeque.addFirst(cVar2);
                    this.f4313t = cVar2.B() + this.f4313t;
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    public final void t(ByteBuffer byteBuffer) {
        R(f4309y, byteBuffer.remaining(), byteBuffer, 0);
    }

    public final void u(byte[] bArr, int i6, int i7) {
        R(f4308x, i7, bArr, i6);
    }

    public final int y() {
        return R(f4306v, 1, (Object) null, 0);
    }

    public C0327z(int i6) {
        new ArrayDeque(2);
        this.f4311r = new ArrayDeque(i6);
    }
}

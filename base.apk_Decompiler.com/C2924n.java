package x5;

import java.util.concurrent.CancellationException;
import m5.q;
import n5.h;

/* renamed from: x5.n  reason: case insensitive filesystem */
public final class C2924n {

    /* renamed from: a  reason: collision with root package name */
    public final Object f23035a;

    /* renamed from: b  reason: collision with root package name */
    public final C2915e f23036b;

    /* renamed from: c  reason: collision with root package name */
    public final q f23037c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f23038d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f23039e;

    public C2924n(Object obj, C2915e eVar, q qVar, Object obj2, Throwable th) {
        this.f23035a = obj;
        this.f23036b = eVar;
        this.f23037c = qVar;
        this.f23038d = obj2;
        this.f23039e = th;
    }

    public static C2924n a(C2924n nVar, C2915e eVar, CancellationException cancellationException, int i6) {
        Object obj = nVar.f23035a;
        if ((i6 & 2) != 0) {
            eVar = nVar.f23036b;
        }
        C2915e eVar2 = eVar;
        q qVar = nVar.f23037c;
        Object obj2 = nVar.f23038d;
        Throwable th = cancellationException;
        if ((i6 & 16) != 0) {
            th = nVar.f23039e;
        }
        nVar.getClass();
        return new C2924n(obj, eVar2, qVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2924n)) {
            return false;
        }
        C2924n nVar = (C2924n) obj;
        if (h.a(this.f23035a, nVar.f23035a) && h.a(this.f23036b, nVar.f23036b) && h.a(this.f23037c, nVar.f23037c) && h.a(this.f23038d, nVar.f23038d) && h.a(this.f23039e, nVar.f23039e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        Object obj = this.f23035a;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        int i11 = i6 * 31;
        C2915e eVar = this.f23036b;
        if (eVar == null) {
            i7 = 0;
        } else {
            i7 = eVar.hashCode();
        }
        int i12 = (i11 + i7) * 31;
        q qVar = this.f23037c;
        if (qVar == null) {
            i8 = 0;
        } else {
            i8 = qVar.hashCode();
        }
        int i13 = (i12 + i8) * 31;
        Object obj2 = this.f23038d;
        if (obj2 == null) {
            i9 = 0;
        } else {
            i9 = obj2.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        Throwable th = this.f23039e;
        if (th != null) {
            i10 = th.hashCode();
        }
        return i14 + i10;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f23035a + ", cancelHandler=" + this.f23036b + ", onCancellation=" + this.f23037c + ", idempotentResume=" + this.f23038d + ", cancelCause=" + this.f23039e + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2924n(Object obj, C2915e eVar, q qVar, CancellationException cancellationException, int i6) {
        this(obj, (i6 & 2) != 0 ? null : eVar, (i6 & 4) != 0 ? null : qVar, (Object) null, (Throwable) (i6 & 16) != 0 ? null : cancellationException);
    }
}

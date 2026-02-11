package S3;

import P3.e;
import P3.i;
import X2.B;
import X2.D;
import X2.E;
import X2.F;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: S3.s  reason: case insensitive filesystem */
public final class C0396s implements C0379a {

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f5625r;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f5626s;

    public C0396s(int i6) {
        switch (i6) {
            case 1:
                this.f5625r = new HashMap();
                this.f5626s = new HashMap();
                return;
            default:
                this.f5625r = new HashMap();
                this.f5626s = new HashMap();
                return;
        }
    }

    public e a(String str) {
        return (e) this.f5625r.get(str);
    }

    public i b(String str) {
        return (i) this.f5626s.get(str);
    }

    public void c(B b6) {
        if (b6 != null) {
            D d6 = new D(b6.f6624a, b6.f6625b);
            HashMap hashMap = this.f5625r;
            if (hashMap.containsKey(d6)) {
                B b7 = (B) hashMap.get(d6);
                if (!b7.equals(b6) || !b6.equals(b7)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + d6);
                }
                return;
            }
            hashMap.put(d6, b6);
            return;
        }
        throw new NullPointerException("primitive constructor must be non-null");
    }

    public void d(e eVar) {
        this.f5625r.put(eVar.f4767a, eVar);
    }

    public void e(i iVar) {
        this.f5626s.put(iVar.f4784a, iVar);
    }

    public void f(F f6) {
        Class c2 = f6.c();
        HashMap hashMap = this.f5626s;
        if (hashMap.containsKey(c2)) {
            F f7 = (F) hashMap.get(c2);
            if (!f7.equals(f6) || !f6.equals(f7)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + c2);
            }
            return;
        }
        hashMap.put(c2, f6);
    }

    public C0396s(E e4) {
        this.f5625r = new HashMap(e4.f6629a);
        this.f5626s = new HashMap(e4.f6630b);
    }
}

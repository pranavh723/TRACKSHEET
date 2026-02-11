package P0;

import com.google.android.gms.internal.measurement.E1;
import m5.l;
import n.C2477s;
import n5.h;

public final class g extends E1 {

    /* renamed from: b  reason: collision with root package name */
    public final Object f4462b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4463c;

    /* renamed from: d  reason: collision with root package name */
    public final a f4464d;

    public g(Object obj, int i6, a aVar) {
        h.e("value", obj);
        C2477s.o(i6, "verificationMode");
        this.f4462b = obj;
        this.f4463c = i6;
        this.f4464d = aVar;
    }

    public final E1 F(String str, l lVar) {
        Object obj = this.f4462b;
        if (((Boolean) lVar.d(obj)).booleanValue()) {
            return this;
        }
        return new f(obj, str, this.f4464d, this.f4463c);
    }

    public final Object f() {
        return this.f4462b;
    }
}

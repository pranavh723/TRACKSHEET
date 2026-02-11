package v1;

import D1.a;
import android.content.Context;
import n.C2477s;

/* renamed from: v1.b  reason: case insensitive filesystem */
public final class C2749b extends C2750c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f22099a;

    /* renamed from: b  reason: collision with root package name */
    public final a f22100b;

    /* renamed from: c  reason: collision with root package name */
    public final a f22101c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22102d;

    public C2749b(Context context, a aVar, a aVar2, String str) {
        if (context != null) {
            this.f22099a = context;
            if (aVar != null) {
                this.f22100b = aVar;
                if (aVar2 != null) {
                    this.f22101c = aVar2;
                    if (str != null) {
                        this.f22102d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2750c) {
            C2750c cVar = (C2750c) obj;
            if (this.f22099a.equals(((C2749b) cVar).f22099a)) {
                C2749b bVar = (C2749b) cVar;
                if (!this.f22100b.equals(bVar.f22100b) || !this.f22101c.equals(bVar.f22101c) || !this.f22102d.equals(bVar.f22102d)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f22099a.hashCode() ^ 1000003) * 1000003) ^ this.f22100b.hashCode()) * 1000003) ^ this.f22101c.hashCode()) * 1000003) ^ this.f22102d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f22099a);
        sb.append(", wallClock=");
        sb.append(this.f22100b);
        sb.append(", monotonicClock=");
        sb.append(this.f22101c);
        sb.append(", backendName=");
        return C2477s.h(sb, this.f22102d, "}");
    }
}

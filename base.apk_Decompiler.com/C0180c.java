package M4;

import B2.C0044k0;
import C3.a;
import W3.k;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import o2.C2502a;
import w2.C2770b;
import w4.C2801C;

/* renamed from: M4.c  reason: case insensitive filesystem */
public final class C0180c {

    /* renamed from: i  reason: collision with root package name */
    public static final C0180c f3113i;

    /* renamed from: a  reason: collision with root package name */
    public final C0193p f3114a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3115b;

    /* renamed from: c  reason: collision with root package name */
    public final k f3116c;

    /* renamed from: d  reason: collision with root package name */
    public final Object[][] f3117d;

    /* renamed from: e  reason: collision with root package name */
    public final List f3118e;

    /* renamed from: f  reason: collision with root package name */
    public final Boolean f3119f;

    /* renamed from: g  reason: collision with root package name */
    public final Integer f3120g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f3121h;

    /* JADX WARNING: type inference failed for: r0v0, types: [w2.b, java.lang.Object] */
    static {
        ? obj = new Object();
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = 0;
        obj.f22184u = (Object[][]) Array.newInstance(Object.class, iArr);
        obj.f22185v = Collections.EMPTY_LIST;
        f3113i = new C0180c(obj);
    }

    public C0180c(C2770b bVar) {
        this.f3114a = (C0193p) bVar.f22181r;
        this.f3115b = (Executor) bVar.f22182s;
        this.f3116c = (k) bVar.f22183t;
        this.f3117d = (Object[][]) bVar.f22184u;
        this.f3118e = (List) bVar.f22185v;
        this.f3119f = (Boolean) bVar.f22186w;
        this.f3120g = (Integer) bVar.f22187x;
        this.f3121h = (Integer) bVar.f22188y;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [w2.b, java.lang.Object] */
    public static C2770b b(C0180c cVar) {
        ? obj = new Object();
        obj.f22181r = cVar.f3114a;
        obj.f22182s = cVar.f3115b;
        obj.f22183t = cVar.f3116c;
        obj.f22184u = cVar.f3117d;
        obj.f22185v = cVar.f3118e;
        obj.f22186w = cVar.f3119f;
        obj.f22187x = cVar.f3120g;
        obj.f22188y = cVar.f3121h;
        return obj;
    }

    public final Object a(a aVar) {
        C2801C.i(Constants.KEY, aVar);
        int i6 = 0;
        while (true) {
            Object[][] objArr = this.f3117d;
            if (i6 >= objArr.length) {
                return null;
            }
            if (aVar.equals(objArr[i6][0])) {
                return objArr[i6][1];
            }
            i6++;
        }
    }

    public final C0180c c(a aVar, Object obj) {
        Object[][] objArr;
        int i6;
        C2801C.i(Constants.KEY, aVar);
        C2770b b6 = b(this);
        int i7 = 0;
        while (true) {
            objArr = this.f3117d;
            if (i7 >= objArr.length) {
                i7 = -1;
                break;
            } else if (aVar.equals(objArr[i7][0])) {
                break;
            } else {
                i7++;
            }
        }
        int length = objArr.length;
        if (i7 == -1) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = length + i6;
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, iArr);
        b6.f22184u = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        if (i7 == -1) {
            ((Object[][]) b6.f22184u)[objArr.length] = new Object[]{aVar, obj};
        } else {
            ((Object[][]) b6.f22184u)[i7] = new Object[]{aVar, obj};
        }
        return new C0180c(b6);
    }

    public final String toString() {
        Class<?> cls;
        C0044k0 s6 = C2502a.s(this);
        s6.c("deadline", this.f3114a);
        s6.c("authority", (Object) null);
        s6.c("callCredentials", this.f3116c);
        Executor executor = this.f3115b;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        s6.c("executor", cls);
        s6.c("compressorName", (Object) null);
        s6.c("customOptions", Arrays.deepToString(this.f3117d));
        s6.d("waitForReady", Boolean.TRUE.equals(this.f3119f));
        s6.c("maxInboundMessageSize", this.f3120g);
        s6.c("maxOutboundMessageSize", this.f3121h);
        s6.c("streamTracerFactories", this.f3118e);
        return s6.toString();
    }
}

package O4;

import C3.a;
import J2.b;
import M4.C0180c;
import M4.C0183f;
import M4.C0184g;
import M4.C0185h;
import M4.E;
import M4.U;
import M4.X;
import M4.Z;
import M4.j0;
import M4.k0;
import N2.d;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.c0  reason: case insensitive filesystem */
public abstract class C0260c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f4060a = Logger.getLogger(C0260c0.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final Set f4061b = Collections.unmodifiableSet(EnumSet.of(j0.OK, new j0[]{j0.INVALID_ARGUMENT, j0.NOT_FOUND, j0.ALREADY_EXISTS, j0.FAILED_PRECONDITION, j0.ABORTED, j0.OUT_OF_RANGE, j0.DATA_LOSS}));

    /* renamed from: c  reason: collision with root package name */
    public static final U f4062c = new U("grpc-timeout", new d2(12));

    /* renamed from: d  reason: collision with root package name */
    public static final U f4063d;

    /* renamed from: e  reason: collision with root package name */
    public static final X f4064e = E.a("grpc-accept-encoding", new d2(11));

    /* renamed from: f  reason: collision with root package name */
    public static final U f4065f;

    /* renamed from: g  reason: collision with root package name */
    public static final X f4066g = E.a("accept-encoding", new d2(11));

    /* renamed from: h  reason: collision with root package name */
    public static final U f4067h;

    /* renamed from: i  reason: collision with root package name */
    public static final U f4068i;
    public static final U j;

    /* renamed from: k  reason: collision with root package name */
    public static final U f4069k;

    /* renamed from: l  reason: collision with root package name */
    public static final long f4070l;

    /* renamed from: m  reason: collision with root package name */
    public static final C0308s1 f4071m = new C0308s1();

    /* renamed from: n  reason: collision with root package name */
    public static final a f4072n = new a("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", 3);

    /* renamed from: o  reason: collision with root package name */
    public static final C0254a0 f4073o = new Object();

    /* renamed from: p  reason: collision with root package name */
    public static final d2 f4074p = new d2(8);

    /* renamed from: q  reason: collision with root package name */
    public static final d2 f4075q = new d2(9);

    /* renamed from: r  reason: collision with root package name */
    public static final d2 f4076r = new d2(10);

    /* JADX WARNING: type inference failed for: r0v13, types: [O4.a0, java.lang.Object] */
    static {
        Charset.forName("US-ASCII");
        C0185h hVar = Z.f3095d;
        f4063d = new U("grpc-encoding", hVar);
        f4065f = new U("content-encoding", hVar);
        f4067h = new U("content-length", hVar);
        f4068i = new U("content-type", hVar);
        j = new U("te", hVar);
        f4069k = new U("user-agent", hVar);
        b.f2501t.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f4070l = timeUnit.toNanos(20);
        TimeUnit.HOURS.toNanos(2);
        timeUnit.toNanos(20);
    }

    public static URI a(String str) {
        String str2;
        C2801C.i("authority", str);
        try {
            str2 = str;
            try {
                return new URI((String) null, str2, (String) null, (String) null, (String) null);
            } catch (URISyntaxException e4) {
                e = e4;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e6) {
            e = e6;
            str2 = str;
            throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e4) {
            f4060a.log(Level.WARNING, "exception caught in closeQuietly", e4);
        }
    }

    public static C0184g[] c(C0180c cVar, Z z3, int i6, boolean z6) {
        List list = cVar.f3118e;
        int size = list.size();
        C0184g[] gVarArr = new C0184g[(size + 1)];
        C0180c cVar2 = C0180c.f3113i;
        K2.b bVar = new K2.b(cVar, i6, z6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            gVarArr[i7] = ((C0183f) list.get(i7)).a(bVar, z3);
        }
        gVarArr[size] = f4073o;
        return gVarArr;
    }

    public static String d(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static d e(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, new Object[]{0});
        return new d(Executors.defaultThreadFactory(), str, new AtomicLong(0), bool);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static O4.C0318w f(M4.I r5, boolean r6) {
        /*
            M4.w r0 = r5.f3067a
            r1 = 0
            if (r0 == 0) goto L_0x001b
            java.lang.Object r0 = r0.e()
            O4.r0 r0 = (O4.C0304r0) r0
            O4.n0 r2 = r0.f4239v
            if (r2 == 0) goto L_0x0010
            goto L_0x001c
        L_0x0010:
            M4.p0 r2 = r0.f4228k
            O4.j0 r3 = new O4.j0
            r4 = 1
            r3.<init>(r0, r4)
            r2.execute(r3)
        L_0x001b:
            r2 = r1
        L_0x001c:
            if (r2 == 0) goto L_0x0029
            V4.r r5 = r5.f3068b
            if (r5 != 0) goto L_0x0023
            return r2
        L_0x0023:
            O4.W r6 = new O4.W
            r6.<init>((V4.r) r5, (O4.Y0) r2)
            return r6
        L_0x0029:
            M4.k0 r0 = r5.f3069c
            boolean r2 = r0.e()
            if (r2 != 0) goto L_0x004f
            boolean r5 = r5.f3070d
            if (r5 == 0) goto L_0x0041
            O4.W r5 = new O4.W
            M4.k0 r6 = h(r0)
            O4.u r0 = O4.C0312u.f4272t
            r5.<init>((M4.k0) r6, (O4.C0312u) r0)
            return r5
        L_0x0041:
            if (r6 != 0) goto L_0x004f
            O4.W r5 = new O4.W
            M4.k0 r6 = h(r0)
            O4.u r0 = O4.C0312u.f4270r
            r5.<init>((M4.k0) r6, (O4.C0312u) r0)
            return r5
        L_0x004f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0260c0.f(M4.I, boolean):O4.w");
    }

    public static k0 g(int i6) {
        j0 j0Var;
        if (i6 < 100 || i6 >= 200) {
            if (i6 != 400) {
                if (i6 == 401) {
                    j0Var = j0.UNAUTHENTICATED;
                } else if (i6 == 403) {
                    j0Var = j0.PERMISSION_DENIED;
                } else if (i6 != 404) {
                    if (i6 != 429) {
                        if (i6 != 431) {
                            switch (i6) {
                                case 502:
                                case 503:
                                case 504:
                                    break;
                                default:
                                    j0Var = j0.UNKNOWN;
                                    break;
                            }
                        }
                    }
                    j0Var = j0.UNAVAILABLE;
                } else {
                    j0Var = j0.UNIMPLEMENTED;
                }
            }
            j0Var = j0.INTERNAL;
        } else {
            j0Var = j0.INTERNAL;
        }
        k0 a6 = j0Var.a();
        return a6.g("HTTP status code " + i6);
    }

    public static k0 h(k0 k0Var) {
        boolean z3;
        if (k0Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.g(z3);
        if (!f4061b.contains(k0Var.f3182a)) {
            return k0Var;
        }
        k0 k0Var2 = k0.f3178m;
        return k0Var2.g("Inappropriate status code from control plane: " + k0Var.f3182a + " " + k0Var.f3183b).f(k0Var.f3184c);
    }
}

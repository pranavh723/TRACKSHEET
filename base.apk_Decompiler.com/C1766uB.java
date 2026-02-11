package com.google.android.gms.internal.ads;

import G2.i;
import Q1.j;
import android.util.Pair;
import f3.C2269b;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Map;
import java.util.PriorityQueue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: com.google.android.gms.internal.ads.uB  reason: case insensitive filesystem */
public abstract class C1766uB {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f16880a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f16881b = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f16882c = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f16883d = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: e  reason: collision with root package name */
    public static final P5 f16884e = new P5(0);

    /* renamed from: f  reason: collision with root package name */
    public static final J3 f16885f = new J3(4, (Object) "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html", "gads:sdk_core_location");

    /* renamed from: g  reason: collision with root package name */
    public static final P5 f16886g = new P5(9);

    /* renamed from: h  reason: collision with root package name */
    public static final P5 f16887h = new P5(12);

    /* renamed from: i  reason: collision with root package name */
    public static final P5 f16888i = new P5(15);
    public static final P5 j = new P5(25);

    /* renamed from: k  reason: collision with root package name */
    public static final P5 f16889k = new P5(28);

    /* renamed from: l  reason: collision with root package name */
    public static final C1781uj f16890l = new C1781uj(5);

    /* renamed from: m  reason: collision with root package name */
    public static final C1781uj f16891m = new C1781uj(9);

    /* renamed from: n  reason: collision with root package name */
    public static final C1781uj f16892n = new C1781uj(12);

    /* renamed from: o  reason: collision with root package name */
    public static final C1781uj f16893o = new C1781uj(14);

    /* renamed from: p  reason: collision with root package name */
    public static final C1781uj f16894p = new C1781uj(17);

    /* renamed from: q  reason: collision with root package name */
    public static final C1781uj f16895q = new C1781uj(21);

    /* renamed from: r  reason: collision with root package name */
    public static final C1781uj f16896r = new C1781uj(28);

    /* renamed from: s  reason: collision with root package name */
    public static i f16897s;

    /* renamed from: t  reason: collision with root package name */
    public static V4.i f16898t;

    /* renamed from: u  reason: collision with root package name */
    public static final Object f16899u = new Object();

    /* renamed from: v  reason: collision with root package name */
    public static final Jq f16900v = new Jq(4);

    /* renamed from: w  reason: collision with root package name */
    public static final Jq f16901w = new Jq(7);

    /* renamed from: x  reason: collision with root package name */
    public static final C2269b f16902x = new C2269b(5);

    /* renamed from: y  reason: collision with root package name */
    public static final String[] f16903y = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    public static int a(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            default:
                return 0;
        }
    }

    public static long b(long j5, int i6) {
        if (i6 == 1) {
            return j5;
        }
        int i7 = i6 >> 1;
        long j6 = (j5 * j5) % 1073807359;
        if ((i6 & 1) == 0) {
            return b(j6, i7) % 1073807359;
        }
        return ((b(j6, i7) % 1073807359) * j5) % 1073807359;
    }

    public static C1582q2 c(C1582q2 q2Var, String[] strArr, Map map) {
        int length;
        int i6 = 0;
        if (q2Var == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (C1582q2) map.get(strArr[0]);
            }
            if (length2 > 1) {
                C1582q2 q2Var2 = new C1582q2();
                while (i6 < length2) {
                    q2Var2.d((C1582q2) map.get(strArr[i6]));
                    i6++;
                }
                return q2Var2;
            }
        } else if (strArr != null && strArr.length == 1) {
            q2Var.d((C1582q2) map.get(strArr[0]));
            return q2Var;
        } else if (strArr != null && (length = strArr.length) > 1) {
            while (i6 < length) {
                q2Var.d((C1582q2) map.get(strArr[i6]));
                i6++;
            }
        }
        return q2Var;
    }

    public static void d(long j5, C1128fn fnVar, C0965c0[] c0VarArr) {
        int i6;
        int i7;
        boolean z3;
        while (true) {
            boolean z6 = true;
            if (fnVar.o() > 1) {
                int i8 = 0;
                while (true) {
                    if (fnVar.o() != 0) {
                        int v6 = fnVar.v();
                        i8 += v6;
                        if (v6 != 255) {
                            i6 = i8;
                            break;
                        }
                    } else {
                        i6 = -1;
                        break;
                    }
                }
                int i9 = 0;
                while (true) {
                    if (fnVar.o() != 0) {
                        int v7 = fnVar.v();
                        i9 += v7;
                        if (v7 != 255) {
                            break;
                        }
                    } else {
                        i9 = -1;
                        break;
                    }
                }
                int i10 = fnVar.f14190b + i9;
                if (i9 == -1 || i9 > fnVar.o()) {
                    Ih.M("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i10 = fnVar.f14191c;
                } else if (i6 == 4 && i9 >= 8) {
                    int v8 = fnVar.v();
                    int z7 = fnVar.z();
                    if (z7 == 49) {
                        i7 = fnVar.q();
                        z7 = 49;
                    } else {
                        i7 = 0;
                    }
                    int v9 = fnVar.v();
                    if (z7 == 47) {
                        fnVar.k(1);
                        z7 = 47;
                    }
                    if (v8 == 181 && ((z7 == 49 || z7 == 47) && v9 == 3)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z7 == 49) {
                        if (i7 != 1195456820) {
                            z6 = false;
                        }
                        z3 &= z6;
                    }
                    if (z3) {
                        l(j5, fnVar, c0VarArr);
                    }
                }
                fnVar.j(i10);
            } else {
                return;
            }
        }
    }

    public static int e(C1128fn fnVar) {
        int q6 = fnVar.q();
        if (fnVar.q() == 1684108385) {
            fnVar.k(8);
            int i6 = q6 - 16;
            if (i6 == 1) {
                return fnVar.v();
            }
            if (i6 == 2) {
                return fnVar.z();
            }
            if (i6 == 3) {
                return fnVar.x();
            }
            if (i6 == 4 && (fnVar.f14189a[fnVar.f14190b] & 128) == 0) {
                return fnVar.y();
            }
        }
        Ih.M("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static long f(C1128fn fnVar, int i6, int i7) {
        fnVar.j(i6);
        if (fnVar.o() < 5) {
            return -9223372036854775807L;
        }
        int q6 = fnVar.q();
        if ((8388608 & q6) != 0 || ((q6 >> 8) & 8191) != i7 || (q6 & 32) == 0 || fnVar.v() < 7 || fnVar.o() < 7 || (fnVar.v() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        fnVar.f(bArr, 0, 6);
        long j5 = ((long) bArr[3]) & 255;
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | (j5 + j5) | ((((long) bArr[4]) & 255) >> 7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0082, code lost:
        if (r10 != 11) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0089, code lost:
        if (r10 != 11) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008e, code lost:
        if (r10 != 8) goto L_0x0091;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C0920b g(com.google.android.gms.internal.ads.C1054e0 r10) {
        /*
            r0 = 16
            int r1 = r10.f(r0)
            int r0 = r10.f(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L_0x0018
            r0 = 24
            int r0 = r10.f(r0)
            r2 = 7
            goto L_0x0019
        L_0x0018:
            r2 = r3
        L_0x0019:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L_0x0021
            int r0 = r0 + 2
        L_0x0021:
            r1 = 2
            int r2 = r10.f(r1)
            r4 = 3
            if (r2 != r4) goto L_0x0032
        L_0x0029:
            r10.f(r1)
            boolean r2 = r10.w()
            if (r2 != 0) goto L_0x0029
        L_0x0032:
            r2 = 10
            int r2 = r10.f(r2)
            boolean r5 = r10.w()
            if (r5 == 0) goto L_0x0047
            int r5 = r10.f(r4)
            if (r5 <= 0) goto L_0x0047
            r10.u(r1)
        L_0x0047:
            boolean r5 = r10.w()
            r6 = 1
            r7 = 48000(0xbb80, float:6.7262E-41)
            r8 = 44100(0xac44, float:6.1797E-41)
            if (r6 == r5) goto L_0x0056
            r5 = r8
            goto L_0x0057
        L_0x0056:
            r5 = r7
        L_0x0057:
            int r10 = r10.f(r3)
            int[] r9 = f16880a
            if (r5 != r8) goto L_0x0066
            r8 = 13
            if (r10 != r8) goto L_0x0066
            r10 = r9[r8]
            goto L_0x0094
        L_0x0066:
            r8 = 0
            if (r5 != r7) goto L_0x0093
            r7 = 14
            if (r10 >= r7) goto L_0x0093
            r7 = r9[r10]
            int r2 = r2 % 5
            r8 = 8
            if (r2 == r6) goto L_0x008c
            r6 = 11
            if (r2 == r1) goto L_0x0087
            if (r2 == r4) goto L_0x008c
            if (r2 == r3) goto L_0x007e
            goto L_0x0091
        L_0x007e:
            if (r10 == r4) goto L_0x0084
            if (r10 == r8) goto L_0x0084
            if (r10 != r6) goto L_0x0091
        L_0x0084:
            int r10 = r7 + 1
            goto L_0x0094
        L_0x0087:
            if (r10 == r8) goto L_0x0084
            if (r10 != r6) goto L_0x0091
            goto L_0x0084
        L_0x008c:
            if (r10 == r4) goto L_0x0084
            if (r10 != r8) goto L_0x0091
            goto L_0x0084
        L_0x0091:
            r10 = r7
            goto L_0x0094
        L_0x0093:
            r10 = r8
        L_0x0094:
            com.google.android.gms.internal.ads.b r1 = new com.google.android.gms.internal.ads.b
            r2 = 0
            r1.<init>(r5, r0, r10, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1766uB.g(com.google.android.gms.internal.ads.e0):com.google.android.gms.internal.ads.b");
    }

    public static C0841Vb h(C1128fn fnVar) {
        fnVar.k(1);
        int x6 = fnVar.x();
        long j5 = (long) fnVar.f14190b;
        long j6 = (long) x6;
        int i6 = x6 / 18;
        long[] jArr = new long[i6];
        long[] jArr2 = new long[i6];
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            long C6 = fnVar.C();
            if (C6 == -1) {
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                break;
            }
            jArr[i7] = C6;
            jArr2[i7] = fnVar.C();
            fnVar.k(2);
            i7++;
        }
        fnVar.k((int) ((j5 + j6) - ((long) fnVar.f14190b)));
        return new C0841Vb(2, jArr, jArr2);
    }

    public static C0960bv i(XmlPullParser xmlPullParser, String str, String str2) {
        long j5;
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i6 = 0;
        do {
            String concat = str.concat(":Item");
            xmlPullParser.next();
            if (J7.M(xmlPullParser, concat)) {
                String concat2 = str2.concat(":Mime");
                String concat3 = str2.concat(":Semantic");
                String concat4 = str2.concat(":Length");
                String concat5 = str2.concat(":Padding");
                String n6 = J7.n(xmlPullParser, concat2);
                String n7 = J7.n(xmlPullParser, concat3);
                String n8 = J7.n(xmlPullParser, concat4);
                String n9 = J7.n(xmlPullParser, concat5);
                if (n6 == null || n7 == null) {
                    return C0960bv.f13573v;
                }
                long j6 = 0;
                if (n8 != null) {
                    j5 = Long.parseLong(n8);
                } else {
                    j5 = 0;
                }
                if (n9 != null) {
                    j6 = Long.parseLong(n9);
                }
                C1975z0 z0Var = new C1975z0(j5, j6, n6);
                int length = objArr.length;
                int i7 = i6 + 1;
                int d6 = Gu.d(length, i7);
                if (d6 > length) {
                    objArr = Arrays.copyOf(objArr, d6);
                }
                objArr[i6] = z0Var;
                i6 = i7;
            }
        } while (!J7.G(xmlPullParser, str.concat(":Directory")));
        return Mu.n(i6, objArr);
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0085 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1634rB j() {
        /*
            java.lang.Class<com.google.android.gms.internal.ads.uB> r0 = com.google.android.gms.internal.ads.C1766uB.class
            java.lang.ClassLoader r1 = r0.getClassLoader()
            java.lang.Class<com.google.android.gms.internal.ads.rB> r2 = com.google.android.gms.internal.ads.C1634rB.class
            boolean r3 = r2.equals(r2)
            if (r3 != 0) goto L_0x004c
            java.lang.Package r3 = r2.getPackage()
            java.lang.Package r0 = r0.getPackage()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0026
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.getName()
            r0.<init>(r1)
            throw r0
        L_0x0026:
            java.lang.Package r0 = r2.getPackage()
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = r2.getSimpleName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = ".BlazeGenerated"
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = "Loader"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto L_0x004e
        L_0x004c:
            java.lang.String r0 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader"
        L_0x004e:
            r3 = 0
            r4 = 1
            r5 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0, r4, r1)     // Catch:{ ClassNotFoundException -> 0x0085 }
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            A.d.o(r0)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            throw r5
        L_0x0065:
            r0 = move-exception
            goto L_0x006d
        L_0x0067:
            r0 = move-exception
            goto L_0x0073
        L_0x0069:
            r0 = move-exception
            goto L_0x0079
        L_0x006b:
            r0 = move-exception
            goto L_0x007f
        L_0x006d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0073:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0079:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x007f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0085:
            com.google.android.gms.internal.ads.uB[] r0 = new com.google.android.gms.internal.ads.C1766uB[r3]     // Catch:{ all -> 0x0109 }
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch:{ all -> 0x0109 }
            java.util.Iterator r1 = r0.iterator()     // Catch:{ all -> 0x0109 }
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0094:
            boolean r0 = r1.hasNext()
            if (r0 != 0) goto L_0x00da
            int r0 = r6.size()
            if (r0 != r4) goto L_0x00a7
            java.lang.Object r0 = r6.get(r3)
            com.google.android.gms.internal.ads.rB r0 = (com.google.android.gms.internal.ads.C1634rB) r0
            return r0
        L_0x00a7:
            int r0 = r6.size()
            if (r0 != 0) goto L_0x00ae
            return r5
        L_0x00ae:
            java.lang.String r0 = "combine"
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.reflect.Method r0 = r2.getMethod(r0, r1)     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.Object[] r1 = new java.lang.Object[]{r6}     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.Object r0 = r0.invoke(r5, r1)     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            com.google.android.gms.internal.ads.rB r0 = (com.google.android.gms.internal.ads.C1634rB) r0     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            return r0
        L_0x00c5:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00cc:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00d3:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00da:
            java.lang.Object r0 = r1.next()     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            if (r0 != 0) goto L_0x00e1
            throw r5
        L_0x00e1:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            r0.<init>()     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            throw r0     // Catch:{ ServiceConfigurationError -> 0x00e9 }
        L_0x00e7:
            r12 = r0
            goto L_0x00eb
        L_0x00e9:
            r0 = move-exception
            goto L_0x00e7
        L_0x00eb:
            java.lang.Class<com.google.android.gms.internal.ads.qB> r0 = com.google.android.gms.internal.ads.C1591qB.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r7 = java.util.logging.Logger.getLogger(r0)
            java.util.logging.Level r8 = java.util.logging.Level.SEVERE
            java.lang.String r0 = r2.getSimpleName()
            java.lang.String r9 = "Unable to load "
            java.lang.String r11 = r9.concat(r0)
            java.lang.String r9 = "com.google.protobuf.GeneratedExtensionRegistryLoader"
            java.lang.String r10 = "load"
            r7.logp(r8, r9, r10, r11, r12)
            goto L_0x0094
        L_0x0109:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1766uB.j():com.google.android.gms.internal.ads.rB");
    }

    public static String k(String[] strArr, int i6, int i7) {
        int i8 = i7 + i6;
        if (strArr.length < i8) {
            j.f("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i9 = i8 - 1;
            if (i6 < i9) {
                sb.append(strArr[i6]);
                sb.append(' ');
                i6++;
            } else {
                sb.append(strArr[i9]);
                return sb.toString();
            }
        }
    }

    public static void l(long j5, C1128fn fnVar, C0965c0[] c0VarArr) {
        boolean z3;
        C1128fn fnVar2 = fnVar;
        C0965c0[] c0VarArr2 = c0VarArr;
        int v6 = fnVar2.v();
        if ((v6 & 64) != 0) {
            int i6 = v6 & 31;
            fnVar2.k(1);
            int i7 = fnVar2.f14190b;
            for (C0965c0 c0Var : c0VarArr2) {
                int i8 = i6 * 3;
                fnVar2.j(i7);
                c0Var.d(i8, fnVar2);
                if (j5 != -9223372036854775807L) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                c0Var.e(j5, 1, i8, 0, (C0921b0) null);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002d, code lost:
        if (f16897s.l() != false) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void m(android.content.Context r3, boolean r4) {
        /*
            java.lang.Object r0 = f16899u
            monitor-enter(r0)
            V4.i r1 = f16898t     // Catch:{ all -> 0x0023 }
            if (r1 != 0) goto L_0x0010
            V4.i r1 = new V4.i     // Catch:{ all -> 0x0023 }
            r2 = 28
            r1.<init>((android.content.Context) r3, (int) r2)     // Catch:{ all -> 0x0023 }
            f16898t = r1     // Catch:{ all -> 0x0023 }
        L_0x0010:
            G2.i r3 = f16897s     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x002f
            boolean r3 = r3.l()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x0025
            G2.i r3 = f16897s     // Catch:{ all -> 0x0023 }
            boolean r3 = r3.m()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x002f
            goto L_0x0025
        L_0x0023:
            r3 = move-exception
            goto L_0x003e
        L_0x0025:
            if (r4 == 0) goto L_0x003c
            G2.i r3 = f16897s     // Catch:{ all -> 0x0023 }
            boolean r3 = r3.l()     // Catch:{ all -> 0x0023 }
            if (r3 == 0) goto L_0x003c
        L_0x002f:
            V4.i r3 = f16898t     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = "the appSetIdClient shouldn't be null"
            i2.y.i(r4, r3)     // Catch:{ all -> 0x0023 }
            G2.i r3 = r3.k()     // Catch:{ all -> 0x0023 }
            f16897s = r3     // Catch:{ all -> 0x0023 }
        L_0x003c:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            return
        L_0x003e:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1766uB.m(android.content.Context, boolean):void");
    }

    public static M0 n(int i6, String str, C1128fn fnVar, boolean z3, boolean z6) {
        int e4 = e(fnVar);
        if (z6) {
            e4 = Math.min(1, e4);
        }
        if (e4 < 0) {
            Ih.M("MetadataUtil", "Failed to parse uint8 attribute: ".concat(C1919xp.b(i6)));
            return null;
        } else if (z3) {
            return new R0(str, (String) null, Mu.r(Integer.toString(e4)));
        } else {
            return new J0("und", str, Integer.toString(e4));
        }
    }

    public static void o(int i6, C1128fn fnVar) {
        fnVar.g(7);
        byte[] bArr = fnVar.f14189a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i6 >> 16) & 255);
        bArr[5] = (byte) ((i6 >> 8) & 255);
        bArr[6] = (byte) (i6 & 255);
    }

    public static R0 p(int i6, String str, C1128fn fnVar) {
        int q6 = fnVar.q();
        if (fnVar.q() == 1684108385 && q6 >= 22) {
            fnVar.k(10);
            int z3 = fnVar.z();
            if (z3 > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(z3);
                String sb2 = sb.toString();
                int z6 = fnVar.z();
                if (z6 > 0) {
                    sb2 = sb2 + "/" + z6;
                }
                return new R0(str, (String) null, Mu.r(sb2));
            }
        }
        Ih.M("MetadataUtil", "Failed to parse index/count attribute: ".concat(C1919xp.b(i6)));
        return null;
    }

    public static void q(int i6, long j5, String str, int i7, PriorityQueue priorityQueue) {
        Z5 z52 = new Z5(i7, str, j5);
        if ((priorityQueue.size() != i6 || (((Z5) priorityQueue.peek()).f13044c <= i7 && ((Z5) priorityQueue.peek()).f13042a <= j5)) && !priorityQueue.contains(z52)) {
            priorityQueue.add(z52);
            if (priorityQueue.size() > i6) {
                priorityQueue.poll();
            }
        }
    }

    public static void r(C1054e0 e0Var, C1842w wVar) {
        int f6 = e0Var.f(5);
        e0Var.u(2);
        if (e0Var.w()) {
            e0Var.u(5);
        }
        if (f6 >= 7 && f6 <= 10) {
            e0Var.t();
        }
        if (e0Var.w()) {
            int f7 = e0Var.f(3);
            if (wVar.f17321b == -1 && f6 >= 0 && f6 <= 15 && (f7 == 0 || f7 == 1)) {
                wVar.f17321b = f6;
            }
            if (e0Var.w()) {
                w(e0Var);
            }
        }
    }

    public static long s(int i6, String[] strArr) {
        long d6 = (((long) Ih.d(strArr[0])) + 2147483647L) % 1073807359;
        for (int i7 = 1; i7 < i6; i7++) {
            d6 = (((((long) Ih.d(strArr[i7])) + 2147483647L) % 1073807359) + ((d6 * 16785407) % 1073807359)) % 1073807359;
        }
        return d6;
    }

    public static R0 t(int i6, String str, C1128fn fnVar) {
        int q6 = fnVar.q();
        if (fnVar.q() == 1684108385) {
            fnVar.k(8);
            return new R0(str, (String) null, Mu.r(fnVar.a(q6 - 16)));
        }
        Ih.M("MetadataUtil", "Failed to parse text attribute: ".concat(C1919xp.b(i6)));
        return null;
    }

    public static void u(C1054e0 e0Var, C1842w wVar) {
        e0Var.u(2);
        boolean w6 = e0Var.w();
        int f6 = e0Var.f(8);
        for (int i6 = 0; i6 < f6; i6++) {
            e0Var.u(2);
            if (e0Var.w()) {
                e0Var.u(5);
            }
            if (w6) {
                e0Var.u(24);
            } else {
                if (e0Var.w()) {
                    if (!e0Var.w()) {
                        e0Var.u(4);
                    }
                    wVar.f17322c = e0Var.f(6) + 1;
                }
                e0Var.u(4);
            }
        }
        if (e0Var.w()) {
            e0Var.u(3);
            if (e0Var.w()) {
                w(e0Var);
            }
        }
    }

    public static Pair v(RandomAccessFile randomAccessFile, int i6) {
        int i7;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(((int) Math.min((long) i6, -22 + length)) + 22);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long capacity = length - ((long) allocate.capacity());
        randomAccessFile.seek(capacity);
        randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
        x(allocate);
        int capacity2 = allocate.capacity();
        if (capacity2 >= 22) {
            int i8 = capacity2 - 22;
            int min = Math.min(i8, 65535);
            int i9 = 0;
            while (true) {
                if (i9 >= min) {
                    break;
                }
                i7 = i8 - i9;
                if (allocate.getInt(i7) == 101010256 && ((char) allocate.getShort(i7 + 20)) == i9) {
                    break;
                }
                i9++;
            }
        }
        i7 = -1;
        if (i7 == -1) {
            return null;
        }
        allocate.position(i7);
        ByteBuffer slice = allocate.slice();
        slice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(slice, Long.valueOf(capacity + ((long) i7)));
    }

    public static void w(C1054e0 e0Var) {
        int f6 = e0Var.f(6);
        if (f6 < 2 || f6 > 42) {
            throw X5.b(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", new Object[]{Integer.valueOf(f6)}));
        }
        e0Var.u(f6 * 8);
    }

    public static void x(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }
}

package B2;

import i2.y;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: B2.c0  reason: case insensitive filesystem */
public final class C0020c0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f994r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final URL f995s;

    /* renamed from: t  reason: collision with root package name */
    public final byte[] f996t;

    /* renamed from: u  reason: collision with root package name */
    public final String f997u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f998v;

    /* renamed from: w  reason: collision with root package name */
    public final Map f999w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ J0 f1000x;

    public C0020c0(C0023d0 d0Var, String str, URL url, byte[] bArr, Map map, C0017b0 b0Var) {
        Objects.requireNonNull(d0Var);
        this.f1000x = d0Var;
        y.e(str);
        y.h(url);
        this.f995s = url;
        this.f996t = bArr;
        this.f998v = b0Var;
        this.f997u = str;
        this.f999w = map;
    }

    public void a(int i6, IOException iOException, byte[] bArr, Map map) {
        C0076v0 v0Var = ((C0088z0) ((C0045k1) this.f1000x).f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0042j1(this, i6, iOException, bArr, map));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v26, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: java.io.OutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v45, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v46, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v49, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v50, resolved type: java.util.Map<java.lang.String, java.util.List<java.lang.String>>} */
    /* JADX WARNING: type inference failed for: r8v19, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r8v20, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r0v41, types: [java.net.URLConnection] */
    /* JADX WARNING: type inference failed for: r8v29 */
    /* JADX WARNING: type inference failed for: r8v30 */
    /* JADX WARNING: type inference failed for: r8v32 */
    /* JADX WARNING: type inference failed for: r8v33 */
    /* JADX WARNING: type inference failed for: r8v47 */
    /* JADX WARNING: type inference failed for: r8v48 */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0070, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0127, code lost:
        r7 = 0;
        r8 = null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0281 A[SYNTHETIC, Splitter:B:144:0x0281] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0070 A[Catch:{ IOException -> 0x00cb, all -> 0x0070, IOException -> 0x0073, all -> 0x0070 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:7:0x0046] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02b0 A[SYNTHETIC, Splitter:B:163:0x02b0] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x02e5 A[SYNTHETIC, Splitter:B:173:0x02e5] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x02fa  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111 A[SYNTHETIC, Splitter:B:58:0x0111] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0141 A[SYNTHETIC, Splitter:B:78:0x0141] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0163 A[SYNTHETIC, Splitter:B:88:0x0163] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0178  */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r14 = this;
            int r0 = r14.f994r
            switch(r0) {
                case 0: goto L_0x017f;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r1 = "Error closing HTTP compressed POST connection output stream. appId"
            java.lang.String r2 = r14.f997u
            B2.J0 r0 = r14.f1000x
            B2.k1 r0 = (B2.C0045k1) r0
            java.lang.Object r3 = r0.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            java.lang.Object r0 = r0.f768s
            r4 = r0
            B2.z0 r4 = (B2.C0088z0) r4
            B2.v0 r0 = r3.f1415x
            B2.C0088z0.l(r0)
            r0.v()
            r3 = 0
            r5 = 0
            java.net.URL r0 = r14.f995s     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            java.net.URLConnection r0 = r0.openConnection()     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            boolean r6 = r0 instanceof java.net.HttpURLConnection     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            if (r6 == 0) goto L_0x0133
            r6 = r0
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r6.setDefaultUseCaches(r3)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r4.getClass()     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r0 = 60000(0xea60, float:8.4078E-41)
            r6.setConnectTimeout(r0)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r0 = 61000(0xee48, float:8.5479E-41)
            r6.setReadTimeout(r0)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r6.setInstanceFollowRedirects(r3)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            r0 = 1
            r6.setDoInput(r0)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            java.util.Map r7 = r14.f999w     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.util.HashMap r7 = (java.util.HashMap) r7     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            if (r7 == 0) goto L_0x0076
            java.util.Set r7 = r7.entrySet()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
        L_0x0054:
            boolean r8 = r7.hasNext()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            if (r8 == 0) goto L_0x0076
            java.lang.Object r8 = r7.next()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.Object r9 = r8.getKey()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r6.addRequestProperty(r9, r8)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            goto L_0x0054
        L_0x0070:
            r0 = move-exception
            goto L_0x0127
        L_0x0073:
            r0 = move-exception
            goto L_0x012b
        L_0x0076:
            byte[] r7 = r14.f996t     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            if (r7 == 0) goto L_0x00d9
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            r8.<init>()     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            java.util.zip.GZIPOutputStream r9 = new java.util.zip.GZIPOutputStream     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            r9.<init>(r8)     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            r9.write(r7)     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            r9.close()     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            r8.close()     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            byte[] r7 = r8.toByteArray()     // Catch:{ IOException -> 0x00cb, all -> 0x0070 }
            B2.Z r8 = r4.f1414w     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            B2.C0088z0.l(r8)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            B2.X r8 = r8.f906F     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.String r9 = "Uploading data. size"
            int r10 = r7.length     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r8.g(r9, r11)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r6.setDoOutput(r0)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r8 = "gzip"
            r6.addRequestProperty(r0, r8)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r6.setFixedLengthStreamingMode(r10)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r6.connect()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.io.OutputStream r8 = r6.getOutputStream()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            r8.write(r7)     // Catch:{ IOException -> 0x00bf, all -> 0x00bd }
            r8.close()     // Catch:{ IOException -> 0x00bf, all -> 0x00bd }
            goto L_0x00d9
        L_0x00bd:
            r0 = move-exception
            goto L_0x00c1
        L_0x00bf:
            r0 = move-exception
            goto L_0x00c6
        L_0x00c1:
            r7 = r3
            r9 = r5
        L_0x00c3:
            r3 = r0
            goto L_0x013f
        L_0x00c6:
            r7 = r3
            r9 = r5
        L_0x00c8:
            r3 = r0
            goto L_0x0161
        L_0x00cb:
            r0 = move-exception
            B2.Z r7 = r4.f1414w     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            B2.C0088z0.l(r7)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            B2.X r7 = r7.f910x     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.lang.String r8 = "Failed to gzip post request content"
            r7.g(r8, r0)     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            throw r0     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
        L_0x00d9:
            int r7 = r6.getResponseCode()     // Catch:{ IOException -> 0x0073, all -> 0x0070 }
            java.util.Map r8 = r6.getHeaderFields()     // Catch:{ IOException -> 0x0122, all -> 0x011d }
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x010d }
            r0.<init>()     // Catch:{ all -> 0x010d }
            java.io.InputStream r9 = r6.getInputStream()     // Catch:{ all -> 0x010d }
            r10 = 1024(0x400, float:1.435E-42)
            byte[] r10 = new byte[r10]     // Catch:{ all -> 0x00f8 }
        L_0x00ee:
            int r11 = r9.read(r10)     // Catch:{ all -> 0x00f8 }
            if (r11 <= 0) goto L_0x00fa
            r0.write(r10, r3, r11)     // Catch:{ all -> 0x00f8 }
            goto L_0x00ee
        L_0x00f8:
            r0 = move-exception
            goto L_0x010f
        L_0x00fa:
            byte[] r0 = r0.toByteArray()     // Catch:{ all -> 0x00f8 }
            r9.close()     // Catch:{ IOException -> 0x010b, all -> 0x0109 }
            r6.disconnect()
            r14.a(r7, r5, r0, r8)
            goto L_0x017e
        L_0x0109:
            r0 = move-exception
            goto L_0x0115
        L_0x010b:
            r0 = move-exception
            goto L_0x0119
        L_0x010d:
            r0 = move-exception
            r9 = r5
        L_0x010f:
            if (r9 == 0) goto L_0x0114
            r9.close()     // Catch:{ IOException -> 0x010b, all -> 0x0109 }
        L_0x0114:
            throw r0     // Catch:{ IOException -> 0x010b, all -> 0x0109 }
        L_0x0115:
            r3 = r0
            r9 = r8
            r8 = r5
            goto L_0x013f
        L_0x0119:
            r3 = r0
            r9 = r8
            r8 = r5
            goto L_0x0161
        L_0x011d:
            r0 = move-exception
            r3 = r0
            r8 = r5
            r9 = r8
            goto L_0x013f
        L_0x0122:
            r0 = move-exception
            r3 = r0
            r8 = r5
            r9 = r8
            goto L_0x0161
        L_0x0127:
            r7 = r3
            r8 = r5
        L_0x0129:
            r9 = r8
            goto L_0x00c3
        L_0x012b:
            r7 = r3
            r8 = r5
        L_0x012d:
            r9 = r8
            goto L_0x00c8
        L_0x012f:
            r0 = move-exception
            goto L_0x013b
        L_0x0131:
            r0 = move-exception
            goto L_0x015d
        L_0x0133:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            java.lang.String r6 = "Failed to obtain HTTP connection"
            r0.<init>(r6)     // Catch:{ IOException -> 0x0131, all -> 0x012f }
            throw r0     // Catch:{ IOException -> 0x0131, all -> 0x012f }
        L_0x013b:
            r7 = r3
            r6 = r5
            r8 = r6
            goto L_0x0129
        L_0x013f:
            if (r8 == 0) goto L_0x0154
            r8.close()     // Catch:{ IOException -> 0x0145 }
            goto L_0x0154
        L_0x0145:
            r0 = move-exception
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            B2.Y r2 = B2.Z.z(r2)
            B2.X r4 = r4.f910x
            r4.h(r2, r0, r1)
        L_0x0154:
            if (r6 == 0) goto L_0x0159
            r6.disconnect()
        L_0x0159:
            r14.a(r7, r5, r5, r9)
            throw r3
        L_0x015d:
            r7 = r3
            r6 = r5
            r8 = r6
            goto L_0x012d
        L_0x0161:
            if (r8 == 0) goto L_0x0176
            r8.close()     // Catch:{ IOException -> 0x0167 }
            goto L_0x0176
        L_0x0167:
            r0 = move-exception
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            B2.Y r2 = B2.Z.z(r2)
            B2.X r4 = r4.f910x
            r4.h(r2, r0, r1)
        L_0x0176:
            if (r6 == 0) goto L_0x017b
            r6.disconnect()
        L_0x017b:
            r14.a(r7, r3, r5, r9)
        L_0x017e:
            return
        L_0x017f:
            java.lang.String r1 = "Error closing HTTP compressed POST connection output stream. appId"
            java.lang.String r2 = r14.f997u
            B2.J0 r0 = r14.f1000x
            B2.d0 r0 = (B2.C0023d0) r0
            java.lang.Object r3 = r0.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            java.lang.Object r4 = r0.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.v0 r3 = r3.f1415x
            B2.C0088z0.l(r3)
            r3.v()
            r3 = 0
            r5 = 0
            java.net.URL r6 = r14.f995s     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            java.net.URLConnection r6 = r6.openConnection()     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            boolean r7 = r6 instanceof java.net.HttpURLConnection     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            if (r7 == 0) goto L_0x02a2
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r6.setDefaultUseCaches(r3)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r4.getClass()     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r7 = 60000(0xea60, float:8.4078E-41)
            r6.setConnectTimeout(r7)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r7 = 61000(0xee48, float:8.5479E-41)
            r6.setReadTimeout(r7)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r6.setInstanceFollowRedirects(r3)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            r7 = 1
            r6.setDoInput(r7)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            java.util.Map r8 = r14.f999w     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            if (r8 == 0) goto L_0x01ec
            java.util.Set r8 = r8.entrySet()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
        L_0x01ca:
            boolean r9 = r8.hasNext()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            if (r9 == 0) goto L_0x01ec
            java.lang.Object r9 = r8.next()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.Object r10 = r9.getKey()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.Object r9 = r9.getValue()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r6.addRequestProperty(r10, r9)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            goto L_0x01ca
        L_0x01e6:
            r0 = move-exception
            goto L_0x0297
        L_0x01e9:
            r0 = move-exception
            goto L_0x029a
        L_0x01ec:
            byte[] r8 = r14.f996t     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            if (r8 == 0) goto L_0x0237
            B2.Z1 r0 = r0.f835t     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            B2.d0 r0 = r0.f952x     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            B2.Z1.S(r0)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            byte[] r0 = r0.d0(r8)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            B2.Z r8 = r4.f1414w     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            B2.C0088z0.l(r8)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            B2.X r8 = r8.f906F     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.String r9 = "Uploading data. size"
            int r10 = r0.length     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r8.g(r9, r11)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r6.setDoOutput(r7)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.lang.String r7 = "Content-Encoding"
            java.lang.String r8 = "gzip"
            r6.addRequestProperty(r7, r8)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r6.setFixedLengthStreamingMode(r10)     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r6.connect()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.io.OutputStream r7 = r6.getOutputStream()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            r7.write(r0)     // Catch:{ IOException -> 0x0229, all -> 0x0227 }
            r7.close()     // Catch:{ IOException -> 0x0229, all -> 0x0227 }
            goto L_0x0237
        L_0x0227:
            r0 = move-exception
            goto L_0x022b
        L_0x0229:
            r0 = move-exception
            goto L_0x0231
        L_0x022b:
            r8 = r3
            r11 = r5
            r5 = r7
        L_0x022e:
            r3 = r0
            goto L_0x02ae
        L_0x0231:
            r10 = r0
            r9 = r3
            r12 = r5
            r5 = r7
            goto L_0x02e3
        L_0x0237:
            int r10 = r6.getResponseCode()     // Catch:{ IOException -> 0x01e9, all -> 0x01e6 }
            java.util.Map r13 = r6.getHeaderFields()     // Catch:{ IOException -> 0x0293, all -> 0x028e }
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x027d }
            r0.<init>()     // Catch:{ all -> 0x027d }
            java.io.InputStream r7 = r6.getInputStream()     // Catch:{ all -> 0x027d }
            r8 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r8]     // Catch:{ all -> 0x0256 }
        L_0x024c:
            int r9 = r7.read(r8)     // Catch:{ all -> 0x0256 }
            if (r9 <= 0) goto L_0x0258
            r0.write(r8, r3, r9)     // Catch:{ all -> 0x0256 }
            goto L_0x024c
        L_0x0256:
            r0 = move-exception
            goto L_0x027f
        L_0x0258:
            byte[] r12 = r0.toByteArray()     // Catch:{ all -> 0x0256 }
            r7.close()     // Catch:{ IOException -> 0x027b, all -> 0x0279 }
            r6.disconnect()
            B2.v0 r0 = r4.f1415x
            B2.C0088z0.l(r0)
            B2.W r7 = new B2.W
            java.lang.String r8 = r14.f997u
            java.lang.Object r1 = r14.f998v
            r9 = r1
            B2.b0 r9 = (B2.C0017b0) r9
            r11 = 0
            r7.<init>((java.lang.String) r8, (B2.C0017b0) r9, (int) r10, (java.io.IOException) r11, (byte[]) r12, (java.util.Map) r13)
            r0.A(r7)
            goto L_0x0312
        L_0x0279:
            r0 = move-exception
            goto L_0x0285
        L_0x027b:
            r0 = move-exception
            goto L_0x0289
        L_0x027d:
            r0 = move-exception
            r7 = r5
        L_0x027f:
            if (r7 == 0) goto L_0x0284
            r7.close()     // Catch:{ IOException -> 0x027b, all -> 0x0279 }
        L_0x0284:
            throw r0     // Catch:{ IOException -> 0x027b, all -> 0x0279 }
        L_0x0285:
            r3 = r0
            r8 = r10
            r11 = r13
            goto L_0x02ae
        L_0x0289:
            r9 = r10
            r12 = r13
        L_0x028b:
            r10 = r0
            goto L_0x02e3
        L_0x028e:
            r0 = move-exception
            r3 = r0
            r11 = r5
            r8 = r10
            goto L_0x02ae
        L_0x0293:
            r0 = move-exception
            r12 = r5
            r9 = r10
            goto L_0x028b
        L_0x0297:
            r8 = r3
            r11 = r5
            goto L_0x022e
        L_0x029a:
            r10 = r0
            r9 = r3
            r12 = r5
            goto L_0x02e3
        L_0x029e:
            r0 = move-exception
            goto L_0x02aa
        L_0x02a0:
            r0 = move-exception
            goto L_0x02df
        L_0x02a2:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            java.lang.String r6 = "Failed to obtain HTTP connection"
            r0.<init>(r6)     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
            throw r0     // Catch:{ IOException -> 0x02a0, all -> 0x029e }
        L_0x02aa:
            r8 = r3
            r6 = r5
            r11 = r6
            goto L_0x022e
        L_0x02ae:
            if (r5 == 0) goto L_0x02c3
            r5.close()     // Catch:{ IOException -> 0x02b4 }
            goto L_0x02c3
        L_0x02b4:
            r0 = move-exception
            B2.Z r5 = r4.f1414w
            B2.C0088z0.l(r5)
            B2.Y r2 = B2.Z.z(r2)
            B2.X r5 = r5.f910x
            r5.h(r2, r0, r1)
        L_0x02c3:
            if (r6 == 0) goto L_0x02c8
            r6.disconnect()
        L_0x02c8:
            B2.v0 r0 = r4.f1415x
            B2.C0088z0.l(r0)
            B2.W r5 = new B2.W
            java.lang.Object r1 = r14.f998v
            r7 = r1
            B2.b0 r7 = (B2.C0017b0) r7
            r9 = 0
            java.lang.String r6 = r14.f997u
            r10 = 0
            r5.<init>((java.lang.String) r6, (B2.C0017b0) r7, (int) r8, (java.io.IOException) r9, (byte[]) r10, (java.util.Map) r11)
            r0.A(r5)
            throw r3
        L_0x02df:
            r10 = r0
            r9 = r3
            r6 = r5
            r12 = r6
        L_0x02e3:
            if (r5 == 0) goto L_0x02f8
            r5.close()     // Catch:{ IOException -> 0x02e9 }
            goto L_0x02f8
        L_0x02e9:
            r0 = move-exception
            B2.Z r3 = r4.f1414w
            B2.C0088z0.l(r3)
            B2.Y r2 = B2.Z.z(r2)
            B2.X r3 = r3.f910x
            r3.h(r2, r0, r1)
        L_0x02f8:
            if (r6 == 0) goto L_0x02fd
            r6.disconnect()
        L_0x02fd:
            B2.v0 r0 = r4.f1415x
            B2.C0088z0.l(r0)
            B2.W r6 = new B2.W
            java.lang.String r7 = r14.f997u
            java.lang.Object r1 = r14.f998v
            r8 = r1
            B2.b0 r8 = (B2.C0017b0) r8
            r11 = 0
            r6.<init>((java.lang.String) r7, (B2.C0017b0) r8, (int) r9, (java.io.IOException) r10, (byte[]) r11, (java.util.Map) r12)
            r0.A(r6)
        L_0x0312:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0020c0.run():void");
    }

    public C0020c0(C0045k1 k1Var, String str, URL url, byte[] bArr, HashMap hashMap, C0039i1 i1Var) {
        Objects.requireNonNull(k1Var);
        this.f1000x = k1Var;
        y.e(str);
        this.f995s = url;
        this.f996t = bArr;
        this.f998v = i1Var;
        this.f997u = str;
        this.f999w = hashMap;
    }
}

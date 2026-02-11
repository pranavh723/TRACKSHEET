package w3;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import u3.C2691f;

/* renamed from: w3.m  reason: case insensitive filesystem */
public final class C2797m implements C2788d {

    /* renamed from: t  reason: collision with root package name */
    public static final Charset f22296t = Charset.forName("UTF-8");

    /* renamed from: r  reason: collision with root package name */
    public final File f22297r;

    /* renamed from: s  reason: collision with root package name */
    public C2796l f22298s;

    public C2797m(File file) {
        this.f22297r = file;
    }

    public final void a() {
        C2691f.b(this.f22298s, "There was a problem closing the Crashlytics log file.");
        this.f22298s = null;
    }

    public final void b() {
        File file = this.f22297r;
        if (this.f22298s == null) {
            try {
                this.f22298s = new C2796l(file);
            } catch (IOException e4) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e4);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0053 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d() {
        /*
            r7 = this;
            java.io.File r0 = r7.f22297r
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            r4 = r1
            goto L_0x003a
        L_0x000c:
            r7.b()
            w3.l r0 = r7.f22298s
            if (r0 != 0) goto L_0x0014
            goto L_0x000a
        L_0x0014:
            int[] r3 = new int[]{r2}
            int r0 = r0.D()
            byte[] r0 = new byte[r0]
            w3.l r4 = r7.f22298s     // Catch:{ IOException -> 0x0029 }
            w3.f r5 = new w3.f     // Catch:{ IOException -> 0x0029 }
            r5.<init>(r0, r3)     // Catch:{ IOException -> 0x0029 }
            r4.f(r5)     // Catch:{ IOException -> 0x0029 }
            goto L_0x0031
        L_0x0029:
            r4 = move-exception
            java.lang.String r5 = "FirebaseCrashlytics"
            java.lang.String r6 = "A problem occurred while reading the Crashlytics log file."
            android.util.Log.e(r5, r6, r4)
        L_0x0031:
            K.h r4 = new K.h
            r3 = r3[r2]
            r5 = 13
            r4.<init>((java.lang.Object) r0, (int) r3, (int) r5)
        L_0x003a:
            if (r4 != 0) goto L_0x003e
            r3 = r1
            goto L_0x0049
        L_0x003e:
            int r0 = r4.f2546s
            byte[] r3 = new byte[r0]
            java.lang.Object r4 = r4.f2547t
            byte[] r4 = (byte[]) r4
            java.lang.System.arraycopy(r4, r2, r3, r2, r0)
        L_0x0049:
            if (r3 == 0) goto L_0x0053
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = f22296t
            r0.<init>(r3, r1)
            return r0
        L_0x0053:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.C2797m.d():java.lang.String");
    }

    public final void e(String str, long j) {
        b();
        if (this.f22298s != null) {
            if (str == null) {
                str = "null";
            }
            try {
                if (str.length() > 16384) {
                    str = "..." + str.substring(str.length() - 16384);
                }
                this.f22298s.a(String.format(Locale.US, "%d %s%n", new Object[]{Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")}).getBytes(f22296t));
                while (!this.f22298s.p() && this.f22298s.D() > 65536) {
                    this.f22298s.u();
                }
            } catch (IOException e4) {
                Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e4);
            }
        }
    }
}

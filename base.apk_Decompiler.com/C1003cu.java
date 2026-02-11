package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.cu  reason: case insensitive filesystem */
public final class C1003cu extends C1703st {

    /* renamed from: A  reason: collision with root package name */
    public final Object f13748A;

    /* renamed from: B  reason: collision with root package name */
    public Object f13749B;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f13750v;

    /* renamed from: w  reason: collision with root package name */
    public AssetFileDescriptor f13751w;

    /* renamed from: x  reason: collision with root package name */
    public FileInputStream f13752x;

    /* renamed from: y  reason: collision with root package name */
    public long f13753y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f13754z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1003cu(Context context, int i6) {
        super(false);
        this.f13750v = i6;
        switch (i6) {
            case 1:
                super(false);
                this.f13748A = context.getApplicationContext();
                return;
            default:
                this.f13748A = context.getContentResolver();
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01e4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0292, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x029a, code lost:
        r3 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x029c, code lost:
        r3 = 2005;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x02a2, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01e4 A[Catch:{ Rt -> 0x01e4, IOException -> 0x01df }, ExcHandler: Rt (r0v2 'e' com.google.android.gms.internal.ads.Rt A[CUSTOM_DECLARE, Catch:{ Rt -> 0x01e4, IOException -> 0x01df }]), Splitter:B:98:0x01b3] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x029c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.google.android.gms.internal.ads.Dw r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            int r2 = r1.f13750v
            switch(r2) {
                case 0: goto L_0x01b0;
                default: goto L_0x0009;
            }
        L_0x0009:
            r1.f13749B = r0
            r17.g(r18)
            android.net.Uri r2 = r0.f9395a
            android.net.Uri r2 = r2.normalizeScheme()
            java.lang.String r3 = r2.getScheme()
            java.lang.String r4 = "rawresource"
            boolean r3 = android.text.TextUtils.equals(r4, r3)
            java.lang.String r4 = "Resource identifier must be an integer."
            r5 = 1004(0x3ec, float:1.407E-42)
            r6 = 0
            r7 = 1
            r8 = 2000(0x7d0, float:2.803E-42)
            java.lang.Object r9 = r1.f13748A
            android.content.Context r9 = (android.content.Context) r9
            r10 = 2005(0x7d5, float:2.81E-42)
            if (r3 == 0) goto L_0x005f
            android.content.res.Resources r3 = r9.getResources()
            java.util.List r9 = r2.getPathSegments()
            int r11 = r9.size()
            if (r11 != r7) goto L_0x004f
            r11 = 0
            java.lang.Object r9 = r9.get(r11)
            java.lang.String r9 = (java.lang.String) r9
            int r4 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0049 }
            goto L_0x00cb
        L_0x0049:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            r0.<init>(r5, r4, r6)
            throw r0
        L_0x004f:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            int r2 = r9.size()
            java.lang.String r3 = "rawresource:// URI must have exactly one path element, found "
            java.lang.String r2 = n.C2477s.c(r2, r3)
            r0.<init>(r8, r2, r6)
            throw r0
        L_0x005f:
            java.lang.String r3 = r2.getScheme()
            java.lang.String r11 = "android.resource"
            boolean r3 = android.text.TextUtils.equals(r11, r3)
            if (r3 == 0) goto L_0x019e
            java.lang.String r3 = r2.getPath()
            r3.getClass()
            java.lang.String r11 = "/"
            boolean r11 = r3.startsWith(r11)
            if (r11 == 0) goto L_0x007e
            java.lang.String r3 = r3.substring(r7)
        L_0x007e:
            java.lang.String r11 = r2.getHost()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 == 0) goto L_0x008d
            java.lang.String r11 = r9.getPackageName()
            goto L_0x0091
        L_0x008d:
            java.lang.String r11 = r2.getHost()
        L_0x0091:
            java.lang.String r12 = r9.getPackageName()
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x00a0
            android.content.res.Resources r9 = r9.getResources()
            goto L_0x00a8
        L_0x00a0:
            android.content.pm.PackageManager r9 = r9.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0195 }
            android.content.res.Resources r9 = r9.getResourcesForApplication(r11)     // Catch:{ NameNotFoundException -> 0x0195 }
        L_0x00a8:
            java.lang.String r12 = "\\d+"
            boolean r12 = r3.matches(r12)
            if (r12 == 0) goto L_0x00bc
            int r4 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x00b6 }
        L_0x00b4:
            r3 = r9
            goto L_0x00cb
        L_0x00b6:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            r0.<init>(r5, r4, r6)
            throw r0
        L_0x00bc:
            java.lang.String r4 = ":"
            java.lang.String r3 = n.C2477s.e(r11, r4, r3)
            java.lang.String r4 = "raw"
            int r4 = r9.getIdentifier(r3, r4, r6)
            if (r4 == 0) goto L_0x018d
            goto L_0x00b4
        L_0x00cb:
            android.content.res.AssetFileDescriptor r3 = r3.openRawResourceFd(r4)     // Catch:{ NotFoundException -> 0x0186 }
            if (r3 == 0) goto L_0x0175
            r1.f13751w = r3
            long r2 = r3.getLength()
            java.io.FileInputStream r4 = new java.io.FileInputStream
            android.content.res.AssetFileDescriptor r5 = r1.f13751w
            java.io.FileDescriptor r5 = r5.getFileDescriptor()
            r4.<init>(r5)
            r1.f13752x = r4
            r9 = -1
            int r5 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            r11 = 2008(0x7d8, float:2.814E-42)
            long r12 = r0.f9397c
            if (r5 == 0) goto L_0x00ff
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 > 0) goto L_0x00f3
            goto L_0x00ff
        L_0x00f3:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            r0.<init>(r11, r6, r6)     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            throw r0     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
        L_0x00f9:
            r0 = move-exception
            goto L_0x016c
        L_0x00fc:
            r0 = move-exception
            goto L_0x0174
        L_0x00ff:
            android.content.res.AssetFileDescriptor r14 = r1.f13751w     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r14 = r14.getStartOffset()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r7 = r14 + r12
            long r7 = r4.skip(r7)     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r7 = r7 - r14
            int r12 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r12 != 0) goto L_0x0166
            r12 = 0
            if (r5 != 0) goto L_0x013a
            java.nio.channels.FileChannel r2 = r4.getChannel()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r3 = r2.size()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 != 0) goto L_0x0124
            r1.f13753y = r9     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            r3 = r9
            goto L_0x0142
        L_0x0124:
            long r3 = r2.size()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r7 = r2.position()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            long r3 = r3 - r7
            r1.f13753y = r3     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            int r2 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r2 < 0) goto L_0x0134
            goto L_0x0142
        L_0x0134:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            r0.<init>(r11, r6, r6)     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            throw r0     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
        L_0x013a:
            long r3 = r2 - r7
            r1.f13753y = r3     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            int r2 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r2 < 0) goto L_0x0160
        L_0x0142:
            long r5 = r0.f9398d
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 == 0) goto L_0x0154
            int r7 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x014e
            r3 = r5
            goto L_0x0152
        L_0x014e:
            long r3 = java.lang.Math.min(r3, r5)
        L_0x0152:
            r1.f13753y = r3
        L_0x0154:
            r3 = 1
            r1.f13754z = r3
            r17.k(r18)
            if (r2 == 0) goto L_0x015d
            goto L_0x015f
        L_0x015d:
            long r5 = r1.f13753y
        L_0x015f:
            return r5
        L_0x0160:
            com.google.android.gms.internal.ads.iv r0 = new com.google.android.gms.internal.ads.iv     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            r0.<init>()     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            throw r0     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
        L_0x0166:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            r0.<init>(r11, r6, r6)     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
            throw r0     // Catch:{ TA -> 0x00fc, IOException -> 0x00f9 }
        L_0x016c:
            com.google.android.gms.internal.ads.TA r2 = new com.google.android.gms.internal.ads.TA
            r3 = 2000(0x7d0, float:2.803E-42)
            r2.<init>(r3, r6, r0)
            throw r2
        L_0x0174:
            throw r0
        L_0x0175:
            r3 = r8
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r4 = "Resource is compressed: "
            java.lang.String r2 = r4.concat(r2)
            r0.<init>(r3, r2, r6)
            throw r0
        L_0x0186:
            r0 = move-exception
            com.google.android.gms.internal.ads.TA r2 = new com.google.android.gms.internal.ads.TA
            r2.<init>(r10, r6, r0)
            throw r2
        L_0x018d:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            java.lang.String r2 = "Resource not found."
            r0.<init>(r10, r2, r6)
            throw r0
        L_0x0195:
            r0 = move-exception
            com.google.android.gms.internal.ads.TA r2 = new com.google.android.gms.internal.ads.TA
            java.lang.String r3 = "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility."
            r2.<init>(r10, r3, r0)
            throw r2
        L_0x019e:
            com.google.android.gms.internal.ads.TA r0 = new com.google.android.gms.internal.ads.TA
            java.lang.String r2 = r2.getScheme()
            java.lang.String r3 = "Unsupported URI scheme ("
            java.lang.String r4 = "). Only android.resource is supported."
            java.lang.String r2 = A.d.k(r3, r2, r4)
            r0.<init>(r5, r2, r6)
            throw r0
        L_0x01b0:
            java.lang.String r2 = "Could not open file descriptor for: "
            r4 = 1
            android.net.Uri r5 = r0.f9395a     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            android.net.Uri r5 = r5.normalizeScheme()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r1.f13749B = r5     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r17.g(r18)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.String r6 = "content"
            java.lang.String r7 = r5.getScheme()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            boolean r6 = r6.equals(r7)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.Object r7 = r1.f13748A
            android.content.ContentResolver r7 = (android.content.ContentResolver) r7
            if (r6 == 0) goto L_0x01e7
            android.os.Bundle r6 = new android.os.Bundle     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r6.<init>()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.String r8 = "android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT"
            r6.putBoolean(r8, r4)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.String r8 = "*/*"
            android.content.res.AssetFileDescriptor r6 = r7.openTypedAssetFileDescriptor(r5, r8, r6)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            goto L_0x01ed
        L_0x01df:
            r0 = move-exception
            r6 = 2000(0x7d0, float:2.803E-42)
            goto L_0x0293
        L_0x01e4:
            r0 = move-exception
            goto L_0x02a2
        L_0x01e7:
            java.lang.String r6 = "r"
            android.content.res.AssetFileDescriptor r6 = r7.openAssetFileDescriptor(r5, r6)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
        L_0x01ed:
            r1.f13751w = r6     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            if (r6 == 0) goto L_0x027d
            long r7 = r6.getLength()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.io.FileDescriptor r5 = r6.getFileDescriptor()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r2.<init>(r5)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r1.f13752x = r2     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r9 = -1
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r11 = 2008(0x7d8, float:2.814E-42)
            r12 = 0
            long r13 = r0.f9397c
            if (r5 == 0) goto L_0x0216
            int r15 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r15 > 0) goto L_0x0210
            goto L_0x0216
        L_0x0210:
            com.google.android.gms.internal.ads.Rt r0 = new com.google.android.gms.internal.ads.Rt     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r0.<init>((int) r11, (java.lang.Exception) r12)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            throw r0     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
        L_0x0216:
            long r15 = r6.getStartOffset()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            long r3 = r15 + r13
            long r3 = r2.skip(r3)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            long r3 = r3 - r15
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 != 0) goto L_0x0277
            r13 = 0
            if (r5 != 0) goto L_0x024b
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            long r3 = r2.size()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 != 0) goto L_0x0239
            r1.f13753y = r9     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r3 = r9
            goto L_0x0253
        L_0x0239:
            long r7 = r2.position()     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            long r3 = r3 - r7
            r1.f13753y = r3     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            int r2 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x0245
            goto L_0x0253
        L_0x0245:
            com.google.android.gms.internal.ads.Rt r0 = new com.google.android.gms.internal.ads.Rt     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r0.<init>((int) r11, (java.lang.Exception) r12)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            throw r0     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
        L_0x024b:
            long r3 = r7 - r3
            r1.f13753y = r3     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            int r2 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r2 < 0) goto L_0x0271
        L_0x0253:
            long r5 = r0.f9398d
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 == 0) goto L_0x0265
            int r7 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x025f
            r3 = r5
            goto L_0x0263
        L_0x025f:
            long r3 = java.lang.Math.min(r3, r5)
        L_0x0263:
            r1.f13753y = r3
        L_0x0265:
            r3 = 1
            r1.f13754z = r3
            r17.k(r18)
            if (r2 == 0) goto L_0x026e
            goto L_0x0270
        L_0x026e:
            long r5 = r1.f13753y
        L_0x0270:
            return r5
        L_0x0271:
            com.google.android.gms.internal.ads.Rt r0 = new com.google.android.gms.internal.ads.Rt     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r0.<init>((int) r11, (java.lang.Exception) r12)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            throw r0     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
        L_0x0277:
            com.google.android.gms.internal.ads.Rt r0 = new com.google.android.gms.internal.ads.Rt     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r0.<init>((int) r11, (java.lang.Exception) r12)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            throw r0     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
        L_0x027d:
            com.google.android.gms.internal.ads.Rt r0 = new com.google.android.gms.internal.ads.Rt     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.io.IOException r3 = new java.io.IOException     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.String r4 = java.lang.String.valueOf(r5)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            java.lang.String r2 = r2.concat(r4)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r3.<init>(r2)     // Catch:{ Rt -> 0x01e4, IOException -> 0x01df }
            r6 = 2000(0x7d0, float:2.803E-42)
            r0.<init>((int) r6, (java.lang.Exception) r3)     // Catch:{ Rt -> 0x01e4, IOException -> 0x0292 }
            throw r0     // Catch:{ Rt -> 0x01e4, IOException -> 0x0292 }
        L_0x0292:
            r0 = move-exception
        L_0x0293:
            com.google.android.gms.internal.ads.Rt r2 = new com.google.android.gms.internal.ads.Rt
            boolean r3 = r0 instanceof java.io.FileNotFoundException
            r4 = 1
            if (r4 == r3) goto L_0x029c
            r3 = r6
            goto L_0x029e
        L_0x029c:
            r3 = 2005(0x7d5, float:2.81E-42)
        L_0x029e:
            r2.<init>((int) r3, (java.lang.Exception) r0)
            throw r2
        L_0x02a2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1003cu.a(com.google.android.gms.internal.ads.Dw):long");
    }

    public final int e(byte[] bArr, int i6, int i7) {
        switch (this.f13750v) {
            case 0:
                if (i7 == 0) {
                    return 0;
                }
                long j = this.f13753y;
                if (j == 0) {
                    return -1;
                }
                if (j != -1) {
                    try {
                        i7 = (int) Math.min(j, (long) i7);
                    } catch (IOException e4) {
                        throw new C1266iv(2000, (Exception) e4);
                    }
                }
                FileInputStream fileInputStream = this.f13752x;
                int i8 = So.f11890a;
                int read = fileInputStream.read(bArr, i6, i7);
                if (read == -1) {
                    return -1;
                }
                long j5 = this.f13753y;
                if (j5 != -1) {
                    this.f13753y = j5 - ((long) read);
                }
                w(read);
                return read;
            default:
                if (i7 == 0) {
                    return 0;
                }
                long j6 = this.f13753y;
                if (j6 == 0) {
                    return -1;
                }
                if (j6 != -1) {
                    try {
                        i7 = (int) Math.min(j6, (long) i7);
                    } catch (IOException e6) {
                        throw new C1266iv(2000, (String) null, e6);
                    }
                }
                FileInputStream fileInputStream2 = this.f13752x;
                int i9 = So.f11890a;
                int read2 = fileInputStream2.read(bArr, i6, i7);
                if (read2 != -1) {
                    long j7 = this.f13753y;
                    if (j7 != -1) {
                        this.f13753y = j7 - ((long) read2);
                    }
                    w(read2);
                    return read2;
                } else if (this.f13753y == -1) {
                    return -1;
                } else {
                    throw new C1266iv(2000, "End of stream reached having not read sufficient data.", new EOFException());
                }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        throw new com.google.android.gms.internal.ads.C1266iv(2000, (java.lang.String) null, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0047, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x005a, code lost:
        throw new com.google.android.gms.internal.ads.C1266iv(2000, (java.lang.String) null, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x005b, code lost:
        r5.f13751w = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x005f, code lost:
        if (r5.f13754z != false) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0061, code lost:
        r5.f13754z = false;
        f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0066, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0083, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0096, code lost:
        throw new com.google.android.gms.internal.ads.C1266iv(2000, (java.lang.Exception) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0097, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00a9, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00bc, code lost:
        throw new com.google.android.gms.internal.ads.C1266iv(2000, (java.lang.Exception) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00bd, code lost:
        r5.f13751w = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00c1, code lost:
        if (r5.f13754z != false) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00c3, code lost:
        r5.f13754z = false;
        f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00c8, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:10:0x0019, B:18:0x002f, B:26:0x003f] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:50:0x007b, B:58:0x0091, B:66:0x00a1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r5 = this;
            int r0 = r5.f13750v
            switch(r0) {
                case 0: goto L_0x0067;
                default: goto L_0x0005;
            }
        L_0x0005:
            r0 = 0
            r5.f13749B = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f13752x     // Catch:{ IOException -> 0x0015 }
            if (r3 == 0) goto L_0x0017
            r3.close()     // Catch:{ IOException -> 0x0015 }
            goto L_0x0017
        L_0x0013:
            r3 = move-exception
            goto L_0x003d
        L_0x0015:
            r3 = move-exception
            goto L_0x0037
        L_0x0017:
            r5.f13752x = r0
            android.content.res.AssetFileDescriptor r3 = r5.f13751w     // Catch:{ IOException -> 0x0021 }
            if (r3 == 0) goto L_0x0023
            r3.close()     // Catch:{ IOException -> 0x0021 }
            goto L_0x0023
        L_0x0021:
            r3 = move-exception
            goto L_0x002f
        L_0x0023:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x002e
            r5.f13754z = r2
            r5.f()
        L_0x002e:
            return
        L_0x002f:
            com.google.android.gms.internal.ads.TA r4 = new com.google.android.gms.internal.ads.TA     // Catch:{ all -> 0x0035 }
            r4.<init>(r1, r0, r3)     // Catch:{ all -> 0x0035 }
            throw r4     // Catch:{ all -> 0x0035 }
        L_0x0035:
            r1 = move-exception
            goto L_0x005b
        L_0x0037:
            com.google.android.gms.internal.ads.TA r4 = new com.google.android.gms.internal.ads.TA     // Catch:{ all -> 0x0013 }
            r4.<init>(r1, r0, r3)     // Catch:{ all -> 0x0013 }
            throw r4     // Catch:{ all -> 0x0013 }
        L_0x003d:
            r5.f13752x = r0
            android.content.res.AssetFileDescriptor r4 = r5.f13751w     // Catch:{ IOException -> 0x0047 }
            if (r4 == 0) goto L_0x0049
            r4.close()     // Catch:{ IOException -> 0x0047 }
            goto L_0x0049
        L_0x0047:
            r3 = move-exception
            goto L_0x0055
        L_0x0049:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x0054
            r5.f13754z = r2
            r5.f()
        L_0x0054:
            throw r3
        L_0x0055:
            com.google.android.gms.internal.ads.TA r4 = new com.google.android.gms.internal.ads.TA     // Catch:{ all -> 0x0035 }
            r4.<init>(r1, r0, r3)     // Catch:{ all -> 0x0035 }
            throw r4     // Catch:{ all -> 0x0035 }
        L_0x005b:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x0066
            r5.f13754z = r2
            r5.f()
        L_0x0066:
            throw r1
        L_0x0067:
            r0 = 0
            r5.f13749B = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f13752x     // Catch:{ IOException -> 0x0077 }
            if (r3 == 0) goto L_0x0079
            r3.close()     // Catch:{ IOException -> 0x0077 }
            goto L_0x0079
        L_0x0075:
            r3 = move-exception
            goto L_0x009f
        L_0x0077:
            r3 = move-exception
            goto L_0x0099
        L_0x0079:
            r5.f13752x = r0
            android.content.res.AssetFileDescriptor r3 = r5.f13751w     // Catch:{ IOException -> 0x0083 }
            if (r3 == 0) goto L_0x0085
            r3.close()     // Catch:{ IOException -> 0x0083 }
            goto L_0x0085
        L_0x0083:
            r3 = move-exception
            goto L_0x0091
        L_0x0085:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x0090
            r5.f13754z = r2
            r5.f()
        L_0x0090:
            return
        L_0x0091:
            com.google.android.gms.internal.ads.Rt r4 = new com.google.android.gms.internal.ads.Rt     // Catch:{ all -> 0x0097 }
            r4.<init>((int) r1, (java.lang.Exception) r3)     // Catch:{ all -> 0x0097 }
            throw r4     // Catch:{ all -> 0x0097 }
        L_0x0097:
            r1 = move-exception
            goto L_0x00bd
        L_0x0099:
            com.google.android.gms.internal.ads.Rt r4 = new com.google.android.gms.internal.ads.Rt     // Catch:{ all -> 0x0075 }
            r4.<init>((int) r1, (java.lang.Exception) r3)     // Catch:{ all -> 0x0075 }
            throw r4     // Catch:{ all -> 0x0075 }
        L_0x009f:
            r5.f13752x = r0
            android.content.res.AssetFileDescriptor r4 = r5.f13751w     // Catch:{ IOException -> 0x00a9 }
            if (r4 == 0) goto L_0x00ab
            r4.close()     // Catch:{ IOException -> 0x00a9 }
            goto L_0x00ab
        L_0x00a9:
            r3 = move-exception
            goto L_0x00b7
        L_0x00ab:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x00b6
            r5.f13754z = r2
            r5.f()
        L_0x00b6:
            throw r3
        L_0x00b7:
            com.google.android.gms.internal.ads.Rt r4 = new com.google.android.gms.internal.ads.Rt     // Catch:{ all -> 0x0097 }
            r4.<init>((int) r1, (java.lang.Exception) r3)     // Catch:{ all -> 0x0097 }
            throw r4     // Catch:{ all -> 0x0097 }
        L_0x00bd:
            r5.f13751w = r0
            boolean r0 = r5.f13754z
            if (r0 == 0) goto L_0x00c8
            r5.f13754z = r2
            r5.f()
        L_0x00c8:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1003cu.h():void");
    }

    public final Uri j() {
        switch (this.f13750v) {
            case 0:
                return (Uri) this.f13749B;
            default:
                Dw dw = (Dw) this.f13749B;
                if (dw != null) {
                    return dw.f9395a;
                }
                return null;
        }
    }
}

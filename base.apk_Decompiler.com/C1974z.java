package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.z  reason: case insensitive filesystem */
public final class C1974z {

    /* renamed from: a  reason: collision with root package name */
    public long f17916a = -1;

    /* renamed from: b  reason: collision with root package name */
    public long f17917b = -1;

    /* renamed from: c  reason: collision with root package name */
    public long f17918c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f17919d = -1;

    /* renamed from: e  reason: collision with root package name */
    public long f17920e = -1;

    /* renamed from: f  reason: collision with root package name */
    public long f17921f = -1;

    /* renamed from: g  reason: collision with root package name */
    public long f17922g = -1;

    /* renamed from: h  reason: collision with root package name */
    public long f17923h = -1;

    public static long a(long j, long j5, long j6, long j7, long j8, long j9) {
        if (j7 + 1 >= j8 || 1 + j5 >= j6) {
            return j7;
        }
        long j10 = (long) ((((float) (j8 - j7)) / ((float) (j6 - j5))) * ((float) (j - j5)));
        int i6 = So.f11890a;
        return Math.max(j7, Math.min(((j7 + j10) - j9) - (j10 / 20), j8 - 1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00be, code lost:
        if (r6.contains("REWARDED") == false) goto L_0x00c5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(android.content.Context r6, android.view.View r7) {
        /*
            r5 = this;
            long r0 = r5.f17918c
            r5.f17919d = r0
            long r0 = android.os.SystemClock.uptimeMillis()
            r5.f17918c = r0
            long r0 = r5.f17920e
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0014
            r5.f17921f = r0
        L_0x0014:
            java.lang.String r0 = "window"
            java.lang.Object r6 = r6.getSystemService(r0)
            android.view.WindowManager r6 = (android.view.WindowManager) r6
            android.view.Display r6 = r6.getDefaultDisplay()
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            r6.getRealMetrics(r0)     // Catch:{ NoSuchMethodError -> 0x0029 }
            goto L_0x002c
        L_0x0029:
            r6.getMetrics(r0)
        L_0x002c:
            int r6 = r0.widthPixels
            int r1 = r0.heightPixels
            int r6 = r6 * r1
            if (r7 != 0) goto L_0x0035
            goto L_0x00c5
        L_0x0035:
            int r1 = r7.getWidth()
            int r4 = r0.widthPixels
            int r1 = java.lang.Math.min(r1, r4)
            int r4 = r7.getHeight()
            int r0 = r0.heightPixels
            int r0 = java.lang.Math.min(r4, r0)
            int r0 = r0 * r1
            int r1 = r0 + r0
            if (r1 < r6) goto L_0x004f
            goto L_0x00c0
        L_0x004f:
            if (r0 != 0) goto L_0x00c5
            java.lang.Class r6 = r7.getClass()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r6 = r6.getName()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r0 = "DebugGestureViewWrapper"
            boolean r6 = r6.contains(r0)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            r0 = 0
            if (r6 == 0) goto L_0x0068
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            android.view.View r7 = r7.getChildAt(r0)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
        L_0x0068:
            java.lang.Class r6 = r7.getClass()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r1 = "getAdConfiguration"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.reflect.Method r6 = r6.getMethod(r1, r4)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Object r6 = r6.invoke(r7, r0)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Class r7 = r6.getClass()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r0 = "adType"
            java.lang.reflect.Field r7 = r7.getField(r0)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Object r7 = r7.get(r6)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            r7.intValue()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Class r6 = r6.getClass()     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r0 = "adTypeToString"
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r1)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.Object[] r7 = new java.lang.Object[]{r7}     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            r0 = 0
            java.lang.Object r6 = r6.invoke(r0, r7)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            java.lang.String r7 = "INTERSTITIAL"
            boolean r7 = r6.contains(r7)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            if (r7 != 0) goto L_0x00c0
            java.lang.String r7 = "APP_OPEN"
            boolean r7 = r6.contains(r7)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            if (r7 != 0) goto L_0x00c0
            java.lang.String r7 = "REWARDED"
            boolean r6 = r6.contains(r7)     // Catch:{ ReflectiveOperationException | SecurityException -> 0x00c5 }
            if (r6 == 0) goto L_0x00c5
        L_0x00c0:
            long r6 = r5.f17918c
            r5.f17920e = r6
            return
        L_0x00c5:
            r5.f17920e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1974z.b(android.content.Context, android.view.View):void");
    }
}

package com.stoopidideas.attendex;

import H5.s;
import H5.t;
import I5.b;
import Y0.C0478v;
import Y0.x;
import Y0.y;
import Y4.g;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.concurrent.TimeUnit;
import n5.h;

public final class AttendanceUpdateWorker extends Worker {

    /* renamed from: v  reason: collision with root package name */
    public final Context f19143v;

    /* renamed from: w  reason: collision with root package name */
    public final t f19144w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AttendanceUpdateWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        h.e("context", context);
        h.e("params", workerParameters);
        this.f19143v = context;
        s sVar = new s();
        h.e("unit", TimeUnit.SECONDS);
        sVar.f2288r = b.b();
        sVar.f2289s = b.b();
        this.f19144w = new t(sVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0118, code lost:
        if (r5 != null) goto L_0x011c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0159, code lost:
        if (r0 > 0) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x016b, code lost:
        if (r0 > 0) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x018f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0190, code lost:
        com.google.android.gms.internal.measurement.G1.d(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0193, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map a() {
        /*
            r13 = this;
            r0 = 2
            android.content.Context r1 = r13.f19143v
            java.lang.String r2 = "FlutterSharedPreferences"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            java.lang.String r2 = "flutter.user_data"
            r4 = 0
            java.lang.String r1 = r1.getString(r2, r4)
            if (r1 != 0) goto L_0x0034
            java.lang.String r0 = "percentage"
            r1 = 0
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            Y4.g r2 = new Y4.g
            r2.<init>(r0, r1)
            java.lang.String r0 = "lectureCount"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            Y4.g r3 = new Y4.g
            r3.<init>(r0, r1)
            Y4.g[] r0 = new Y4.g[]{r2, r3}
            java.util.Map r0 = Z4.x.a0(r0)
            return r0
        L_0x0034:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
            java.lang.String r1 = "xuser_id"
            java.lang.String r1 = r2.getString(r1)
            java.lang.String r5 = "token"
            java.lang.String r2 = r2.getString(r5)
            com.google.firebase.messaging.u r5 = new com.google.firebase.messaging.u
            r6 = 3
            r5.<init>((int) r6)
            java.lang.String r6 = "https://tracksheet-backend-74180117907.asia-south2.run.app/api/attendance-percentage"
            java.lang.String r7 = "ws:"
            r8 = 1
            boolean r7 = v5.m.T(r6, r7, r8)
            if (r7 == 0) goto L_0x005f
            java.lang.String r6 = "ps://tracksheet-backend-74180117907.asia-south2.run.app/api/attendance-percentage"
            java.lang.String r7 = "http:"
            java.lang.String r6 = r7.concat(r6)
            goto L_0x006f
        L_0x005f:
            java.lang.String r7 = "wss:"
            boolean r7 = v5.m.T(r6, r7, r8)
            if (r7 == 0) goto L_0x006f
            java.lang.String r6 = "s://tracksheet-backend-74180117907.asia-south2.run.app/api/attendance-percentage"
            java.lang.String r7 = "https:"
            java.lang.String r6 = r7.concat(r6)
        L_0x006f:
            java.lang.String r7 = "<this>"
            n5.h.e(r7, r6)
            H5.o r7 = new H5.o
            r7.<init>()
            r7.c(r4, r6)
            H5.p r6 = r7.a()
            r5.f18909t = r6
            java.lang.String r6 = "X-UserId"
            n5.h.b(r1)
            r5.e(r6, r1)
            java.lang.String r1 = "Authorization"
            n5.h.b(r2)
            r5.e(r1, r2)
            java.lang.String r1 = "Content-Type"
            java.lang.String r2 = "application/json"
            r5.e(r1, r2)
            java.lang.String r1 = "Accept"
            java.lang.String r2 = "application/json"
            r5.e(r1, r2)
            M1.n r1 = r5.f()
            H5.t r2 = r13.f19144w
            r2.getClass()
            L5.g r5 = new L5.g
            r5.<init>(r2, r1)
            java.util.concurrent.atomic.AtomicBoolean r1 = r5.f2801v
            boolean r1 = r1.compareAndSet(r3, r8)
            if (r1 == 0) goto L_0x01b7
            L5.f r1 = r5.f2800u
            r1.h()
            P5.o r1 = P5.o.f4963a
            P5.o r1 = P5.o.f4963a
            java.lang.Object r1 = r1.g()
            r5.f2802w = r1
            com.google.android.gms.internal.ads.cd r1 = r2.f2307r     // Catch:{ all -> 0x01aa }
            monitor-enter(r1)     // Catch:{ all -> 0x01aa }
            java.lang.Object r6 = r1.f13674v     // Catch:{ all -> 0x01ac }
            java.util.ArrayDeque r6 = (java.util.ArrayDeque) r6     // Catch:{ all -> 0x01ac }
            r6.add(r5)     // Catch:{ all -> 0x01ac }
            monitor-exit(r1)     // Catch:{ all -> 0x01aa }
            H5.w r1 = r5.d()     // Catch:{ all -> 0x01aa }
            com.google.android.gms.internal.ads.cd r2 = r2.f2307r
            r2.d(r5)
            int r2 = r1.f2343u
            r5 = 200(0xc8, float:2.8E-43)
            if (r5 > r2) goto L_0x019c
            r5 = 300(0x12c, float:4.2E-43)
            if (r2 >= r5) goto L_0x019c
            H5.y r1 = r1.f2346x
            if (r1 == 0) goto L_0x0194
            U5.h r2 = r1.f()
            H5.r r1 = r1.b()     // Catch:{ all -> 0x018d }
            if (r1 == 0) goto L_0x011a
            java.nio.charset.Charset r5 = v5.C2760a.f22122a     // Catch:{ all -> 0x018d }
            java.lang.String[] r1 = r1.f2271b     // Catch:{ all -> 0x018d }
            int r6 = r1.length     // Catch:{ all -> 0x018d }
            int r6 = r6 + -1
            int r6 = P5.m.w(r3, r6, r0)     // Catch:{ all -> 0x018d }
            if (r6 < 0) goto L_0x0111
            r7 = r3
        L_0x00ff:
            r9 = r1[r7]     // Catch:{ all -> 0x018d }
            java.lang.String r10 = "charset"
            boolean r9 = v5.m.P(r9, r10, r8)     // Catch:{ all -> 0x018d }
            if (r9 == 0) goto L_0x010d
            int r7 = r7 + r8
            r4 = r1[r7]     // Catch:{ all -> 0x018d }
            goto L_0x0111
        L_0x010d:
            if (r7 == r6) goto L_0x0111
            int r7 = r7 + r0
            goto L_0x00ff
        L_0x0111:
            if (r4 != 0) goto L_0x0114
            goto L_0x0118
        L_0x0114:
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r4)     // Catch:{ IllegalArgumentException -> 0x0118 }
        L_0x0118:
            if (r5 != 0) goto L_0x011c
        L_0x011a:
            java.nio.charset.Charset r5 = v5.C2760a.f22122a     // Catch:{ all -> 0x018d }
        L_0x011c:
            java.nio.charset.Charset r0 = I5.b.r(r2, r5)     // Catch:{ all -> 0x018d }
            java.lang.String r0 = r2.U(r0)     // Catch:{ all -> 0x018d }
            r2.close()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "data"
            org.json.JSONObject r0 = r1.getJSONObject(r0)
            java.lang.String r1 = "attendancePercentage"
            double r1 = r0.getDouble(r1)
            java.lang.String r4 = "totalLectures"
            int r4 = r0.getInt(r4)
            java.lang.String r5 = "totalPresent"
            int r0 = r0.getInt(r5)
            r5 = 4634978072750194688(0x4052c00000000000, double:75.0)
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r9 = 100
            if (r7 < 0) goto L_0x015d
            double r7 = (double) r4
            double r7 = r7 * r5
            double r4 = (double) r9
            double r7 = r7 / r4
            double r4 = java.lang.Math.ceil(r7)
            int r4 = (int) r4
            int r0 = r0 - r4
            if (r0 <= 0) goto L_0x016e
        L_0x015b:
            r3 = r0
            goto L_0x016e
        L_0x015d:
            double r9 = (double) r9
            double r5 = r5 / r9
            double r9 = (double) r4
            double r9 = r9 * r5
            double r11 = (double) r0
            double r9 = r9 - r11
            double r7 = (double) r8
            double r7 = r7 - r5
            double r9 = r9 / r7
            double r4 = java.lang.Math.ceil(r9)
            int r0 = (int) r4
            if (r0 <= 0) goto L_0x016e
            goto L_0x015b
        L_0x016e:
            java.lang.String r0 = "percentage"
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            Y4.g r2 = new Y4.g
            r2.<init>(r0, r1)
            java.lang.String r0 = "lectureCount"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            Y4.g r3 = new Y4.g
            r3.<init>(r0, r1)
            Y4.g[] r0 = new Y4.g[]{r2, r3}
            java.util.Map r0 = Z4.x.a0(r0)
            return r0
        L_0x018d:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x018f }
        L_0x018f:
            r1 = move-exception
            com.google.android.gms.internal.measurement.G1.d(r2, r0)
            throw r1
        L_0x0194:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Empty response"
            r0.<init>(r1)
            throw r0
        L_0x019c:
            java.lang.Exception r0 = new java.lang.Exception
            int r1 = r1.f2343u
            java.lang.String r2 = "API call failed: "
            java.lang.String r1 = n.C2477s.c(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x01aa:
            r0 = move-exception
            goto L_0x01af
        L_0x01ac:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x01ac }
            throw r0     // Catch:{ all -> 0x01aa }
        L_0x01af:
            H5.t r1 = r5.f2797r
            com.google.android.gms.internal.ads.cd r1 = r1.f2307r
            r1.d(r5)
            throw r0
        L_0x01b7:
            java.lang.String r0 = "Already Executed"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stoopidideas.attendex.AttendanceUpdateWorker.a():java.util.Map");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.util.Map r9) {
        /*
            r8 = this;
            android.widget.RemoteViews r0 = new android.widget.RemoteViews
            android.content.Context r1 = r8.f19143v
            java.lang.String r2 = r1.getPackageName()
            r3 = 2131427357(0x7f0b001d, float:1.8476328E38)
            r0.<init>(r2, r3)
            java.lang.String r2 = "percentage"
            java.lang.Object r2 = r9.get(r2)
            boolean r3 = r2 instanceof java.lang.Double
            r4 = 0
            if (r3 == 0) goto L_0x001c
            java.lang.Double r2 = (java.lang.Double) r2
            goto L_0x001d
        L_0x001c:
            r2 = r4
        L_0x001d:
            if (r2 == 0) goto L_0x0024
            double r2 = r2.doubleValue()
            goto L_0x0026
        L_0x0024:
            r2 = 0
        L_0x0026:
            java.lang.String r5 = "lectureCount"
            java.lang.Object r9 = r9.get(r5)
            boolean r5 = r9 instanceof java.lang.Integer
            if (r5 == 0) goto L_0x0033
            r4 = r9
            java.lang.Integer r4 = (java.lang.Integer) r4
        L_0x0033:
            r9 = 0
            if (r4 == 0) goto L_0x003b
            int r4 = r4.intValue()
            goto L_0x003c
        L_0x003b:
            r4 = r9
        L_0x003c:
            int r5 = (int) r2
            r6 = 2131231709(0x7f0803dd, float:1.8079507E38)
            r7 = 100
            r0.setProgressBar(r6, r7, r5, r9)
            java.lang.Double r9 = java.lang.Double.valueOf(r2)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r5 = 1
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r5)
            java.lang.String r6 = "%.1f%%"
            java.lang.String r9 = java.lang.String.format(r6, r9)
            r6 = 2131231708(0x7f0803dc, float:1.8079505E38)
            r0.setTextViewText(r6, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            if (r4 != r5) goto L_0x0072
            r9.<init>()
            r9.append(r4)
            java.lang.String r4 = "\nlecture"
        L_0x006a:
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            goto L_0x007b
        L_0x0072:
            r9.<init>()
            r9.append(r4)
            java.lang.String r4 = "\nlectures"
            goto L_0x006a
        L_0x007b:
            r4 = 2131231707(0x7f0803db, float:1.8079503E38)
            r0.setTextViewText(r4, r9)
            r5 = 4634978072750194688(0x4052c00000000000, double:75.0)
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 < 0) goto L_0x008e
            r9 = 2131165330(0x7f070092, float:1.7944874E38)
            goto L_0x0091
        L_0x008e:
            r9 = 2131165356(0x7f0700ac, float:1.7944927E38)
        L_0x0091:
            java.lang.String r2 = "setBackgroundResource"
            r0.setInt(r4, r2, r9)
            android.appwidget.AppWidgetManager r9 = android.appwidget.AppWidgetManager.getInstance(r1)
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.Class<com.stoopidideas.attendex.AttendanceWidgetProvider> r3 = com.stoopidideas.attendex.AttendanceWidgetProvider.class
            r2.<init>(r1, r3)
            r9.updateAppWidget(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stoopidideas.attendex.AttendanceUpdateWorker.b(java.util.Map):void");
    }

    public final y doWork() {
        try {
            b(a());
            return new x();
        } catch (Exception unused) {
            b(Z4.x.a0(new g("percentage", Double.valueOf(0.0d)), new g("lectureCount", 0)));
            return new C0478v();
        }
    }
}

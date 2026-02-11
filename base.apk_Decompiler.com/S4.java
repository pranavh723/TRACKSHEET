package com.google.android.gms.internal.ads;

import M1.r;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.measurement.L1;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public final class S4 implements R4 {

    /* renamed from: O  reason: collision with root package name */
    public static volatile C1191h5 f11725O = null;

    /* renamed from: P  reason: collision with root package name */
    public static final Object f11726P = new Object();

    /* renamed from: Q  reason: collision with root package name */
    public static boolean f11727Q = false;

    /* renamed from: R  reason: collision with root package name */
    public static long f11728R;

    /* renamed from: S  reason: collision with root package name */
    public static X4 f11729S;

    /* renamed from: T  reason: collision with root package name */
    public static C1453n5 f11730T;
    public static C1974z U;

    /* renamed from: V  reason: collision with root package name */
    public static Kq f11731V;

    /* renamed from: W  reason: collision with root package name */
    public static X4 f11732W;

    /* renamed from: A  reason: collision with root package name */
    public double f11733A;

    /* renamed from: B  reason: collision with root package name */
    public double f11734B;

    /* renamed from: C  reason: collision with root package name */
    public double f11735C;

    /* renamed from: D  reason: collision with root package name */
    public float f11736D;
    public float E;

    /* renamed from: F  reason: collision with root package name */
    public float f11737F;

    /* renamed from: G  reason: collision with root package name */
    public float f11738G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f11739H = false;
    public boolean I = false;

    /* renamed from: J  reason: collision with root package name */
    public final DisplayMetrics f11740J;

    /* renamed from: K  reason: collision with root package name */
    public final Sn f11741K;

    /* renamed from: L  reason: collision with root package name */
    public final L1 f11742L;

    /* renamed from: M  reason: collision with root package name */
    public C1365l5 f11743M;

    /* renamed from: N  reason: collision with root package name */
    public final HashMap f11744N;

    /* renamed from: r  reason: collision with root package name */
    public MotionEvent f11745r;

    /* renamed from: s  reason: collision with root package name */
    public final LinkedList f11746s = new LinkedList();

    /* renamed from: t  reason: collision with root package name */
    public long f11747t = 0;

    /* renamed from: u  reason: collision with root package name */
    public long f11748u = 0;

    /* renamed from: v  reason: collision with root package name */
    public long f11749v = 0;

    /* renamed from: w  reason: collision with root package name */
    public long f11750w = 0;

    /* renamed from: x  reason: collision with root package name */
    public long f11751x = 0;

    /* renamed from: y  reason: collision with root package name */
    public long f11752y = 0;

    /* renamed from: z  reason: collision with root package name */
    public long f11753z = 0;

    public S4(Context context, L1 l12) {
        try {
            G4.b();
            this.f11740J = context.getResources().getDisplayMetrics();
            if (((Boolean) r.f3035d.f3038c.a(H7.f9923P2)).booleanValue()) {
                this.f11741K = new Sn(5);
            }
        } catch (Throwable unused) {
        }
        this.f11744N = new HashMap();
        this.f11742L = l12;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(17:9|10|11|(3:13|14|15)|18|(3:20|21|(3:23|24|25))|26|28|29|(2:31|(3:33|34|35))|36|37|(3:39|40|41)|42|43|(3:45|46|47)|(3:48|49|(3:51|52|53))) */
    /* JADX WARNING: Can't wrap try/catch for region: R(19:9|10|11|(3:13|14|15)|18|(3:20|21|(3:23|24|25))|26|28|29|(2:31|(3:33|34|35))|36|37|(3:39|40|41)|42|43|(3:45|46|47)|48|49|(3:51|52|53)) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x01a3 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x01c2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:48:0x01e2 */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1191h5 o(android.content.Context r6, boolean r7) {
        /*
            com.google.android.gms.internal.ads.h5 r0 = f11725O
            if (r0 != 0) goto L_0x020b
            java.lang.Object r0 = f11726P
            monitor-enter(r0)
            com.google.android.gms.internal.ads.h5 r1 = f11725O     // Catch:{ all -> 0x0032 }
            if (r1 != 0) goto L_0x0207
            com.google.android.gms.internal.ads.X4 r1 = f11732W     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.h5 r6 = com.google.android.gms.internal.ads.C1191h5.c(r6, r7, r1)     // Catch:{ all -> 0x0032 }
            boolean r7 = r6.f14380n     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x0205
            r7 = 0
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10082o3     // Catch:{ IllegalStateException -> 0x0035 }
            M1.r r2 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x0035 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ IllegalStateException -> 0x0035 }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ IllegalStateException -> 0x0035 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ IllegalStateException -> 0x0035 }
            boolean r1 = r1.booleanValue()     // Catch:{ IllegalStateException -> 0x0035 }
            if (r1 == 0) goto L_0x0035
            java.lang.String r1 = "3QMMpCe3Qy9aYX2r/1o9gJHE8Rt5JbC6r/4TeFP7LHfGQR6I5KVhalpBn617MkoW"
            java.lang.String r2 = "cV7riXklhJH/xAMJcQHHgi0RuQdff9KlzD154MzJj7E="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            goto L_0x0035
        L_0x0032:
            r6 = move-exception
            goto L_0x0209
        L_0x0035:
            java.lang.String r1 = "et8uPyL5T+C9G7db91HT+54L67vy53kJ7QvLyyKfZ2S4wLJkebrerUv1JU1b6VFp"
            java.lang.String r2 = "VUIqRmurDsSBl7wrZq151AWetpj7hiVUMSXs8mnIJPg="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "Ao1l1J/gSn9Cy+MApMOTpHsBjuoY9zqSxq1+8qf+G4tKnVjUtrc2evw0XGJczOw/"
            java.lang.String r2 = "2yEUF0yl11FlF7CO4+/ZW6XNRqnQG1tr8tD2OdUjlVM="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "bG+XqwiSuuiSQqDJYzFySEsAbIA1H8uMEv4Fq5XreeaHTwzYlb/A5xSXvgG7+Sns"
            java.lang.String r2 = "APVOkq0Gz4B2bIz+C2PxrsnZ7/n2oTnYdV7sM1bdTS4="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "4Zf4Tomu37/6FX0mX97agkSMasRCdYamHdKukE8saU8mPNW4t6cVjcP7DSXNReFp"
            java.lang.String r2 = "eWfhPdiS5v8GxFs0Hf2vsL2scmctLu9oVNuwcH5ilps="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "8+bnXO0i9kO3xwCEHXMjyf9ln6VuKyoHadWIYgHrTDSR3502XIoOPihKg4JaPkpy"
            java.lang.String r2 = "29l8g2/DuOCfkwwmtU7hAHVUPxWQHPSz3q8jo0Ypjjw="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "+jpQfteoKsU8e0zyijBR7fCe8dkksM9fUkUT9joGU+rL3xYgFRn32AvsBncipL+0"
            java.lang.String r2 = "R4HkotAAh59bRbUUwmdsoAeKcxVOJxYSFLLWUd6Flbw="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0032 }
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "qcIEHLTfCREySmhTcfhBykVOucbCVf1J7ci0US35SgegClSZdV4T0wPo3J98WqQi"
            java.lang.String r2 = "bWwqZRSWUz53lqOJOzvFWLzapmrfK2QHVsSIKaZ59UU="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "paWE2wqxriEOnjKmZda4l7aMFrHfqXX/fY1F1oJ1dgH9mE52a/hg9qIyflHpJMem"
            java.lang.String r2 = "tie4Nx2Rx4mPGYaXTS6CVbCX9qOpzvyYTYhXBAGWcg8="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "HN4+C2dRVVgLApw7a0dbJrH83vlko+Zsas4+4R/mHjPZUxg1LlrxRp2aHTt6rjWT"
            java.lang.String r2 = "fgSlfs1AoVvWmFAI0L4bM8sFhtzKGlVmiCeUjqNNClc="
            java.lang.Class<android.view.MotionEvent> r3 = android.view.MotionEvent.class
            java.lang.Class<android.util.DisplayMetrics> r5 = android.util.DisplayMetrics.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r5}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "y+uLRwaT38j+5Ojt0jNg8CP1INRTonNdKS21hXvuLWzXCPn6BT5lkjoTtfL8eaRY"
            java.lang.String r2 = "jeMb2SkjUriMmOO9zB/cHdgODJP8JUTLeTYJGbZkKtI="
            java.lang.Class<android.view.MotionEvent> r3 = android.view.MotionEvent.class
            java.lang.Class<android.util.DisplayMetrics> r5 = android.util.DisplayMetrics.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r5}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "ZFQ8Usl03GVbm6FFMmeSH7p/f/dDlZfuQw0gtftw4j1XaHWjVibn46gmN/WjoCN2"
            java.lang.String r2 = "nES3L8mGkoWrH5JqEq3hlXv3CaWWC5TytOWxYGABsdE="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "dA064m2ZUYG0yhXwELrkTlzdvl2eO4aE5sy5cB8j/bTSuEue0U48dVh9pkXbFiE1"
            java.lang.String r2 = "F2M5z4XeTn27F5LKy6wt7Gr39E0q7FeQyL+BvA48crs="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "496dpPiVBlKLJl+6GqQcdxxWKnNUTzi6YOwAhFFFD6beVSeyQO/1LvIZEYZZJ0Qz"
            java.lang.String r2 = "c4v1i/raIY0Ei0Tuq9iaU99feAhkgfxr3x1mgUKZTmQ="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "rg86u8Eiqxk6VzSfgrKDoC73JsO3wASlPs0PLBruSPSI51JFquvfLwP4MA3jyAkS"
            java.lang.String r2 = "9xZbPfpRHpBIYpyLBUW5yIyQeOU6mHT//sEzHeVaxyc="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "lCB1qsaFUgDlpQrt2rxj7m3A5YhpggpEdNl1gJJq1my0pJeHpAUzwbqaBzvZY/fJ"
            java.lang.String r2 = "bxqysg92iiyTrXcgOUndsxm+L6ljg9XZlLWW9ddD2SQ="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "9izW6FUFLtk62QdjeeyIqMl6xfXLTARD/lNnuQcL/Hc/sSg4XbTVIcokF7QF16TK"
            java.lang.String r2 = "RjTdzEksaRWw8AKKv6gPwS/gYbKt5UcAWH2+r4IISBo="
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "Ve21h85y8zyXmD7mYX40CbhQPgnShWjzbHE4yCJKJ6FL+RV7KGtw6p1aNaOQtQCP"
            java.lang.String r2 = "DdaQauG5oPDgpLWEm8FjS9mWezFUY9FDIRvqk+aVXxI="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4, r5}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b"
            java.lang.String r2 = "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA="
            java.lang.Class<java.lang.StackTraceElement[]> r3 = java.lang.StackTraceElement[].class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "qdXdYKGIDEc2nBTvoPjz+CgR+4W5sp2yvVwp3UKT3AUX5lHNEM0A4zI5MI07tN9G"
            java.lang.String r2 = "GvtK8JGCkHfavcPlTIA1koV/bSO3r4QwG/aY/ttYw/o="
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.Class<android.util.DisplayMetrics> r5 = android.util.DisplayMetrics.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r5, r4, r4}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "lX7Ros7P0iIUcvtNHUv4w251LjEysSeKk+GMaeRlDGSoAtFhlMV2cZDKW9all6MA"
            java.lang.String r2 = "Nja0+UFQndq3CGvmIApKkpLrE9ayFb3u5RBufCtuuPA="
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "rbM1+IJKml7pK+8stsIEoLVWU08Pr9FbdEoZJlCacgPQDaiImdRY7YZ1yR+usDwp"
            java.lang.String r2 = "qIQ8RScVvIrhv3pJZgjHxMU1QEZI7Qp5PW5iOiVriA8="
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.Class<android.app.Activity> r5 = android.app.Activity.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r5, r4}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "mL/M8ecQGt8RmCRDQPcbWEE+oWeZ4Wc+YCIErjOqEy2nibA6S7moTyTBkn8UDgvs"
            java.lang.String r2 = "KC/lBg1nYoL5pL7BWJbzywoEHmWUpTVVfaLhnCVLguw="
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x0032 }
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = "PLWAGuc9eGGkB7fEv1NSIajm88gMwmW2vJ/BB7MwKDlAJ1VFMqlNlChGdi0N36Sv"
            java.lang.String r2 = "5Fpil0dFD8MdA8flm91gm9c/in15QVcQqRGYAh4ho8A="
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x0032 }
            r6.e(r1, r2, r7)     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10103r3     // Catch:{ IllegalStateException -> 0x016f }
            M1.r r1 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x016f }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ IllegalStateException -> 0x016f }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ IllegalStateException -> 0x016f }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ IllegalStateException -> 0x016f }
            boolean r7 = r7.booleanValue()     // Catch:{ IllegalStateException -> 0x016f }
            if (r7 == 0) goto L_0x016f
            java.lang.String r7 = "ZQuMSqLu1gdm/gMzUvHWBkU0Sn7gMow0arYusmUfoGeG+b5t8M6fSL0HewVMmbAc"
            java.lang.String r1 = "fXma+90wsiayVNPFngiOIHN3H33XPFacSJs09CpdE6Q="
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
        L_0x016f:
            java.lang.String r7 = "7zfYtAYfU8RyLus3pTVYiDJZ+HZczufrX20ZdBdGVmDih6KBiQM6OEgKKEP314sw"
            java.lang.String r1 = "NM3DZxyt5wBACuHNvWC61IN6UcTfsvsHrZGmwiAWSWg="
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ IllegalStateException -> 0x01a3 }
            r1 = 26
            if (r7 < r1) goto L_0x01a3
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10110s3     // Catch:{ IllegalStateException -> 0x01a3 }
            M1.r r1 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x01a3 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ IllegalStateException -> 0x01a3 }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ IllegalStateException -> 0x01a3 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ IllegalStateException -> 0x01a3 }
            boolean r7 = r7.booleanValue()     // Catch:{ IllegalStateException -> 0x01a3 }
            if (r7 == 0) goto L_0x01a3
            java.lang.String r7 = "KjFacdNn5PPWCLQokyVsHYZkpB7lI2vjo8OL1Ig4+GFqroO1kDAlu4WZvBEp2Hv+"
            java.lang.String r1 = "4bybCIkxTAtnHNWCdmL1dmda4M1ht3MZm0TchEEbK5g="
            java.lang.Class<android.net.NetworkCapabilities> r2 = android.net.NetworkCapabilities.class
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x0032 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3, r3}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
        L_0x01a3:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f9923P2     // Catch:{ IllegalStateException -> 0x01c2 }
            M1.r r1 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x01c2 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ IllegalStateException -> 0x01c2 }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ IllegalStateException -> 0x01c2 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ IllegalStateException -> 0x01c2 }
            boolean r7 = r7.booleanValue()     // Catch:{ IllegalStateException -> 0x01c2 }
            if (r7 == 0) goto L_0x01c2
            java.lang.String r7 = "YKQeaDOOJVYHYUK9Ci1tFvlnBAOpZht8/yLFuhAxLhcKuJay9vHjP+2zexHIKVEK"
            java.lang.String r1 = "wbzNkREEDJTKf6ocL1NI4RyoZkRM8VXZy0kVyFaQp5o="
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
        L_0x01c2:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f9872H2     // Catch:{ IllegalStateException -> 0x01e2 }
            M1.r r1 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x01e2 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ IllegalStateException -> 0x01e2 }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ IllegalStateException -> 0x01e2 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ IllegalStateException -> 0x01e2 }
            boolean r7 = r7.booleanValue()     // Catch:{ IllegalStateException -> 0x01e2 }
            if (r7 == 0) goto L_0x01e2
            java.lang.String r7 = "mkxT9wGwpYvc37eJUy/mO8MzFK5vy/fyoqxDYyLTauyqugfjwzRoZnGwCYMOffWM"
            java.lang.String r1 = "yrKApWIiogD/j2z8LlUnSlw79Wsq7FxRW56QjqqoswM="
            java.lang.Class r2 = java.lang.Long.TYPE     // Catch:{ all -> 0x0032 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r2, r2, r2}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
            goto L_0x0205
        L_0x01e2:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f9865G2     // Catch:{ IllegalStateException -> 0x0205 }
            M1.r r1 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x0205 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ IllegalStateException -> 0x0205 }
            java.lang.Object r7 = r1.a(r7)     // Catch:{ IllegalStateException -> 0x0205 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ IllegalStateException -> 0x0205 }
            boolean r7 = r7.booleanValue()     // Catch:{ IllegalStateException -> 0x0205 }
            if (r7 == 0) goto L_0x0205
            java.lang.String r7 = "W0Fet8GxcnKamBNZPK56yKE5tlEUkRkhJrfykhnxCthEGE3dgE5YcOONa3GOhJDD"
            java.lang.String r1 = "RFqgxDe56AlBv7LhYOQj7p8AeiYxusgi8LK0zEO/OSM="
            java.lang.Class<long[]> r2 = long[].class
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Class<android.view.View> r4 = android.view.View.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r3, r4}     // Catch:{ all -> 0x0032 }
            r6.e(r7, r1, r2)     // Catch:{ all -> 0x0032 }
        L_0x0205:
            f11725O = r6     // Catch:{ all -> 0x0032 }
        L_0x0207:
            monitor-exit(r0)     // Catch:{ all -> 0x0032 }
            goto L_0x020b
        L_0x0209:
            monitor-exit(r0)     // Catch:{ all -> 0x0032 }
            throw r6
        L_0x020b:
            com.google.android.gms.internal.ads.h5 r6 = f11725O
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.S4.o(android.content.Context, boolean):com.google.android.gms.internal.ads.h5");
    }

    public static C1235i5 q(C1191h5 h5Var, MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        Method d6 = h5Var.d("HN4+C2dRVVgLApw7a0dbJrH83vlko+Zsas4+4R/mHjPZUxg1LlrxRp2aHTt6rjWT", "fgSlfs1AoVvWmFAI0L4bM8sFhtzKGlVmiCeUjqNNClc=");
        if (d6 == null || motionEvent == null) {
            throw new Exception();
        }
        try {
            return new C1235i5((String) d6.invoke((Object) null, new Object[]{motionEvent, displayMetrics}));
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new Exception(e4);
        }
    }

    public static final void t(List list) {
        ExecutorService executorService;
        if (f11725O != null && (executorService = f11725O.f14369b) != null && !list.isEmpty()) {
            try {
                executorService.invokeAll(list, ((Long) r.f3035d.f3038c.a(H7.f9839C2)).longValue(), TimeUnit.MILLISECONDS);
            } catch (InterruptedException e4) {
                char[] cArr = C1277j5.f14660a;
                StringWriter stringWriter = new StringWriter();
                e4.printStackTrace(new PrintWriter(stringWriter));
                String stringWriter2 = stringWriter.toString();
                Log.d("S4", "class methods got exception: " + stringWriter2);
            }
        }
    }

    public static S4 u(Context context, L1 l12) {
        synchronized (S4.class) {
            try {
                if (!f11727Q) {
                    f11728R = System.currentTimeMillis() / 1000;
                    f11725O = o(context, l12.f18172r);
                    D7 d7 = H7.f10110s3;
                    r rVar = r.f3035d;
                    if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        f11729S = X4.g(context);
                    }
                    ExecutorService executorService = f11725O.f14369b;
                    if (((Boolean) rVar.f3038c.a(H7.f10117t3)).booleanValue() && executorService != null) {
                        f11730T = C1453n5.a(context, executorService);
                    }
                    if (((Boolean) rVar.f3038c.a(H7.f9872H2)).booleanValue()) {
                        U = new C1974z();
                    }
                    if (((Boolean) rVar.f3038c.a(H7.f9903M2)).booleanValue() || ((C1102f4) l12.f18174t).B()) {
                        f11732W = new X4(context, (Executor) executorService);
                    }
                    if (((Boolean) rVar.f3038c.a(H7.I2)).booleanValue() || ((C1102f4) l12.f18174t).A()) {
                        f11731V = new Kq(context, (Executor) executorService, (C1102f4) l12.f18174t, f11732W);
                    }
                    f11727Q = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return new S4(context, l12);
    }

    public final synchronized void a(MotionEvent motionEvent) {
        Long l5;
        try {
            if (this.f11739H) {
                p();
                this.f11739H = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f11733A = 0.0d;
                this.f11734B = (double) motionEvent.getRawX();
                this.f11735C = (double) motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = (double) motionEvent.getRawX();
                double rawY = (double) motionEvent.getRawY();
                double d6 = rawX - this.f11734B;
                double d7 = rawY - this.f11735C;
                this.f11733A += Math.sqrt((d7 * d7) + (d6 * d6));
                this.f11734B = rawX;
                this.f11735C = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.f11736D = motionEvent.getX();
                this.E = motionEvent.getY();
                this.f11737F = motionEvent.getRawX();
                this.f11738G = motionEvent.getRawY();
                this.f11747t++;
            } else if (action2 == 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                this.f11745r = obtain;
                this.f11746s.add(obtain);
                if (this.f11746s.size() > 6) {
                    ((MotionEvent) this.f11746s.remove()).recycle();
                }
                this.f11749v++;
                this.f11751x = j(new Throwable().getStackTrace());
            } else if (action2 == 2) {
                this.f11748u += (long) (motionEvent.getHistorySize() + 1);
                try {
                    C1235i5 n6 = n(motionEvent);
                    Long l6 = n6.I;
                    if (!(l6 == null || n6.f14516L == null)) {
                        this.f11752y = l6.longValue() + n6.f14516L.longValue() + this.f11752y;
                    }
                    if (!(this.f11740J == null || (l5 = n6.f14514J) == null || n6.f14517M == null)) {
                        this.f11753z = l5.longValue() + n6.f14517M.longValue() + this.f11753z;
                    }
                } catch (C0970c5 unused) {
                }
            } else if (action2 == 3) {
                this.f11750w++;
            }
            this.I = true;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void b(View view) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9858F2)).booleanValue()) {
            if (this.f11743M == null) {
                C1191h5 h5Var = f11725O;
                this.f11743M = new C1365l5(h5Var.f14368a, h5Var.f14381o);
            }
            this.f11743M.a(view);
        }
    }

    public final String c(Context context) {
        char[] cArr = C1277j5.f14660a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return r(context, (String) null, 1, (View) null, (Activity) null);
        }
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }

    public final void d(StackTraceElement[] stackTraceElementArr) {
        Sn sn;
        if (((Boolean) r.f3035d.f3038c.a(H7.f9923P2)).booleanValue() && (sn = this.f11741K) != null) {
            sn.f11889s = new ArrayList(Arrays.asList(stackTraceElementArr));
        }
    }

    public final String e(Context context, View view, Activity activity) {
        return r(context, (String) null, 2, view, activity);
    }

    public final String f(Context context) {
        return "19";
    }

    public final String g(Context context, String str, View view) {
        return r(context, str, 3, view, (Activity) null);
    }

    public final String h(Context context, String str, View view, Activity activity) {
        return r(context, str, 3, view, activity);
    }

    public final synchronized void i(int i6, int i7, int i8) {
        synchronized (this) {
            try {
                if (this.f11745r != null) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10155z2)).booleanValue()) {
                        p();
                    } else {
                        this.f11745r.recycle();
                    }
                }
                DisplayMetrics displayMetrics = this.f11740J;
                if (displayMetrics != null) {
                    float f6 = displayMetrics.density;
                    this.f11745r = MotionEvent.obtain(0, (long) i8, 1, ((float) i6) * f6, ((float) i7) * f6, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
                } else {
                    this.f11745r = null;
                }
                this.I = false;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final long j(StackTraceElement[] stackTraceElementArr) {
        Method d6 = f11725O.d("DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b", "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA=");
        if (d6 == null || stackTraceElementArr == null) {
            throw new Exception();
        }
        try {
            return new W4((String) d6.invoke((Object) null, new Object[]{stackTraceElementArr})).f12504G.longValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new Exception(e4);
        }
    }

    public final C1190h4 k(Context context, View view, Activity activity) {
        C1453n5 n5Var = f11730T;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9872H2)).booleanValue()) {
            C1974z zVar = U;
            zVar.f17923h = zVar.f17922g;
            zVar.f17922g = SystemClock.uptimeMillis();
        }
        C1190h4 W6 = C1627r4.W();
        L1 l12 = this.f11742L;
        if (!TextUtils.isEmpty((String) l12.f18173s)) {
            W6.d();
            C1627r4.v0((C1627r4) W6.f17338s, (String) l12.f18173s);
        }
        s(o(context, l12.f18172r), W6, view, activity, true, context);
        return W6;
    }

    public final C1190h4 l(Context context) {
        long j;
        long j5;
        long j6;
        C1453n5 n5Var = f11730T;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        D7 d7 = H7.f9872H2;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            C1974z zVar = U;
            zVar.f17917b = zVar.f17916a;
            zVar.f17916a = SystemClock.uptimeMillis();
        }
        L1 l12 = this.f11742L;
        C1190h4 W6 = C1627r4.W();
        if (!TextUtils.isEmpty((String) l12.f18173s)) {
            W6.d();
            C1627r4.v0((C1627r4) W6.f17338s, (String) l12.f18173s);
        }
        C1191h5 o6 = o(context, l12.f18172r);
        if (o6.f14369b == null) {
            return W6;
        }
        int a6 = o6.a();
        ArrayList arrayList = new ArrayList();
        if (!o6.f14380n) {
            W6.d();
            C1627r4.E((C1627r4) W6.f17338s, 16384);
        } else {
            arrayList.add(new C1585q5(o6, W6, a6, context, (C1102f4) l12.f18174t, f11731V));
            int i6 = a6;
            int i7 = i6;
            arrayList.add(new C1672s5(o6, W6, f11728R, i6));
            arrayList.add(new C1628r5(o6, W6, i7, 2));
            arrayList.add(new C1497o5(o6, W6, i7, context));
            arrayList.add(new C1628r5(o6, W6, i7, 3));
            arrayList.add(new C1541p5(o6, W6, i7, context));
            arrayList.add(new C1628r5(o6, W6, i7, 6));
            arrayList.add(new C1628r5(o6, W6, i7, 8));
            arrayList.add(new C1628r5(o6, W6, i7, 9));
            arrayList.add(new C1628r5(o6, W6, i7, 0));
            arrayList.add(new C1628r5(o6, W6, i7, 1));
            arrayList.add(new C1628r5(o6, W6, i7, 12));
            arrayList.add(new C1628r5(o6, W6, i7, 5));
            arrayList.add(new C1628r5(o6, W6, i7, 11));
            arrayList.add(new C1848w5(o6, W6, i7));
            D7 d72 = H7.f10110s3;
            F7 f7 = rVar.f3038c;
            if (((Boolean) f7.a(d72)).booleanValue()) {
                C1453n5 n5Var2 = f11730T;
                if (n5Var2 != null) {
                    if (n5Var2.f15338d) {
                        j6 = n5Var2.f15336b - n5Var2.f15335a;
                    } else {
                        j6 = -1;
                    }
                    long j7 = n5Var2.f15337c;
                    n5Var2.f15337c = -1;
                    j5 = j6;
                    j = j7;
                } else {
                    j = -1;
                    j5 = -1;
                }
                arrayList.add(new C1804v5(o6, W6, i7, f11729S, j5, j));
            }
            if (((Boolean) f7.a(H7.f10103r3)).booleanValue()) {
                arrayList.add(new C1628r5(o6, W6, i7, 10));
            }
            C1190h4 h4Var = W6;
            int i8 = i7;
            W6 = h4Var;
            int i9 = i8;
            arrayList.add(new C1628r5(o6, "7zfYtAYfU8RyLus3pTVYiDJZ+HZczufrX20ZdBdGVmDih6KBiQM6OEgKKEP314sw", "NM3DZxyt5wBACuHNvWC61IN6UcTfsvsHrZGmwiAWSWg=", h4Var, i8, 76));
            if (((Boolean) f7.a(H7.f10130v3)).booleanValue()) {
                arrayList.add(new C1628r5(o6, W6, i9, 4));
            }
        }
        t(arrayList);
        return W6;
    }

    public final C1190h4 m(Context context, View view, Activity activity) {
        C1453n5 n5Var = f11730T;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9872H2)).booleanValue()) {
            U.b(context, view);
        }
        C1190h4 W6 = C1627r4.W();
        L1 l12 = this.f11742L;
        W6.d();
        C1627r4.v0((C1627r4) W6.f17338s, (String) l12.f18173s);
        s(o(context, l12.f18172r), W6, view, activity, false, context);
        return W6;
    }

    public final C1235i5 n(MotionEvent motionEvent) {
        Method d6 = f11725O.d("y+uLRwaT38j+5Ojt0jNg8CP1INRTonNdKS21hXvuLWzXCPn6BT5lkjoTtfL8eaRY", "jeMb2SkjUriMmOO9zB/cHdgODJP8JUTLeTYJGbZkKtI=");
        if (d6 == null || motionEvent == null) {
            throw new Exception();
        }
        try {
            return new C1235i5((String) d6.invoke((Object) null, new Object[]{motionEvent, this.f11740J}));
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new Exception(e4);
        }
    }

    public final void p() {
        this.f11751x = 0;
        this.f11747t = 0;
        this.f11748u = 0;
        this.f11749v = 0;
        this.f11750w = 0;
        this.f11752y = 0;
        this.f11753z = 0;
        LinkedList linkedList = this.f11746s;
        if (!linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        } else {
            MotionEvent motionEvent = this.f11745r;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.f11745r = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009d A[SYNTHETIC, Splitter:B:48:0x009d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String r(android.content.Context r20, java.lang.String r21, int r22, android.view.View r23, android.app.Activity r24) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            long r6 = java.lang.System.currentTimeMillis()
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9832B2
            M1.r r9 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c
            java.lang.Object r8 = r9.a(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r9 = 0
            if (r8 == 0) goto L_0x0033
            com.google.android.gms.internal.ads.h5 r10 = f11725O
            if (r10 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.h5 r10 = f11725O
            com.google.android.gms.internal.ads.Q4 r10 = r10.f14377k
            goto L_0x002d
        L_0x002c:
            r10 = r9
        L_0x002d:
            java.lang.String r11 = "be"
            r12 = r10
            r17 = r11
            goto L_0x0036
        L_0x0033:
            r12 = r9
            r17 = r12
        L_0x0036:
            r10 = 1
            r11 = 2
            r13 = 3
            if (r3 != r13) goto L_0x004c
            com.google.android.gms.internal.ads.h4 r4 = r1.k(r0, r4, r5)     // Catch:{ Exception -> 0x0049 }
            r1.f11739H = r10     // Catch:{ Exception -> 0x0044 }
            r0 = 1002(0x3ea, float:1.404E-42)
            goto L_0x005b
        L_0x0044:
            r0 = move-exception
            r18 = r0
            r5 = r13
            goto L_0x007a
        L_0x0049:
            r0 = move-exception
            r5 = r13
            goto L_0x0077
        L_0x004c:
            if (r3 != r11) goto L_0x0055
            com.google.android.gms.internal.ads.h4 r4 = r1.m(r0, r4, r5)     // Catch:{ Exception -> 0x0049 }
            r0 = 1008(0x3f0, float:1.413E-42)
            goto L_0x005b
        L_0x0055:
            com.google.android.gms.internal.ads.h4 r4 = r19.l(r20)     // Catch:{ Exception -> 0x0049 }
            r0 = 1000(0x3e8, float:1.401E-42)
        L_0x005b:
            if (r8 == 0) goto L_0x0075
            if (r12 == 0) goto L_0x0075
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0070 }
            long r15 = r14 - r6
            r14 = -1
            r18 = 0
            r5 = r13
            r13 = r0
            r12.a(r13, r14, r15, r17, r18)     // Catch:{ Exception -> 0x006e }
            goto L_0x0097
        L_0x006e:
            r0 = move-exception
            goto L_0x0072
        L_0x0070:
            r0 = move-exception
            r5 = r13
        L_0x0072:
            r18 = r0
            goto L_0x007a
        L_0x0075:
            r5 = r13
            goto L_0x0097
        L_0x0077:
            r18 = r0
            r4 = r9
        L_0x007a:
            if (r8 == 0) goto L_0x0097
            if (r12 == 0) goto L_0x0097
            if (r3 != r5) goto L_0x0084
            r0 = 1003(0x3eb, float:1.406E-42)
        L_0x0082:
            r13 = r0
            goto L_0x008d
        L_0x0084:
            if (r3 != r11) goto L_0x0089
            r0 = 1009(0x3f1, float:1.414E-42)
            goto L_0x0082
        L_0x0089:
            r0 = 1001(0x3e9, float:1.403E-42)
            r13 = r0
            r3 = r10
        L_0x008d:
            long r14 = java.lang.System.currentTimeMillis()
            long r15 = r14 - r6
            r14 = -1
            r12.a(r13, r14, r15, r17, r18)
        L_0x0097:
            long r6 = java.lang.System.currentTimeMillis()
            if (r4 == 0) goto L_0x010e
            com.google.android.gms.internal.ads.yB r0 = r4.b()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.r4 r0 = (com.google.android.gms.internal.ads.C1627r4) r0     // Catch:{ Exception -> 0x010a }
            int r0 = r0.a(r9)     // Catch:{ Exception -> 0x010a }
            if (r0 != 0) goto L_0x00aa
            goto L_0x010e
        L_0x00aa:
            com.google.android.gms.internal.ads.yB r0 = r4.b()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.r4 r0 = (com.google.android.gms.internal.ads.C1627r4) r0     // Catch:{ Exception -> 0x010a }
            boolean r4 = com.google.android.gms.internal.ads.G4.f9715a     // Catch:{ Exception -> 0x010a }
            byte[] r0 = r0.d()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.A4 r0 = com.google.android.gms.internal.ads.G4.a(r2, r0)     // Catch:{ Exception -> 0x010a }
            if (r0 != 0) goto L_0x00db
            com.google.android.gms.internal.ads.h4 r0 = com.google.android.gms.internal.ads.C1627r4.W()     // Catch:{ Exception -> 0x010a }
            r0.d()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.yB r4 = r0.f17338s     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.r4 r4 = (com.google.android.gms.internal.ads.C1627r4) r4     // Catch:{ Exception -> 0x010a }
            r13 = 4096(0x1000, double:2.0237E-320)
            com.google.android.gms.internal.ads.C1627r4.E(r4, r13)     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.yB r0 = r0.b()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.r4 r0 = (com.google.android.gms.internal.ads.C1627r4) r0     // Catch:{ Exception -> 0x010a }
            byte[] r0 = r0.d()     // Catch:{ Exception -> 0x010a }
            byte[] r0 = com.google.android.gms.internal.ads.G4.d(r0, r2, r10)     // Catch:{ Exception -> 0x010a }
            goto L_0x00e5
        L_0x00db:
            com.google.android.gms.internal.ads.yB r0 = r0.b()     // Catch:{ Exception -> 0x010a }
            com.google.android.gms.internal.ads.B4 r0 = (com.google.android.gms.internal.ads.B4) r0     // Catch:{ Exception -> 0x010a }
            byte[] r0 = r0.d()     // Catch:{ Exception -> 0x010a }
        L_0x00e5:
            r2 = 11
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r2)     // Catch:{ Exception -> 0x010a }
            if (r8 == 0) goto L_0x0135
            if (r12 == 0) goto L_0x0135
            if (r3 != r5) goto L_0x00f5
            r2 = 1006(0x3ee, float:1.41E-42)
        L_0x00f3:
            r13 = r2
            goto L_0x00fd
        L_0x00f5:
            if (r3 != r11) goto L_0x00fa
            r2 = 1010(0x3f2, float:1.415E-42)
            goto L_0x00f3
        L_0x00fa:
            r2 = 1004(0x3ec, float:1.407E-42)
            goto L_0x00f3
        L_0x00fd:
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x010a }
            long r15 = r9 - r6
            r14 = -1
            r18 = 0
            r12.a(r13, r14, r15, r17, r18)     // Catch:{ Exception -> 0x010a }
            goto L_0x0135
        L_0x010a:
            r0 = move-exception
            r18 = r0
            goto L_0x0114
        L_0x010e:
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0)     // Catch:{ Exception -> 0x010a }
            goto L_0x0135
        L_0x0114:
            r0 = 7
            java.lang.String r0 = java.lang.Integer.toString(r0)
            if (r8 == 0) goto L_0x0135
            if (r12 == 0) goto L_0x0135
            if (r3 != r5) goto L_0x0123
            r2 = 1007(0x3ef, float:1.411E-42)
        L_0x0121:
            r13 = r2
            goto L_0x012b
        L_0x0123:
            if (r3 != r11) goto L_0x0128
            r2 = 1011(0x3f3, float:1.417E-42)
            goto L_0x0121
        L_0x0128:
            r2 = 1005(0x3ed, float:1.408E-42)
            goto L_0x0121
        L_0x012b:
            long r2 = java.lang.System.currentTimeMillis()
            long r15 = r2 - r6
            r14 = -1
            r12.a(r13, r14, r15, r17, r18)
        L_0x0135:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.S4.r(android.content.Context, java.lang.String, int, android.view.View, android.app.Activity):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(25:24|25|(3:27|(1:32)(1:31)|(2:34|(4:38|(1:40)|41|(1:43))))|44|45|(1:47)|48|(1:50)|51|(14:53|(1:55)|56|(1:58)|59|(3:61|(1:63)(1:64)|65)|66|(5:68|(1:73)(1:72)|(1:75)(1:76)|(1:78)(1:79)|80)|81|(1:83)|84|(1:86)|87|(3:89|(1:91)(1:92)|93))|94|95|(1:97)|98|(1:100)|101|(1:103)|104|(1:106)|107|(1:109)|110|111|(3:113|(2:115|116)|169)|117) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:118|119|120) */
    /* JADX WARNING: Can't wrap try/catch for region: R(9:146|147|148|(1:150)|151|152|(1:154)|155|(1:158)) */
    /* JADX WARNING: Code restructure failed: missing block: B:119:?, code lost:
        r4.d();
        com.google.android.gms.internal.ads.C1627r4.p0((com.google.android.gms.internal.ads.C1627r4) r4.f17338s);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:118:0x0335 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x04be */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0092 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:94:0x0276 */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x029c A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02ac A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x02bc A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02cc A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02e0 A[Catch:{ c5 -> 0x0335 }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x04d0  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x04ec  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009f A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0172 A[Catch:{ c5 -> 0x0276 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0184 A[Catch:{ c5 -> 0x0276 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01a6 A[Catch:{ c5 -> 0x0276 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x027c A[Catch:{ all -> 0x0043 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(com.google.android.gms.internal.ads.C1191h5 r17, com.google.android.gms.internal.ads.C1190h4 r18, android.view.View r19, android.app.Activity r20, boolean r21, android.content.Context r22) {
        /*
            r16 = this;
            r1 = r16
            r3 = r17
            r4 = r18
            r11 = 0
            r12 = 1
            boolean r2 = r3.f14380n
            if (r2 != 0) goto L_0x0027
            r4.d()
            com.google.android.gms.internal.ads.yB r0 = r4.f17338s
            com.google.android.gms.internal.ads.r4 r0 = (com.google.android.gms.internal.ads.C1627r4) r0
            r5 = 16384(0x4000, double:8.0948E-320)
            com.google.android.gms.internal.ads.C1627r4.E(r0, r5)
            com.google.android.gms.internal.ads.E4 r0 = new com.google.android.gms.internal.ads.E4
            r0.<init>(r12, r3, r4)
            java.util.concurrent.Callable[] r2 = new java.util.concurrent.Callable[r12]
            r2[r11] = r0
            java.util.List r0 = java.util.Arrays.asList(r2)
            goto L_0x04f7
        L_0x0027:
            monitor-enter(r16)
            android.view.MotionEvent r2 = r1.f11745r     // Catch:{ c5 -> 0x0092 }
            android.util.DisplayMetrics r5 = r1.f11740J     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.i5 r2 = q(r3, r2, r5)     // Catch:{ c5 -> 0x0092 }
            java.lang.Long r5 = r2.f14511F     // Catch:{ c5 -> 0x0092 }
            if (r5 == 0) goto L_0x0046
            long r5 = r5.longValue()     // Catch:{ c5 -> 0x0092 }
            r4.d()     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.yB r7 = r4.f17338s     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.r4 r7 = (com.google.android.gms.internal.ads.C1627r4) r7     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.C1627r4.O(r7, r5)     // Catch:{ c5 -> 0x0092 }
            goto L_0x0046
        L_0x0043:
            r0 = move-exception
            goto L_0x04fb
        L_0x0046:
            java.lang.Long r5 = r2.f14512G     // Catch:{ c5 -> 0x0092 }
            if (r5 == 0) goto L_0x0058
            long r5 = r5.longValue()     // Catch:{ c5 -> 0x0092 }
            r4.d()     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.yB r7 = r4.f17338s     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.r4 r7 = (com.google.android.gms.internal.ads.C1627r4) r7     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.C1627r4.P(r7, r5)     // Catch:{ c5 -> 0x0092 }
        L_0x0058:
            java.lang.Long r5 = r2.f14513H     // Catch:{ c5 -> 0x0092 }
            if (r5 == 0) goto L_0x006a
            long r5 = r5.longValue()     // Catch:{ c5 -> 0x0092 }
            r4.d()     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.yB r7 = r4.f17338s     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.r4 r7 = (com.google.android.gms.internal.ads.C1627r4) r7     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.C1627r4.M(r7, r5)     // Catch:{ c5 -> 0x0092 }
        L_0x006a:
            boolean r5 = r1.I     // Catch:{ c5 -> 0x0092 }
            if (r5 == 0) goto L_0x0092
            java.lang.Long r5 = r2.I     // Catch:{ c5 -> 0x0092 }
            if (r5 == 0) goto L_0x0080
            long r5 = r5.longValue()     // Catch:{ c5 -> 0x0092 }
            r4.d()     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.yB r7 = r4.f17338s     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.r4 r7 = (com.google.android.gms.internal.ads.C1627r4) r7     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.C1627r4.L(r7, r5)     // Catch:{ c5 -> 0x0092 }
        L_0x0080:
            java.lang.Long r2 = r2.f14514J     // Catch:{ c5 -> 0x0092 }
            if (r2 == 0) goto L_0x0092
            long r5 = r2.longValue()     // Catch:{ c5 -> 0x0092 }
            r4.d()     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ c5 -> 0x0092 }
            com.google.android.gms.internal.ads.C1627r4.I(r2, r5)     // Catch:{ c5 -> 0x0092 }
        L_0x0092:
            com.google.android.gms.internal.ads.n4 r2 = com.google.android.gms.internal.ads.C1496o4.w()     // Catch:{ all -> 0x0043 }
            long r5 = r1.f11747t     // Catch:{ all -> 0x0043 }
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r6 = 0
            if (r5 <= 0) goto L_0x0168
            android.util.DisplayMetrics r5 = r1.f11740J     // Catch:{ all -> 0x0043 }
            char[] r9 = com.google.android.gms.internal.ads.C1277j5.f14660a     // Catch:{ all -> 0x0043 }
            if (r5 == 0) goto L_0x00ad
            float r9 = r5.density     // Catch:{ all -> 0x0043 }
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 == 0) goto L_0x00ad
            r9 = r12
            goto L_0x00ae
        L_0x00ad:
            r9 = r11
        L_0x00ae:
            if (r9 == 0) goto L_0x0168
            double r9 = r1.f11733A     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r9, r5)     // Catch:{ all -> 0x0043 }
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.A(r5, r9)     // Catch:{ all -> 0x0043 }
            float r5 = r1.f11737F     // Catch:{ all -> 0x0043 }
            float r9 = r1.f11736D     // Catch:{ all -> 0x0043 }
            float r5 = r5 - r9
            android.util.DisplayMetrics r9 = r1.f11740J     // Catch:{ all -> 0x0043 }
            double r13 = (double) r5     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r13, r9)     // Catch:{ all -> 0x0043 }
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.N(r5, r9)     // Catch:{ all -> 0x0043 }
            float r5 = r1.f11738G     // Catch:{ all -> 0x0043 }
            float r9 = r1.E     // Catch:{ all -> 0x0043 }
            float r5 = r5 - r9
            android.util.DisplayMetrics r9 = r1.f11740J     // Catch:{ all -> 0x0043 }
            double r13 = (double) r5     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r13, r9)     // Catch:{ all -> 0x0043 }
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.O(r5, r9)     // Catch:{ all -> 0x0043 }
            float r5 = r1.f11736D     // Catch:{ all -> 0x0043 }
            double r9 = (double) r5     // Catch:{ all -> 0x0043 }
            android.util.DisplayMetrics r5 = r1.f11740J     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r9, r5)     // Catch:{ all -> 0x0043 }
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.G(r5, r9)     // Catch:{ all -> 0x0043 }
            float r5 = r1.E     // Catch:{ all -> 0x0043 }
            double r9 = (double) r5     // Catch:{ all -> 0x0043 }
            android.util.DisplayMetrics r5 = r1.f11740J     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r9, r5)     // Catch:{ all -> 0x0043 }
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.I(r5, r9)     // Catch:{ all -> 0x0043 }
            boolean r5 = r1.I     // Catch:{ all -> 0x0043 }
            if (r5 == 0) goto L_0x0168
            android.view.MotionEvent r5 = r1.f11745r     // Catch:{ all -> 0x0043 }
            if (r5 == 0) goto L_0x0168
            float r9 = r1.f11736D     // Catch:{ all -> 0x0043 }
            float r10 = r1.f11737F     // Catch:{ all -> 0x0043 }
            float r9 = r9 - r10
            float r5 = r5.getRawX()     // Catch:{ all -> 0x0043 }
            float r9 = r9 + r5
            android.view.MotionEvent r5 = r1.f11745r     // Catch:{ all -> 0x0043 }
            float r5 = r5.getX()     // Catch:{ all -> 0x0043 }
            float r9 = r9 - r5
            android.util.DisplayMetrics r5 = r1.f11740J     // Catch:{ all -> 0x0043 }
            double r9 = (double) r9     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r9, r5)     // Catch:{ all -> 0x0043 }
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0140
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.L(r5, r9)     // Catch:{ all -> 0x0043 }
        L_0x0140:
            float r5 = r1.E     // Catch:{ all -> 0x0043 }
            float r9 = r1.f11738G     // Catch:{ all -> 0x0043 }
            float r5 = r5 - r9
            android.view.MotionEvent r9 = r1.f11745r     // Catch:{ all -> 0x0043 }
            float r9 = r9.getRawY()     // Catch:{ all -> 0x0043 }
            float r5 = r5 + r9
            android.view.MotionEvent r9 = r1.f11745r     // Catch:{ all -> 0x0043 }
            float r9 = r9.getY()     // Catch:{ all -> 0x0043 }
            float r5 = r5 - r9
            android.util.DisplayMetrics r9 = r1.f11740J     // Catch:{ all -> 0x0043 }
            double r13 = (double) r5     // Catch:{ all -> 0x0043 }
            long r9 = com.google.android.gms.internal.ads.C1277j5.a(r13, r9)     // Catch:{ all -> 0x0043 }
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0168
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r5 = (com.google.android.gms.internal.ads.C1496o4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.M(r5, r9)     // Catch:{ all -> 0x0043 }
        L_0x0168:
            android.view.MotionEvent r5 = r1.f11745r     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.i5 r5 = r1.n(r5)     // Catch:{ c5 -> 0x0276 }
            java.lang.Long r9 = r5.f14511F     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x0180
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r13 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r13 = (com.google.android.gms.internal.ads.C1496o4) r13     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.H(r13, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x0180:
            java.lang.Long r9 = r5.f14512G     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x0192
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r13 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r13 = (com.google.android.gms.internal.ads.C1496o4) r13     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.J(r13, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x0192:
            java.lang.Long r9 = r5.f14513H     // Catch:{ c5 -> 0x0276 }
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r13 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r13 = (com.google.android.gms.internal.ads.C1496o4) r13     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.F(r13, r9)     // Catch:{ c5 -> 0x0276 }
            boolean r9 = r1.I     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x0276
            java.lang.Long r9 = r5.f14514J     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x01b8
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r13 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r13 = (com.google.android.gms.internal.ads.C1496o4) r13     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.D(r13, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x01b8:
            java.lang.Long r9 = r5.I     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x01ca
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r13 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r13 = (com.google.android.gms.internal.ads.C1496o4) r13     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.E(r13, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x01ca:
            java.lang.Long r9 = r5.f14515K     // Catch:{ c5 -> 0x0276 }
            if (r9 == 0) goto L_0x01e3
            long r9 = r9.longValue()     // Catch:{ c5 -> 0x0276 }
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x01d8
            r9 = 2
            goto L_0x01d9
        L_0x01d8:
            r9 = r12
        L_0x01d9:
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r10 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r10 = (com.google.android.gms.internal.ads.C1496o4) r10     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.Q(r10, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x01e3:
            long r9 = r1.f11748u     // Catch:{ c5 -> 0x0276 }
            int r13 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r13 <= 0) goto L_0x0239
            android.util.DisplayMetrics r13 = r1.f11740J     // Catch:{ c5 -> 0x0276 }
            char[] r14 = com.google.android.gms.internal.ads.C1277j5.f14660a     // Catch:{ c5 -> 0x0276 }
            if (r13 == 0) goto L_0x01f7
            float r13 = r13.density     // Catch:{ c5 -> 0x0276 }
            int r6 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x01f7
            r6 = r12
            goto L_0x01f8
        L_0x01f7:
            r6 = r11
        L_0x01f8:
            if (r6 == 0) goto L_0x0208
            long r13 = r1.f11753z     // Catch:{ c5 -> 0x0276 }
            double r13 = (double) r13     // Catch:{ c5 -> 0x0276 }
            double r9 = (double) r9     // Catch:{ c5 -> 0x0276 }
            double r13 = r13 / r9
            long r9 = java.lang.Math.round(r13)     // Catch:{ c5 -> 0x0276 }
            java.lang.Long r6 = java.lang.Long.valueOf(r9)     // Catch:{ c5 -> 0x0276 }
            goto L_0x0209
        L_0x0208:
            r6 = 0
        L_0x0209:
            if (r6 == 0) goto L_0x021a
            long r9 = r6.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.y(r6, r9)     // Catch:{ c5 -> 0x0276 }
            goto L_0x0224
        L_0x021a:
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.x(r6)     // Catch:{ c5 -> 0x0276 }
        L_0x0224:
            long r9 = r1.f11752y     // Catch:{ c5 -> 0x0276 }
            double r9 = (double) r9     // Catch:{ c5 -> 0x0276 }
            long r13 = r1.f11748u     // Catch:{ c5 -> 0x0276 }
            double r13 = (double) r13     // Catch:{ c5 -> 0x0276 }
            double r9 = r9 / r13
            long r9 = java.lang.Math.round(r9)     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.z(r6, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x0239:
            java.lang.Long r6 = r5.f14518N     // Catch:{ c5 -> 0x0276 }
            if (r6 == 0) goto L_0x024b
            long r9 = r6.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.B(r6, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x024b:
            java.lang.Long r6 = r5.f14519O     // Catch:{ c5 -> 0x0276 }
            if (r6 == 0) goto L_0x025d
            long r9 = r6.longValue()     // Catch:{ c5 -> 0x0276 }
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.K(r6, r9)     // Catch:{ c5 -> 0x0276 }
        L_0x025d:
            java.lang.Long r5 = r5.f14520P     // Catch:{ c5 -> 0x0276 }
            if (r5 == 0) goto L_0x0276
            long r5 = r5.longValue()     // Catch:{ c5 -> 0x0276 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x026b
            r5 = 2
            goto L_0x026c
        L_0x026b:
            r5 = r12
        L_0x026c:
            r2.d()     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.yB r6 = r2.f17338s     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0276 }
            com.google.android.gms.internal.ads.C1496o4.P(r6, r5)     // Catch:{ c5 -> 0x0276 }
        L_0x0276:
            long r5 = r1.f11751x     // Catch:{ all -> 0x0043 }
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x0286
            r2.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r9 = r2.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r9 = (com.google.android.gms.internal.ads.C1496o4) r9     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1496o4.C(r9, r5)     // Catch:{ all -> 0x0043 }
        L_0x0286:
            com.google.android.gms.internal.ads.yB r2 = r2.b()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.o4 r2 = (com.google.android.gms.internal.ads.C1496o4) r2     // Catch:{ all -> 0x0043 }
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r5 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r5 = (com.google.android.gms.internal.ads.C1627r4) r5     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.S(r5, r2)     // Catch:{ all -> 0x0043 }
            long r5 = r1.f11747t     // Catch:{ all -> 0x0043 }
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x02a6
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.J(r2, r5)     // Catch:{ all -> 0x0043 }
        L_0x02a6:
            long r5 = r1.f11748u     // Catch:{ all -> 0x0043 }
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x02b6
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.K(r2, r5)     // Catch:{ all -> 0x0043 }
        L_0x02b6:
            long r5 = r1.f11749v     // Catch:{ all -> 0x0043 }
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x02c6
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.N(r2, r5)     // Catch:{ all -> 0x0043 }
        L_0x02c6:
            long r5 = r1.f11750w     // Catch:{ all -> 0x0043 }
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x02d6
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.H(r2, r5)     // Catch:{ all -> 0x0043 }
        L_0x02d6:
            java.util.LinkedList r2 = r1.f11746s     // Catch:{ c5 -> 0x0335 }
            int r2 = r2.size()     // Catch:{ c5 -> 0x0335 }
            int r2 = r2 + -1
            if (r2 <= 0) goto L_0x0333
            r4.d()     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.yB r5 = r4.f17338s     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.r4 r5 = (com.google.android.gms.internal.ads.C1627r4) r5     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.C1627r4.p0(r5)     // Catch:{ c5 -> 0x0335 }
            r5 = r11
        L_0x02eb:
            if (r5 >= r2) goto L_0x0333
            com.google.android.gms.internal.ads.h5 r6 = f11725O     // Catch:{ c5 -> 0x0335 }
            java.util.LinkedList r7 = r1.f11746s     // Catch:{ c5 -> 0x0335 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ c5 -> 0x0335 }
            android.view.MotionEvent r7 = (android.view.MotionEvent) r7     // Catch:{ c5 -> 0x0335 }
            android.util.DisplayMetrics r8 = r1.f11740J     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.i5 r6 = q(r6, r7, r8)     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.n4 r7 = com.google.android.gms.internal.ads.C1496o4.w()     // Catch:{ c5 -> 0x0335 }
            java.lang.Long r8 = r6.f14511F     // Catch:{ c5 -> 0x0335 }
            long r8 = r8.longValue()     // Catch:{ c5 -> 0x0335 }
            r7.d()     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.yB r10 = r7.f17338s     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.o4 r10 = (com.google.android.gms.internal.ads.C1496o4) r10     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.C1496o4.H(r10, r8)     // Catch:{ c5 -> 0x0335 }
            java.lang.Long r6 = r6.f14512G     // Catch:{ c5 -> 0x0335 }
            long r8 = r6.longValue()     // Catch:{ c5 -> 0x0335 }
            r7.d()     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.yB r6 = r7.f17338s     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.C1496o4.J(r6, r8)     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.yB r6 = r7.b()     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.o4 r6 = (com.google.android.gms.internal.ads.C1496o4) r6     // Catch:{ c5 -> 0x0335 }
            r4.d()     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.yB r7 = r4.f17338s     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.r4 r7 = (com.google.android.gms.internal.ads.C1627r4) r7     // Catch:{ c5 -> 0x0335 }
            com.google.android.gms.internal.ads.C1627r4.o0(r7, r6)     // Catch:{ c5 -> 0x0335 }
            int r5 = r5 + r12
            goto L_0x02eb
        L_0x0333:
            monitor-exit(r16)
            goto L_0x0340
        L_0x0335:
            r4.d()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.yB r2 = r4.f17338s     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.r4 r2 = (com.google.android.gms.internal.ads.C1627r4) r2     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.C1627r4.p0(r2)     // Catch:{ all -> 0x0043 }
            monitor-exit(r16)
        L_0x0340:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.concurrent.ExecutorService r2 = r3.f14369b
            if (r2 != 0) goto L_0x034b
            goto L_0x04f6
        L_0x034b:
            int r5 = r3.a()
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9916O2
            M1.r r14 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r14.f3038c
            java.lang.Object r2 = r6.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x03be
            com.google.android.gms.internal.measurement.L1 r2 = r1.f11742L
            com.google.android.gms.internal.ads.q5 r6 = new com.google.android.gms.internal.ads.q5
            java.lang.Object r2 = r2.f18174t
            r7 = r2
            com.google.android.gms.internal.ads.f4 r7 = (com.google.android.gms.internal.ads.C1102f4) r7
            com.google.android.gms.internal.ads.Kq r8 = f11731V
            r2 = r6
            r6 = r22
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r15 = r6
            r13.add(r2)
            com.google.android.gms.internal.ads.p5 r2 = new com.google.android.gms.internal.ads.p5
            r2.<init>(r3, r4, r5, r15)
            r13.add(r2)
            com.google.android.gms.internal.ads.o5 r2 = new com.google.android.gms.internal.ads.o5
            r2.<init>(r3, r4, r5, r15)
            r13.add(r2)
            com.google.android.gms.internal.ads.r5 r2 = new com.google.android.gms.internal.ads.r5
            r6 = 3
            r2.<init>(r3, r4, r5, r6)
            r13.add(r2)
            com.google.android.gms.internal.ads.n5 r2 = f11730T
            r6 = -1
            if (r2 == 0) goto L_0x03a7
            boolean r8 = r2.f15338d
            if (r8 == 0) goto L_0x039f
            long r8 = r2.f15336b
            long r0 = r2.f15335a
            long r8 = r8 - r0
            goto L_0x03a0
        L_0x039f:
            r8 = r6
        L_0x03a0:
            long r0 = r2.f15337c
            r2.f15337c = r6
            r7 = r8
            r9 = r0
            goto L_0x03a9
        L_0x03a7:
            r9 = r6
            r7 = r9
        L_0x03a9:
            com.google.android.gms.internal.ads.v5 r2 = new com.google.android.gms.internal.ads.v5
            com.google.android.gms.internal.ads.X4 r6 = f11729S
            r2.<init>(r3, r4, r5, r6, r7, r9)
            r13.add(r2)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 10
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            goto L_0x03c0
        L_0x03be:
            r15 = r22
        L_0x03c0:
            com.google.android.gms.internal.ads.E4 r0 = new com.google.android.gms.internal.ads.E4
            r0.<init>(r12, r3, r4)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 2
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.s5 r2 = new com.google.android.gms.internal.ads.s5
            r7 = r5
            long r5 = f11728R
            r2.<init>(r3, r4, r5, r7)
            r5 = r7
            r13.add(r2)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r0.<init>(r3, r4, r5, r11)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 8
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 9
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r0.<init>(r3, r4, r5, r12)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 6
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 12
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 5
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 11
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.t5 r0 = new com.google.android.gms.internal.ads.t5
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            java.lang.StackTraceElement[] r1 = r1.getStackTrace()
            r0.<init>((com.google.android.gms.internal.ads.C1191h5) r3, (com.google.android.gms.internal.ads.C1190h4) r4, (int) r5, (java.lang.StackTraceElement[]) r1)
            r13.add(r0)
            com.google.android.gms.internal.ads.t5 r0 = new com.google.android.gms.internal.ads.t5
            r6 = r19
            r0.<init>((com.google.android.gms.internal.ads.C1191h5) r3, (com.google.android.gms.internal.ads.C1190h4) r4, (int) r5, (android.view.View) r6)
            r13.add(r0)
            com.google.android.gms.internal.ads.w5 r0 = new com.google.android.gms.internal.ads.w5
            r0.<init>(r3, r4, r5)
            r13.add(r0)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9846D2
            com.google.android.gms.internal.ads.F7 r1 = r14.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0464
            com.google.android.gms.internal.ads.o5 r2 = new com.google.android.gms.internal.ads.o5
            r7 = r20
            r2.<init>(r3, r4, r5, r6, r7)
            r13.add(r2)
        L_0x0464:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10130v3
            com.google.android.gms.internal.ads.F7 r1 = r14.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x047d
            com.google.android.gms.internal.ads.r5 r0 = new com.google.android.gms.internal.ads.r5
            r1 = 4
            r0.<init>(r3, r4, r5, r1)
            r13.add(r0)
        L_0x047d:
            if (r21 == 0) goto L_0x049f
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9858F2
            com.google.android.gms.internal.ads.F7 r1 = r14.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x049c
            com.google.android.gms.internal.ads.x5 r0 = new com.google.android.gms.internal.ads.x5
            r1 = r16
            com.google.android.gms.internal.ads.l5 r2 = r1.f11743M
            r0.<init>(r3, r4, r5, r2)
            r13.add(r0)
            goto L_0x04f6
        L_0x049c:
            r1 = r16
            goto L_0x04f6
        L_0x049f:
            r1 = r16
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9865G2     // Catch:{ IllegalStateException -> 0x04be }
            com.google.android.gms.internal.ads.F7 r2 = r14.f3038c     // Catch:{ IllegalStateException -> 0x04be }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ IllegalStateException -> 0x04be }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ IllegalStateException -> 0x04be }
            boolean r0 = r0.booleanValue()     // Catch:{ IllegalStateException -> 0x04be }
            if (r0 == 0) goto L_0x04be
            java.util.HashMap r6 = r1.f11744N
            com.google.android.gms.internal.ads.u5 r2 = new com.google.android.gms.internal.ads.u5
            r7 = r19
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r13.add(r2)
        L_0x04be:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9872H2     // Catch:{ IllegalStateException -> 0x04da }
            M1.r r2 = M1.r.f3035d     // Catch:{ IllegalStateException -> 0x04da }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ IllegalStateException -> 0x04da }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ IllegalStateException -> 0x04da }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ IllegalStateException -> 0x04da }
            boolean r0 = r0.booleanValue()     // Catch:{ IllegalStateException -> 0x04da }
            if (r0 == 0) goto L_0x04da
            com.google.android.gms.internal.ads.t5 r0 = new com.google.android.gms.internal.ads.t5
            com.google.android.gms.internal.ads.z r2 = U
            r0.<init>((com.google.android.gms.internal.ads.C1191h5) r3, (com.google.android.gms.internal.ads.C1190h4) r4, (int) r5, (com.google.android.gms.internal.ads.C1974z) r2)
            r13.add(r0)
        L_0x04da:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9923P2
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x04f6
            com.google.android.gms.internal.ads.t5 r0 = new com.google.android.gms.internal.ads.t5
            com.google.android.gms.internal.ads.Sn r2 = r1.f11741K
            r0.<init>((com.google.android.gms.internal.ads.C1191h5) r3, (com.google.android.gms.internal.ads.C1190h4) r4, (int) r5, (com.google.android.gms.internal.ads.Sn) r2)
            r13.add(r0)
        L_0x04f6:
            r0 = r13
        L_0x04f7:
            t(r0)
            return
        L_0x04fb:
            monitor-exit(r16)     // Catch:{ all -> 0x0043 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.S4.s(com.google.android.gms.internal.ads.h5, com.google.android.gms.internal.ads.h4, android.view.View, android.app.Activity, boolean, android.content.Context):void");
    }
}

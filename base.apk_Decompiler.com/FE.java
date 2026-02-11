package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;

public final class FE implements C1857wE {

    /* renamed from: A  reason: collision with root package name */
    public String f9589A;

    /* renamed from: B  reason: collision with root package name */
    public PlaybackMetrics.Builder f9590B;

    /* renamed from: C  reason: collision with root package name */
    public int f9591C = 0;

    /* renamed from: D  reason: collision with root package name */
    public int f9592D = 0;
    public DD E;

    /* renamed from: F  reason: collision with root package name */
    public Xr f9593F;

    /* renamed from: G  reason: collision with root package name */
    public Xr f9594G;

    /* renamed from: H  reason: collision with root package name */
    public Xr f9595H;
    public WG I;

    /* renamed from: J  reason: collision with root package name */
    public WG f9596J;

    /* renamed from: K  reason: collision with root package name */
    public WG f9597K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f9598L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f9599M;

    /* renamed from: N  reason: collision with root package name */
    public int f9600N;

    /* renamed from: O  reason: collision with root package name */
    public int f9601O;

    /* renamed from: P  reason: collision with root package name */
    public int f9602P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f9603Q;

    /* renamed from: r  reason: collision with root package name */
    public final Context f9604r;

    /* renamed from: s  reason: collision with root package name */
    public final Executor f9605s = Ih.g();

    /* renamed from: t  reason: collision with root package name */
    public final CE f9606t;

    /* renamed from: u  reason: collision with root package name */
    public final PlaybackSession f9607u;

    /* renamed from: v  reason: collision with root package name */
    public final long f9608v = SystemClock.elapsedRealtime();

    /* renamed from: w  reason: collision with root package name */
    public final C1115fa f9609w = new C1115fa();

    /* renamed from: x  reason: collision with root package name */
    public final Q9 f9610x = new Q9();

    /* renamed from: y  reason: collision with root package name */
    public final HashMap f9611y = new HashMap();

    /* renamed from: z  reason: collision with root package name */
    public final HashMap f9612z = new HashMap();

    public FE(Context context, PlaybackSession playbackSession) {
        this.f9604r = context.getApplicationContext();
        this.f9607u = playbackSession;
        CE ce = new CE();
        this.f9606t = ce;
        ce.f9105d = this;
    }

    public final void a(C1207he heVar) {
        Xr xr = this.f9593F;
        if (xr != null) {
            WG wg = (WG) xr.f12763r;
            if (wg.f12561u == -1) {
                C1947yG yGVar = new C1947yG(wg);
                yGVar.f17748s = heVar.f14410a;
                yGVar.f17749t = heVar.f14411b;
                this.f9593F = new Xr((Object) new WG(yGVar), (Object) (String) xr.f12764s);
            }
        }
    }

    public final void b(DD dd) {
        this.E = dd;
    }

    public final void d(C1813vE vEVar, int i6, long j) {
        long j5;
        WF wf = vEVar.f17192d;
        if (wf != null) {
            String a6 = this.f9606t.a(vEVar.f17190b, wf);
            HashMap hashMap = this.f9612z;
            Long l5 = (Long) hashMap.get(a6);
            HashMap hashMap2 = this.f9611y;
            Long l6 = (Long) hashMap2.get(a6);
            long j6 = 0;
            if (l5 == null) {
                j5 = 0;
            } else {
                j5 = l5.longValue();
            }
            hashMap.put(a6, Long.valueOf(j5 + j));
            if (l6 != null) {
                j6 = l6.longValue();
            }
            hashMap2.put(a6, Long.valueOf(j6 + ((long) i6)));
        }
    }

    public final void e(C1597qa qaVar, WF wf) {
        int i6;
        PlaybackMetrics.Builder builder = this.f9590B;
        if (wf != null) {
            int a6 = qaVar.a(wf.f12527a);
            char c2 = 65535;
            if (a6 != -1) {
                Q9 q9 = this.f9610x;
                int i7 = 0;
                qaVar.d(a6, q9, false);
                int i8 = q9.f11488c;
                C1115fa faVar = this.f9609w;
                qaVar.e(i8, faVar, 0);
                X1 x12 = faVar.f14143b.f8944b;
                int i9 = 2;
                if (x12 != null) {
                    int i10 = So.f11890a;
                    Uri uri = x12.f12664a;
                    String scheme = uri.getScheme();
                    if (scheme == null || !J7.L(scheme, "rtsp")) {
                        String lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment != null) {
                            int lastIndexOf = lastPathSegment.lastIndexOf(46);
                            if (lastIndexOf >= 0) {
                                String l5 = J7.l(lastPathSegment.substring(lastIndexOf + 1));
                                switch (l5.hashCode()) {
                                    case 104579:
                                        if (l5.equals("ism")) {
                                            c2 = 2;
                                            break;
                                        }
                                        break;
                                    case 108321:
                                        if (l5.equals("mpd")) {
                                            c2 = 0;
                                            break;
                                        }
                                        break;
                                    case 3242057:
                                        if (l5.equals("isml")) {
                                            c2 = 3;
                                            break;
                                        }
                                        break;
                                    case 3299913:
                                        if (l5.equals("m3u8")) {
                                            c2 = 1;
                                            break;
                                        }
                                        break;
                                }
                                if (c2 == 0) {
                                    i6 = 0;
                                } else if (c2 == 1) {
                                    i6 = 2;
                                } else if (c2 == 2 || c2 == 3) {
                                    i6 = 1;
                                } else {
                                    i6 = 4;
                                }
                                if (i6 != 4) {
                                    i7 = i6;
                                }
                            }
                            String path = uri.getPath();
                            path.getClass();
                            Matcher matcher = So.f11893d.matcher(path);
                            if (matcher.matches()) {
                                String group = matcher.group(2);
                                if (group != null) {
                                    if (!group.contains("format=mpd-time-csf")) {
                                        if (group.contains("format=m3u8-aapl")) {
                                            i7 = 2;
                                        }
                                    }
                                }
                                i7 = 1;
                            }
                        }
                        i7 = 4;
                    } else {
                        i7 = 3;
                    }
                    if (i7 == 0) {
                        i7 = 3;
                    } else if (i7 == 1) {
                        i7 = 5;
                    } else if (i7 != 2) {
                        i7 = 1;
                    } else {
                        i7 = 4;
                    }
                }
                builder.setStreamType(i7);
                long j = faVar.j;
                if (j != -9223372036854775807L && !faVar.f14150i && !faVar.f14148g && !faVar.b()) {
                    builder.setMediaDurationMillis(So.w(j));
                }
                if (true != faVar.b()) {
                    i9 = 1;
                }
                builder.setPlaybackType(i9);
                this.f9603Q = true;
            }
        }
    }

    public final void g(int i6, long j, WG wg, int i7) {
        int i8;
        String str;
        TrackChangeEvent.Builder o6 = DE.g(i6).setTimeSinceCreatedMillis(j - this.f9608v);
        if (wg != null) {
            o6.setTrackState(1);
            if (i7 != 1) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            o6.setTrackChangeReason(i8);
            String str2 = wg.f12552l;
            if (str2 != null) {
                o6.setContainerMimeType(str2);
            }
            String str3 = wg.f12553m;
            if (str3 != null) {
                o6.setSampleMimeType(str3);
            }
            String str4 = wg.j;
            if (str4 != null) {
                o6.setCodecName(str4);
            }
            int i9 = wg.f12550i;
            if (i9 != -1) {
                o6.setBitrate(i9);
            }
            int i10 = wg.f12560t;
            if (i10 != -1) {
                o6.setWidth(i10);
            }
            int i11 = wg.f12561u;
            if (i11 != -1) {
                o6.setHeight(i11);
            }
            int i12 = wg.f12535C;
            if (i12 != -1) {
                o6.setChannelCount(i12);
            }
            int i13 = wg.f12536D;
            if (i13 != -1) {
                o6.setAudioSampleRate(i13);
            }
            String str5 = wg.f12545d;
            if (str5 != null) {
                int i14 = So.f11890a;
                String[] split = str5.split("-", -1);
                String str6 = split[0];
                if (split.length >= 2) {
                    str = split[1];
                } else {
                    str = null;
                }
                Pair create = Pair.create(str6, str);
                o6.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    o6.setLanguageRegion((String) obj);
                }
            }
            float f6 = wg.f12562v;
            if (f6 != -1.0f) {
                o6.setVideoFrameRate(f6);
            }
        } else {
            o6.setTrackState(0);
        }
        this.f9603Q = true;
        this.f9605s.execute(new Km(15, this, o6.build()));
    }

    public final void i(C1813vE vEVar, TF tf) {
        WF wf = vEVar.f17192d;
        if (wf != null) {
            WG wg = tf.f11960b;
            wg.getClass();
            Xr xr = new Xr((Object) wg, (Object) this.f9606t.a(vEVar.f17190b, wf));
            int i6 = tf.f11959a;
            if (i6 != 0) {
                if (i6 == 1) {
                    this.f9594G = xr;
                    return;
                } else if (i6 != 2) {
                    if (i6 == 3) {
                        this.f9595H = xr;
                        return;
                    }
                    return;
                }
            }
            this.f9593F = xr;
        }
    }

    public final boolean j(Xr xr) {
        String str;
        if (xr == null) {
            return false;
        }
        CE ce = this.f9606t;
        String str2 = (String) xr.f12764s;
        synchronized (ce) {
            str = ce.f9107f;
        }
        if (str2.equals(str)) {
            return true;
        }
        return false;
    }

    public final void k(int i6) {
        if (i6 == 1) {
            this.f9598L = true;
        }
    }

    public final void l(C1900xD xDVar) {
        this.f9600N += xDVar.f17489g;
        this.f9601O += xDVar.f17487e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0214, code lost:
        r22 = 25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0217, code lost:
        r22 = 28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x021a, code lost:
        r22 = 24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x02ab, code lost:
        if (r12 != 1) goto L_0x02af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(com.google.android.gms.internal.ads.C1725tE r26, com.google.android.gms.internal.ads.C0956br r27) {
        /*
            r25 = this;
            r1 = r25
            r0 = r26
            r7 = r27
            r2 = 17
            r8 = 1
            java.lang.Object r3 = r7.f13568s
            com.google.android.gms.internal.ads.aG r3 = (com.google.android.gms.internal.ads.C0892aG) r3
            android.util.SparseBooleanArray r3 = r3.f13236a
            int r3 = r3.size()
            if (r3 != 0) goto L_0x0017
            goto L_0x056f
        L_0x0017:
            r9 = 0
            r3 = r9
        L_0x0019:
            java.lang.Object r4 = r7.f13568s
            com.google.android.gms.internal.ads.aG r4 = (com.google.android.gms.internal.ads.C0892aG) r4
            android.util.SparseBooleanArray r4 = r4.f13236a
            int r4 = r4.size()
            r10 = 11
            r5 = 0
            if (r3 >= r4) goto L_0x00eb
            java.lang.Object r4 = r7.f13568s
            com.google.android.gms.internal.ads.aG r4 = (com.google.android.gms.internal.ads.C0892aG) r4
            int r4 = r4.a(r3)
            java.lang.Object r6 = r7.f13569t
            android.util.SparseArray r6 = (android.util.SparseArray) r6
            java.lang.Object r6 = r6.get(r4)
            com.google.android.gms.internal.ads.vE r6 = (com.google.android.gms.internal.ads.C1813vE) r6
            r6.getClass()
            if (r4 != 0) goto L_0x0097
            com.google.android.gms.internal.ads.CE r11 = r1.f9606t
            monitor-enter(r11)
            com.google.android.gms.internal.ads.FE r4 = r11.f9105d     // Catch:{ all -> 0x0071 }
            if (r4 == 0) goto L_0x0094
            com.google.android.gms.internal.ads.qa r4 = r11.f9106e     // Catch:{ all -> 0x0071 }
            com.google.android.gms.internal.ads.qa r5 = r6.f17190b     // Catch:{ all -> 0x0071 }
            r11.f9106e = r5     // Catch:{ all -> 0x0071 }
            java.util.HashMap r5 = r11.f9104c     // Catch:{ all -> 0x0071 }
            java.util.Collection r5 = r5.values()     // Catch:{ all -> 0x0071 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x0071 }
        L_0x0056:
            boolean r10 = r5.hasNext()     // Catch:{ all -> 0x0071 }
            if (r10 == 0) goto L_0x008f
            java.lang.Object r10 = r5.next()     // Catch:{ all -> 0x0071 }
            com.google.android.gms.internal.ads.BE r10 = (com.google.android.gms.internal.ads.BE) r10     // Catch:{ all -> 0x0071 }
            com.google.android.gms.internal.ads.qa r12 = r11.f9106e     // Catch:{ all -> 0x0071 }
            boolean r12 = r10.b(r4, r12)     // Catch:{ all -> 0x0071 }
            if (r12 == 0) goto L_0x0073
            boolean r12 = r10.a(r6)     // Catch:{ all -> 0x0071 }
            if (r12 == 0) goto L_0x0056
            goto L_0x0073
        L_0x0071:
            r0 = move-exception
            goto L_0x0095
        L_0x0073:
            r5.remove()     // Catch:{ all -> 0x0071 }
            boolean r12 = r10.f8971e     // Catch:{ all -> 0x0071 }
            if (r12 == 0) goto L_0x0056
            java.lang.String r12 = r10.f8967a     // Catch:{ all -> 0x0071 }
            java.lang.String r13 = r11.f9107f     // Catch:{ all -> 0x0071 }
            boolean r12 = r12.equals(r13)     // Catch:{ all -> 0x0071 }
            if (r12 == 0) goto L_0x0087
            r11.d(r10)     // Catch:{ all -> 0x0071 }
        L_0x0087:
            com.google.android.gms.internal.ads.FE r12 = r11.f9105d     // Catch:{ all -> 0x0071 }
            java.lang.String r10 = r10.f8967a     // Catch:{ all -> 0x0071 }
            r12.o(r6, r10)     // Catch:{ all -> 0x0071 }
            goto L_0x0056
        L_0x008f:
            r11.e(r6)     // Catch:{ all -> 0x0071 }
            monitor-exit(r11)
            goto L_0x00e8
        L_0x0094:
            throw r5     // Catch:{ all -> 0x0071 }
        L_0x0095:
            monitor-exit(r11)     // Catch:{ all -> 0x0071 }
            throw r0
        L_0x0097:
            if (r4 != r10) goto L_0x00e3
            com.google.android.gms.internal.ads.CE r4 = r1.f9606t
            monitor-enter(r4)
            com.google.android.gms.internal.ads.FE r10 = r4.f9105d     // Catch:{ all -> 0x00d1 }
            if (r10 == 0) goto L_0x00e0
            java.util.HashMap r5 = r4.f9104c     // Catch:{ all -> 0x00d1 }
            java.util.Collection r5 = r5.values()     // Catch:{ all -> 0x00d1 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x00d1 }
        L_0x00aa:
            boolean r10 = r5.hasNext()     // Catch:{ all -> 0x00d1 }
            if (r10 == 0) goto L_0x00db
            java.lang.Object r10 = r5.next()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.BE r10 = (com.google.android.gms.internal.ads.BE) r10     // Catch:{ all -> 0x00d1 }
            boolean r11 = r10.a(r6)     // Catch:{ all -> 0x00d1 }
            if (r11 == 0) goto L_0x00aa
            r5.remove()     // Catch:{ all -> 0x00d1 }
            boolean r11 = r10.f8971e     // Catch:{ all -> 0x00d1 }
            if (r11 == 0) goto L_0x00aa
            java.lang.String r11 = r10.f8967a     // Catch:{ all -> 0x00d1 }
            java.lang.String r12 = r4.f9107f     // Catch:{ all -> 0x00d1 }
            boolean r11 = r11.equals(r12)     // Catch:{ all -> 0x00d1 }
            if (r11 == 0) goto L_0x00d3
            r4.d(r10)     // Catch:{ all -> 0x00d1 }
            goto L_0x00d3
        L_0x00d1:
            r0 = move-exception
            goto L_0x00e1
        L_0x00d3:
            com.google.android.gms.internal.ads.FE r11 = r4.f9105d     // Catch:{ all -> 0x00d1 }
            java.lang.String r10 = r10.f8967a     // Catch:{ all -> 0x00d1 }
            r11.o(r6, r10)     // Catch:{ all -> 0x00d1 }
            goto L_0x00aa
        L_0x00db:
            r4.e(r6)     // Catch:{ all -> 0x00d1 }
            monitor-exit(r4)
            goto L_0x00e8
        L_0x00e0:
            throw r5     // Catch:{ all -> 0x00d1 }
        L_0x00e1:
            monitor-exit(r4)     // Catch:{ all -> 0x00d1 }
            throw r0
        L_0x00e3:
            com.google.android.gms.internal.ads.CE r4 = r1.f9606t
            r4.b(r6)
        L_0x00e8:
            int r3 = r3 + r8
            goto L_0x0019
        L_0x00eb:
            long r3 = android.os.SystemClock.elapsedRealtime()
            boolean r6 = r7.A(r9)
            if (r6 == 0) goto L_0x010d
            java.lang.Object r6 = r7.f13569t
            android.util.SparseArray r6 = (android.util.SparseArray) r6
            java.lang.Object r6 = r6.get(r9)
            com.google.android.gms.internal.ads.vE r6 = (com.google.android.gms.internal.ads.C1813vE) r6
            r6.getClass()
            android.media.metrics.PlaybackMetrics$Builder r11 = r1.f9590B
            if (r11 == 0) goto L_0x010d
            com.google.android.gms.internal.ads.qa r11 = r6.f17190b
            com.google.android.gms.internal.ads.WF r6 = r6.f17192d
            r1.e(r11, r6)
        L_0x010d:
            r11 = 2
            boolean r6 = r7.A(r11)
            r13 = 3
            if (r6 == 0) goto L_0x0188
            android.media.metrics.PlaybackMetrics$Builder r6 = r1.f9590B
            if (r6 == 0) goto L_0x0188
            com.google.android.gms.internal.ads.tc r6 = r0.s1()
            com.google.android.gms.internal.ads.Mu r6 = r6.f16719a
            int r14 = r6.size()
            r15 = r9
        L_0x0124:
            if (r15 >= r14) goto L_0x014e
            java.lang.Object r16 = r6.get(r15)
            r10 = r16
            com.google.android.gms.internal.ads.ec r10 = (com.google.android.gms.internal.ads.C1073ec) r10
            r12 = r9
        L_0x012f:
            int r9 = r10.f14013a
            int r17 = r15 + 1
            if (r12 >= r9) goto L_0x0148
            boolean[] r9 = r10.f14017e
            boolean r9 = r9[r12]
            if (r9 == 0) goto L_0x0146
            com.google.android.gms.internal.ads.Ca r9 = r10.f14014b
            com.google.android.gms.internal.ads.WG[] r9 = r9.f9130d
            r9 = r9[r12]
            com.google.android.gms.internal.ads.lF r9 = r9.f12557q
            if (r9 == 0) goto L_0x0146
            goto L_0x014f
        L_0x0146:
            int r12 = r12 + r8
            goto L_0x012f
        L_0x0148:
            r15 = r17
            r9 = 0
            r10 = 11
            goto L_0x0124
        L_0x014e:
            r9 = r5
        L_0x014f:
            if (r9 == 0) goto L_0x0188
            android.media.metrics.PlaybackMetrics$Builder r6 = r1.f9590B
            int r10 = com.google.android.gms.internal.ads.So.f11890a
            android.media.metrics.PlaybackMetrics$Builder r6 = com.google.android.gms.internal.ads.DE.e(r6)
            r10 = 0
        L_0x015a:
            int r12 = r9.f15011u
            if (r10 >= r12) goto L_0x0184
            com.google.android.gms.internal.ads.ZE[] r12 = r9.f15008r
            r12 = r12[r10]
            java.util.UUID r12 = r12.f13054s
            java.util.UUID r14 = com.google.android.gms.internal.ads.C1284jC.f14676d
            boolean r14 = r12.equals(r14)
            if (r14 == 0) goto L_0x016e
            r9 = r13
            goto L_0x0185
        L_0x016e:
            java.util.UUID r14 = com.google.android.gms.internal.ads.C1284jC.f14677e
            boolean r14 = r12.equals(r14)
            if (r14 == 0) goto L_0x0178
            r9 = r11
            goto L_0x0185
        L_0x0178:
            java.util.UUID r14 = com.google.android.gms.internal.ads.C1284jC.f14675c
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L_0x0182
            r9 = 6
            goto L_0x0185
        L_0x0182:
            int r10 = r10 + r8
            goto L_0x015a
        L_0x0184:
            r9 = r8
        L_0x0185:
            r6.setDrmType(r9)
        L_0x0188:
            r6 = 1011(0x3f3, float:1.417E-42)
            boolean r6 = r7.A(r6)
            if (r6 == 0) goto L_0x0195
            int r6 = r1.f9602P
            int r6 = r6 + r8
            r1.f9602P = r6
        L_0x0195:
            com.google.android.gms.internal.ads.DD r6 = r1.E
            r17 = 9
            if (r6 != 0) goto L_0x019d
            goto L_0x033a
        L_0x019d:
            android.content.Context r9 = r1.f9604r
            int r10 = r6.f9316r
            r12 = 1001(0x3e9, float:1.403E-42)
            if (r10 != r12) goto L_0x01aa
            r9 = 20
        L_0x01a7:
            r10 = 0
            goto L_0x0310
        L_0x01aa:
            int r10 = r6.f9318t
            if (r10 != r8) goto L_0x01b0
            r10 = r8
            goto L_0x01b1
        L_0x01b0:
            r10 = 0
        L_0x01b1:
            int r12 = r6.f9322x
            java.lang.Throwable r14 = r6.getCause()
            r14.getClass()
            boolean r15 = r14 instanceof java.io.IOException
            r18 = 28
            r19 = 25
            r20 = 26
            r21 = 24
            r22 = 27
            r23 = 23
            if (r15 == 0) goto L_0x02a5
            boolean r10 = r14 instanceof com.google.android.gms.internal.ads.Dz
            if (r10 == 0) goto L_0x01d6
            com.google.android.gms.internal.ads.Dz r14 = (com.google.android.gms.internal.ads.Dz) r14
            int r9 = r14.f9405t
            r10 = r9
            r9 = 5
            goto L_0x0310
        L_0x01d6:
            boolean r10 = r14 instanceof com.google.android.gms.internal.ads.X5
            if (r10 == 0) goto L_0x01dd
            r9 = 11
            goto L_0x01a7
        L_0x01dd:
            boolean r10 = r14 instanceof com.google.android.gms.internal.ads.C1184gz
            if (r10 != 0) goto L_0x0277
            boolean r12 = r14 instanceof com.google.android.gms.internal.ads.LB
            if (r12 == 0) goto L_0x01e7
            goto L_0x0277
        L_0x01e7:
            int r9 = r6.f9316r
            r10 = 1002(0x3ea, float:1.404E-42)
            if (r9 != r10) goto L_0x01f0
            r9 = 21
            goto L_0x01a7
        L_0x01f0:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.C1069eF
            if (r9 == 0) goto L_0x0247
            java.lang.Throwable r9 = r14.getCause()
            r9.getClass()
            boolean r10 = r9 instanceof android.media.MediaDrm.MediaDrmStateException
            if (r10 == 0) goto L_0x0221
            android.media.MediaDrm$MediaDrmStateException r9 = (android.media.MediaDrm.MediaDrmStateException) r9
            java.lang.String r9 = r9.getDiagnosticInfo()
            int r9 = com.google.android.gms.internal.ads.So.q(r9)
            int r10 = com.google.android.gms.internal.ads.So.p(r9)
            switch(r10) {
                case 6002: goto L_0x021a;
                case 6003: goto L_0x0217;
                case 6004: goto L_0x0214;
                case 6005: goto L_0x0211;
                default: goto L_0x0210;
            }
        L_0x0210:
            goto L_0x021c
        L_0x0211:
            r22 = r20
            goto L_0x021c
        L_0x0214:
            r22 = r19
            goto L_0x021c
        L_0x0217:
            r22 = r18
            goto L_0x021c
        L_0x021a:
            r22 = r21
        L_0x021c:
            r10 = r9
            r9 = r22
            goto L_0x0310
        L_0x0221:
            int r10 = com.google.android.gms.internal.ads.So.f11890a
            boolean r10 = r9 instanceof android.media.MediaDrmResetException
            if (r10 == 0) goto L_0x022b
            r9 = r22
            goto L_0x01a7
        L_0x022b:
            boolean r10 = r9 instanceof android.media.NotProvisionedException
            if (r10 == 0) goto L_0x0233
            r9 = r21
            goto L_0x01a7
        L_0x0233:
            boolean r10 = r9 instanceof android.media.DeniedByServerException
            if (r10 == 0) goto L_0x023b
            r9 = 29
            goto L_0x01a7
        L_0x023b:
            boolean r9 = r9 instanceof com.google.android.gms.internal.ads.C1287jF
            if (r9 == 0) goto L_0x0243
        L_0x023f:
            r9 = r23
            goto L_0x01a7
        L_0x0243:
            r9 = 30
            goto L_0x01a7
        L_0x0247:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.C1840vy
            if (r9 == 0) goto L_0x0273
            java.lang.Throwable r9 = r14.getCause()
            boolean r9 = r9 instanceof java.io.FileNotFoundException
            if (r9 == 0) goto L_0x0273
            java.lang.Throwable r9 = r14.getCause()
            r9.getClass()
            java.lang.Throwable r9 = r9.getCause()
            boolean r10 = r9 instanceof android.system.ErrnoException
            r12 = 31
            if (r10 == 0) goto L_0x0270
            android.system.ErrnoException r9 = (android.system.ErrnoException) r9
            int r9 = r9.errno
            int r10 = android.system.OsConstants.EACCES
            if (r9 != r10) goto L_0x0270
            r9 = 32
            goto L_0x01a7
        L_0x0270:
            r9 = r12
            goto L_0x01a7
        L_0x0273:
            r9 = r17
            goto L_0x01a7
        L_0x0277:
            com.google.android.gms.internal.ads.Jm r9 = com.google.android.gms.internal.ads.Jm.b(r9)
            int r9 = r9.a()
            if (r9 != r8) goto L_0x0284
            r9 = r13
            goto L_0x01a7
        L_0x0284:
            java.lang.Throwable r9 = r14.getCause()
            boolean r12 = r9 instanceof java.net.UnknownHostException
            if (r12 == 0) goto L_0x028f
            r9 = 6
            goto L_0x01a7
        L_0x028f:
            boolean r9 = r9 instanceof java.net.SocketTimeoutException
            if (r9 == 0) goto L_0x0296
            r9 = 7
            goto L_0x01a7
        L_0x0296:
            if (r10 == 0) goto L_0x02a1
            com.google.android.gms.internal.ads.gz r14 = (com.google.android.gms.internal.ads.C1184gz) r14
            int r9 = r14.f14347s
            if (r9 != r8) goto L_0x02a1
            r9 = 4
            goto L_0x01a7
        L_0x02a1:
            r9 = 8
            goto L_0x01a7
        L_0x02a5:
            if (r10 == 0) goto L_0x02af
            r9 = 35
            if (r12 == 0) goto L_0x01a7
            if (r12 != r8) goto L_0x02af
            goto L_0x01a7
        L_0x02af:
            if (r10 == 0) goto L_0x02b7
            if (r12 != r13) goto L_0x02b7
            r9 = 15
            goto L_0x01a7
        L_0x02b7:
            if (r10 == 0) goto L_0x02bc
            if (r12 != r11) goto L_0x02bc
            goto L_0x023f
        L_0x02bc:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.C1814vF
            if (r9 == 0) goto L_0x02cc
            com.google.android.gms.internal.ads.vF r14 = (com.google.android.gms.internal.ads.C1814vF) r14
            java.lang.String r9 = r14.f17200t
            int r9 = com.google.android.gms.internal.ads.So.q(r9)
            r10 = r9
            r9 = 13
            goto L_0x0310
        L_0x02cc:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.C1726tF
            r10 = 14
            if (r9 == 0) goto L_0x02dc
            com.google.android.gms.internal.ads.tF r14 = (com.google.android.gms.internal.ads.C1726tF) r14
            int r9 = r14.f16711r
        L_0x02d6:
            r24 = r10
            r10 = r9
            r9 = r24
            goto L_0x0310
        L_0x02dc:
            boolean r9 = r14 instanceof java.lang.OutOfMemoryError
            if (r9 == 0) goto L_0x02e3
            r9 = r10
            goto L_0x01a7
        L_0x02e3:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.PE
            if (r9 == 0) goto L_0x02ee
            com.google.android.gms.internal.ads.PE r14 = (com.google.android.gms.internal.ads.PE) r14
            int r9 = r14.f11357r
            r10 = r9
            r9 = r2
            goto L_0x0310
        L_0x02ee:
            boolean r9 = r14 instanceof com.google.android.gms.internal.ads.QE
            if (r9 == 0) goto L_0x02f9
            com.google.android.gms.internal.ads.QE r14 = (com.google.android.gms.internal.ads.QE) r14
            int r9 = r14.f11492r
            r10 = 18
            goto L_0x02d6
        L_0x02f9:
            boolean r9 = r14 instanceof android.media.MediaCodec.CryptoException
            if (r9 == 0) goto L_0x030c
            android.media.MediaCodec$CryptoException r14 = (android.media.MediaCodec.CryptoException) r14
            int r9 = r14.getErrorCode()
            int r10 = com.google.android.gms.internal.ads.So.p(r9)
            switch(r10) {
                case 6002: goto L_0x021a;
                case 6003: goto L_0x0217;
                case 6004: goto L_0x0214;
                case 6005: goto L_0x0211;
                default: goto L_0x030a;
            }
        L_0x030a:
            goto L_0x021c
        L_0x030c:
            r9 = 22
            goto L_0x01a7
        L_0x0310:
            android.media.metrics.PlaybackErrorEvent$Builder r12 = com.google.android.gms.internal.ads.EE.i()
            long r14 = r1.f9608v
            long r14 = r3 - r14
            android.media.metrics.PlaybackErrorEvent$Builder r12 = r12.setTimeSinceCreatedMillis(r14)
            android.media.metrics.PlaybackErrorEvent$Builder r9 = r12.setErrorCode(r9)
            android.media.metrics.PlaybackErrorEvent$Builder r9 = r9.setSubErrorCode(r10)
            android.media.metrics.PlaybackErrorEvent$Builder r6 = r9.setException(r6)
            android.media.metrics.PlaybackErrorEvent r6 = r6.build()
            java.util.concurrent.Executor r9 = r1.f9605s
            com.google.android.gms.internal.ads.Km r10 = new com.google.android.gms.internal.ads.Km
            r10.<init>(r2, r1, r6)
            r9.execute(r10)
            r1.f9603Q = r8
            r1.E = r5
        L_0x033a:
            boolean r2 = r7.A(r11)
            if (r2 == 0) goto L_0x0358
            com.google.android.gms.internal.ads.tc r2 = r0.s1()
            boolean r6 = r2.a(r11)
            boolean r9 = r2.a(r8)
            boolean r2 = r2.a(r13)
            if (r6 != 0) goto L_0x035a
            if (r9 != 0) goto L_0x035a
            if (r2 == 0) goto L_0x0358
            r10 = r8
            goto L_0x035b
        L_0x0358:
            r9 = r5
            goto L_0x03aa
        L_0x035a:
            r10 = r2
        L_0x035b:
            if (r6 != 0) goto L_0x0375
            com.google.android.gms.internal.ads.WG r2 = r1.I
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x0368
            goto L_0x0375
        L_0x0368:
            com.google.android.gms.internal.ads.WG r2 = r1.I
            if (r2 != 0) goto L_0x036e
            r6 = r8
            goto L_0x036f
        L_0x036e:
            r6 = 0
        L_0x036f:
            r1.I = r5
            r2 = 1
            r1.g(r2, r3, r5, r6)
        L_0x0375:
            if (r9 != 0) goto L_0x038f
            com.google.android.gms.internal.ads.WG r2 = r1.f9596J
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x0382
            goto L_0x038f
        L_0x0382:
            com.google.android.gms.internal.ads.WG r2 = r1.f9596J
            if (r2 != 0) goto L_0x0388
            r6 = r8
            goto L_0x0389
        L_0x0388:
            r6 = 0
        L_0x0389:
            r1.f9596J = r5
            r2 = 0
            r1.g(r2, r3, r5, r6)
        L_0x038f:
            if (r10 != 0) goto L_0x0358
            com.google.android.gms.internal.ads.WG r2 = r1.f9597K
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x039c
            goto L_0x0358
        L_0x039c:
            com.google.android.gms.internal.ads.WG r2 = r1.f9597K
            if (r2 != 0) goto L_0x03a2
            r6 = r8
            goto L_0x03a3
        L_0x03a2:
            r6 = 0
        L_0x03a3:
            r1.f9597K = r5
            r2 = 2
            r1.g(r2, r3, r5, r6)
            goto L_0x0358
        L_0x03aa:
            com.google.android.gms.internal.ads.Xr r2 = r1.f9593F
            boolean r2 = r1.j(r2)
            if (r2 == 0) goto L_0x03d8
            com.google.android.gms.internal.ads.Xr r2 = r1.f9593F
            java.lang.Object r2 = r2.f12763r
            r5 = r2
            com.google.android.gms.internal.ads.WG r5 = (com.google.android.gms.internal.ads.WG) r5
            int r2 = r5.f12561u
            r6 = -1
            if (r2 == r6) goto L_0x03d8
            com.google.android.gms.internal.ads.WG r2 = r1.I
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x03c9
            goto L_0x03d6
        L_0x03c9:
            com.google.android.gms.internal.ads.WG r2 = r1.I
            if (r2 != 0) goto L_0x03cf
            r6 = r8
            goto L_0x03d0
        L_0x03cf:
            r6 = 0
        L_0x03d0:
            r1.I = r5
            r2 = 1
            r1.g(r2, r3, r5, r6)
        L_0x03d6:
            r1.f9593F = r9
        L_0x03d8:
            com.google.android.gms.internal.ads.Xr r2 = r1.f9594G
            boolean r2 = r1.j(r2)
            if (r2 == 0) goto L_0x0401
            com.google.android.gms.internal.ads.Xr r2 = r1.f9594G
            java.lang.Object r2 = r2.f12763r
            r5 = r2
            com.google.android.gms.internal.ads.WG r5 = (com.google.android.gms.internal.ads.WG) r5
            com.google.android.gms.internal.ads.WG r2 = r1.f9596J
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x03f2
            goto L_0x03ff
        L_0x03f2:
            com.google.android.gms.internal.ads.WG r2 = r1.f9596J
            if (r2 != 0) goto L_0x03f8
            r6 = r8
            goto L_0x03f9
        L_0x03f8:
            r6 = 0
        L_0x03f9:
            r1.f9596J = r5
            r2 = 0
            r1.g(r2, r3, r5, r6)
        L_0x03ff:
            r1.f9594G = r9
        L_0x0401:
            com.google.android.gms.internal.ads.Xr r2 = r1.f9595H
            boolean r2 = r1.j(r2)
            if (r2 == 0) goto L_0x042a
            com.google.android.gms.internal.ads.Xr r2 = r1.f9595H
            java.lang.Object r2 = r2.f12763r
            r5 = r2
            com.google.android.gms.internal.ads.WG r5 = (com.google.android.gms.internal.ads.WG) r5
            com.google.android.gms.internal.ads.WG r2 = r1.f9597K
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L_0x041b
            goto L_0x0428
        L_0x041b:
            com.google.android.gms.internal.ads.WG r2 = r1.f9597K
            if (r2 != 0) goto L_0x0421
            r6 = r8
            goto L_0x0422
        L_0x0421:
            r6 = 0
        L_0x0422:
            r1.f9597K = r5
            r2 = 2
            r1.g(r2, r3, r5, r6)
        L_0x0428:
            r1.f9595H = r9
        L_0x042a:
            android.content.Context r2 = r1.f9604r
            com.google.android.gms.internal.ads.Jm r2 = com.google.android.gms.internal.ads.Jm.b(r2)
            int r2 = r2.a()
            switch(r2) {
                case 0: goto L_0x044b;
                case 1: goto L_0x0448;
                case 2: goto L_0x0446;
                case 3: goto L_0x0444;
                case 4: goto L_0x0442;
                case 5: goto L_0x0440;
                case 6: goto L_0x0437;
                case 7: goto L_0x043e;
                case 8: goto L_0x0437;
                case 9: goto L_0x043b;
                case 10: goto L_0x0439;
                default: goto L_0x0437;
            }
        L_0x0437:
            r2 = r8
            goto L_0x044c
        L_0x0439:
            r2 = 7
            goto L_0x044c
        L_0x043b:
            r2 = 8
            goto L_0x044c
        L_0x043e:
            r2 = r13
            goto L_0x044c
        L_0x0440:
            r2 = 6
            goto L_0x044c
        L_0x0442:
            r2 = 5
            goto L_0x044c
        L_0x0444:
            r2 = 4
            goto L_0x044c
        L_0x0446:
            r2 = r11
            goto L_0x044c
        L_0x0448:
            r2 = r17
            goto L_0x044c
        L_0x044b:
            r2 = 0
        L_0x044c:
            int r5 = r1.f9592D
            if (r2 == r5) goto L_0x0472
            r1.f9592D = r2
            android.media.metrics.NetworkEvent$Builder r5 = com.google.android.gms.internal.ads.EE.f()
            android.media.metrics.NetworkEvent$Builder r2 = r5.setNetworkType(r2)
            long r5 = r1.f9608v
            long r5 = r3 - r5
            android.media.metrics.NetworkEvent$Builder r2 = r2.setTimeSinceCreatedMillis(r5)
            android.media.metrics.NetworkEvent r2 = r2.build()
            java.util.concurrent.Executor r5 = r1.f9605s
            com.google.android.gms.internal.ads.Km r6 = new com.google.android.gms.internal.ads.Km
            r10 = 16
            r6.<init>(r10, r1, r2)
            r5.execute(r6)
        L_0x0472:
            int r2 = r0.f()
            if (r2 == r11) goto L_0x047b
            r2 = 0
            r1.f9598L = r2
        L_0x047b:
            f3.b r2 = r0.f16710u
            r2.a()
            com.google.android.gms.internal.ads.PD r2 = r0.f16709t
            r2.C1()
            com.google.android.gms.internal.ads.lE r2 = r2.f11346l0
            com.google.android.gms.internal.ads.DD r2 = r2.f14995f
            r5 = 10
            if (r2 != 0) goto L_0x0491
            r2 = 0
            r1.f9599M = r2
            goto L_0x0499
        L_0x0491:
            boolean r2 = r7.A(r5)
            if (r2 == 0) goto L_0x0499
            r1.f9599M = r8
        L_0x0499:
            int r2 = r0.f()
            boolean r6 = r1.f9598L
            if (r6 == 0) goto L_0x04a3
            r10 = 5
            goto L_0x04ee
        L_0x04a3:
            boolean r6 = r1.f9599M
            if (r6 == 0) goto L_0x04aa
            r10 = 13
            goto L_0x04ee
        L_0x04aa:
            r6 = 4
            if (r2 != r6) goto L_0x04b0
            r10 = 11
            goto L_0x04ee
        L_0x04b0:
            r10 = 12
            if (r2 != r11) goto L_0x04d0
            int r2 = r1.f9591C
            if (r2 == 0) goto L_0x04bc
            if (r2 == r11) goto L_0x04bc
            if (r2 != r10) goto L_0x04be
        L_0x04bc:
            r10 = r11
            goto L_0x04ee
        L_0x04be:
            boolean r2 = r0.t1()
            if (r2 != 0) goto L_0x04c6
            r10 = 7
            goto L_0x04ee
        L_0x04c6:
            int r0 = r0.g()
            if (r0 == 0) goto L_0x04ce
            r10 = r5
            goto L_0x04ee
        L_0x04ce:
            r10 = 6
            goto L_0x04ee
        L_0x04d0:
            if (r2 != r13) goto L_0x04e5
            boolean r2 = r0.t1()
            if (r2 != 0) goto L_0x04da
            r10 = r6
            goto L_0x04ee
        L_0x04da:
            int r0 = r0.g()
            if (r0 == 0) goto L_0x04e3
            r10 = r17
            goto L_0x04ee
        L_0x04e3:
            r10 = r13
            goto L_0x04ee
        L_0x04e5:
            if (r2 != r8) goto L_0x04ec
            int r0 = r1.f9591C
            if (r0 == 0) goto L_0x04ec
            goto L_0x04ee
        L_0x04ec:
            int r10 = r1.f9591C
        L_0x04ee:
            int r0 = r1.f9591C
            if (r0 == r10) goto L_0x0517
            r1.f9591C = r10
            r1.f9603Q = r8
            android.media.metrics.PlaybackStateEvent$Builder r0 = com.google.android.gms.internal.ads.EE.l()
            int r2 = r1.f9591C
            android.media.metrics.PlaybackStateEvent$Builder r0 = r0.setState(r2)
            long r5 = r1.f9608v
            long r3 = r3 - r5
            android.media.metrics.PlaybackStateEvent$Builder r0 = r0.setTimeSinceCreatedMillis(r3)
            android.media.metrics.PlaybackStateEvent r0 = r0.build()
            java.util.concurrent.Executor r2 = r1.f9605s
            com.google.android.gms.internal.ads.Km r3 = new com.google.android.gms.internal.ads.Km
            r4 = 19
            r3.<init>(r4, r1, r0)
            r2.execute(r3)
        L_0x0517:
            r0 = 1028(0x404, float:1.44E-42)
            boolean r2 = r7.A(r0)
            if (r2 == 0) goto L_0x056f
            com.google.android.gms.internal.ads.CE r2 = r1.f9606t
            java.lang.Object r3 = r7.f13569t
            android.util.SparseArray r3 = (android.util.SparseArray) r3
            java.lang.Object r0 = r3.get(r0)
            com.google.android.gms.internal.ads.vE r0 = (com.google.android.gms.internal.ads.C1813vE) r0
            r0.getClass()
            monitor-enter(r2)
            java.lang.String r3 = r2.f9107f     // Catch:{ all -> 0x0541 }
            if (r3 == 0) goto L_0x0544
            java.util.HashMap r4 = r2.f9104c     // Catch:{ all -> 0x0541 }
            java.lang.Object r3 = r4.get(r3)     // Catch:{ all -> 0x0541 }
            com.google.android.gms.internal.ads.BE r3 = (com.google.android.gms.internal.ads.BE) r3     // Catch:{ all -> 0x0541 }
            if (r3 == 0) goto L_0x0543
            r2.d(r3)     // Catch:{ all -> 0x0541 }
            goto L_0x0544
        L_0x0541:
            r0 = move-exception
            goto L_0x056d
        L_0x0543:
            throw r9     // Catch:{ all -> 0x0541 }
        L_0x0544:
            java.util.HashMap r3 = r2.f9104c     // Catch:{ all -> 0x0541 }
            java.util.Collection r3 = r3.values()     // Catch:{ all -> 0x0541 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0541 }
        L_0x054e:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0541 }
            if (r4 == 0) goto L_0x056b
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0541 }
            com.google.android.gms.internal.ads.BE r4 = (com.google.android.gms.internal.ads.BE) r4     // Catch:{ all -> 0x0541 }
            r3.remove()     // Catch:{ all -> 0x0541 }
            boolean r5 = r4.f8971e     // Catch:{ all -> 0x0541 }
            if (r5 == 0) goto L_0x054e
            com.google.android.gms.internal.ads.FE r5 = r2.f9105d     // Catch:{ all -> 0x0541 }
            if (r5 == 0) goto L_0x054e
            java.lang.String r4 = r4.f8967a     // Catch:{ all -> 0x0541 }
            r5.o(r0, r4)     // Catch:{ all -> 0x0541 }
            goto L_0x054e
        L_0x056b:
            monitor-exit(r2)
            return
        L_0x056d:
            monitor-exit(r2)     // Catch:{ all -> 0x0541 }
            throw r0
        L_0x056f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.FE.m(com.google.android.gms.internal.ads.tE, com.google.android.gms.internal.ads.br):void");
    }

    public final void o(C1813vE vEVar, String str) {
        WF wf = vEVar.f17192d;
        if ((wf == null || !wf.b()) && str.equals(this.f9589A)) {
            p();
        }
        this.f9611y.remove(str);
        this.f9612z.remove(str);
    }

    public final void p() {
        long j;
        long j5;
        int i6;
        PlaybackMetrics.Builder builder = this.f9590B;
        if (builder != null && this.f9603Q) {
            builder.setAudioUnderrunCount(this.f9602P);
            this.f9590B.setVideoFramesDropped(this.f9600N);
            this.f9590B.setVideoFramesPlayed(this.f9601O);
            Long l5 = (Long) this.f9611y.get(this.f9589A);
            PlaybackMetrics.Builder builder2 = this.f9590B;
            if (l5 == null) {
                j = 0;
            } else {
                j = l5.longValue();
            }
            builder2.setNetworkTransferDurationMillis(j);
            Long l6 = (Long) this.f9612z.get(this.f9589A);
            PlaybackMetrics.Builder builder3 = this.f9590B;
            if (l6 == null) {
                j5 = 0;
            } else {
                j5 = l6.longValue();
            }
            builder3.setNetworkBytesRead(j5);
            PlaybackMetrics.Builder builder4 = this.f9590B;
            if (l6 == null || l6.longValue() <= 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            builder4.setStreamSource(i6);
            this.f9605s.execute(new Km(18, this, this.f9590B.build()));
        }
        this.f9590B = null;
        this.f9589A = null;
        this.f9602P = 0;
        this.f9600N = 0;
        this.f9601O = 0;
        this.I = null;
        this.f9596J = null;
        this.f9597K = null;
        this.f9603Q = false;
    }

    public final /* synthetic */ void n() {
    }

    public final /* synthetic */ void c(WG wg) {
    }

    public final void f(IOException iOException) {
    }

    public final /* synthetic */ void h(WG wg) {
    }

    public final /* synthetic */ void k0(int i6) {
    }

    public final /* synthetic */ void x(int i6) {
    }
}

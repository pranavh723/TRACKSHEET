package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Objects;

public final class IE {

    /* renamed from: c  reason: collision with root package name */
    public static final IE f10264c = new IE(Mu.r(HE.f10169d));

    /* renamed from: d  reason: collision with root package name */
    public static final C0960bv f10265d;

    /* renamed from: e  reason: collision with root package name */
    public static final C1180gv f10266e;

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f10267a = new SparseArray();

    /* renamed from: b  reason: collision with root package name */
    public final int f10268b;

    static {
        Object[] objArr = {2, 5, 6};
        J7.B(3, objArr);
        f10265d = Mu.n(3, objArr);
        J3 j32 = new J3(4);
        j32.f(5, 6);
        j32.f(17, 6);
        j32.f(7, 6);
        j32.f(30, 10);
        j32.f(18, 6);
        j32.f(6, 8);
        j32.f(8, 8);
        j32.f(14, 8);
        f10266e = j32.n();
    }

    public IE(C0960bv bvVar) {
        for (int i6 = 0; i6 < bvVar.f13575u; i6++) {
            HE he = (HE) bvVar.get(i6);
            this.f10267a.put(he.f10170a, he);
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f10267a.size(); i8++) {
            i7 = Math.max(i7, ((HE) this.f10267a.valueAt(i8)).f10171b);
        }
        this.f10268b = i7;
    }

    public static IE b(Context context, C1960ym ymVar, C1262iq iqVar) {
        return c(context, context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ymVar, iqVar);
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [com.google.android.gms.internal.ads.Ou, com.google.android.gms.internal.ads.Gu] */
    /* JADX WARNING: type inference failed for: r2v4, types: [com.google.android.gms.internal.ads.Ou, com.google.android.gms.internal.ads.Gu] */
    /* JADX WARNING: type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x028d, code lost:
        if (r6.equals("Xiaomi") == false) goto L_0x029c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.IE c(android.content.Context r16, android.content.Intent r17, com.google.android.gms.internal.ads.C1960ym r18, com.google.android.gms.internal.ads.C1262iq r19) {
        /*
            r0 = r17
            r1 = 1
            java.lang.String r2 = "audio"
            r3 = r16
            java.lang.Object r2 = r3.getSystemService(r2)
            r2.getClass()
            android.media.AudioManager r2 = (android.media.AudioManager) r2
            r4 = 0
            r5 = 33
            if (r19 != 0) goto L_0x003b
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            r7 = 0
            if (r6 < r5) goto L_0x003d
            com.google.android.gms.internal.ads.X4 r6 = r18.a()     // Catch:{ RuntimeException -> 0x003d }
            java.lang.Object r6 = r6.f12678s     // Catch:{ RuntimeException -> 0x003d }
            android.media.AudioAttributes r6 = (android.media.AudioAttributes) r6     // Catch:{ RuntimeException -> 0x003d }
            java.util.List r6 = r2.getAudioDevicesForAttributes(r6)     // Catch:{ RuntimeException -> 0x003d }
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L_0x002d
            goto L_0x003d
        L_0x002d:
            com.google.android.gms.internal.ads.iq r7 = new com.google.android.gms.internal.ads.iq
            java.lang.Object r6 = r6.get(r4)
            android.media.AudioDeviceInfo r6 = (android.media.AudioDeviceInfo) r6
            r8 = 11
            r7.<init>(r8, r6)
            goto L_0x003d
        L_0x003b:
            r7 = r19
        L_0x003d:
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.String r8 = "android.hardware.type.automotive"
            r9 = 2
            com.google.android.gms.internal.ads.gv r10 = f10266e
            r11 = 12
            r12 = 4
            if (r6 < r5) goto L_0x0127
            boolean r13 = com.google.android.gms.internal.ads.So.e(r3)
            if (r13 != 0) goto L_0x0059
            android.content.pm.PackageManager r13 = r3.getPackageManager()
            boolean r13 = r13.hasSystemFeature(r8)
            if (r13 == 0) goto L_0x0127
        L_0x0059:
            com.google.android.gms.internal.ads.X4 r0 = r18.a()
            java.lang.Object r0 = r0.f12678s
            android.media.AudioAttributes r0 = (android.media.AudioAttributes) r0
            java.util.List r0 = r2.getDirectProfilesForAttributes(r0)
            com.google.android.gms.internal.ads.IE r2 = new com.google.android.gms.internal.ads.IE
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            java.util.HashSet r6 = new java.util.HashSet
            int[] r7 = new int[]{r11}
            java.util.List r7 = com.google.android.gms.internal.ads.J7.a0(r7)
            r6.<init>(r7)
            r3.put(r5, r6)
            r5 = r4
        L_0x0081:
            int r6 = r0.size()
            if (r5 >= r6) goto L_0x00db
            java.lang.Object r6 = r0.get(r5)
            android.media.AudioProfile r6 = com.google.android.gms.internal.ads.EE.d(r6)
            int r7 = r6.getEncapsulationType()
            if (r7 != r1) goto L_0x0096
            goto L_0x00d9
        L_0x0096:
            int r7 = r6.getFormat()
            boolean r8 = com.google.android.gms.internal.ads.So.c(r7)
            if (r8 != 0) goto L_0x00aa
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            boolean r8 = r10.containsKey(r8)
            if (r8 == 0) goto L_0x00d9
        L_0x00aa:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r8 = r3.containsKey(r7)
            if (r8 == 0) goto L_0x00c9
            java.lang.Object r7 = r3.get(r7)
            java.util.Set r7 = (java.util.Set) r7
            r7.getClass()
            int[] r6 = r6.getChannelMasks()
            java.util.List r6 = com.google.android.gms.internal.ads.J7.a0(r6)
            r7.addAll(r6)
            goto L_0x00d9
        L_0x00c9:
            java.util.HashSet r8 = new java.util.HashSet
            int[] r6 = r6.getChannelMasks()
            java.util.List r6 = com.google.android.gms.internal.ads.J7.a0(r6)
            r8.<init>(r6)
            r3.put(r7, r8)
        L_0x00d9:
            int r5 = r5 + r1
            goto L_0x0081
        L_0x00db:
            com.google.android.gms.internal.ads.Ku r0 = com.google.android.gms.internal.ads.Mu.f10874s
            java.lang.String r0 = "initialCapacity"
            com.google.android.gms.internal.ads.I7.j(r12, r0)
            java.lang.Object[] r0 = new java.lang.Object[r12]
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x00ec:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x011f
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            com.google.android.gms.internal.ads.HE r6 = new com.google.android.gms.internal.ads.HE
            java.lang.Object r7 = r5.getKey()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Object r5 = r5.getValue()
            java.util.Set r5 = (java.util.Set) r5
            r6.<init>((int) r7, (java.util.Set) r5)
            int r5 = r0.length
            int r7 = r4 + 1
            int r8 = com.google.android.gms.internal.ads.Gu.d(r5, r7)
            if (r8 > r5) goto L_0x0117
            goto L_0x011b
        L_0x0117:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r8)
        L_0x011b:
            r0[r4] = r6
            r4 = r7
            goto L_0x00ec
        L_0x011f:
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.n(r4, r0)
            r2.<init>(r0)
            return r2
        L_0x0127:
            if (r7 != 0) goto L_0x012e
            android.media.AudioDeviceInfo[] r2 = r2.getDevices(r9)
            goto L_0x0136
        L_0x012e:
            android.media.AudioDeviceInfo[] r2 = new android.media.AudioDeviceInfo[r1]
            java.lang.Object r7 = r7.f14604s
            android.media.AudioDeviceInfo r7 = (android.media.AudioDeviceInfo) r7
            r2[r4] = r7
        L_0x0136:
            com.google.android.gms.internal.ads.Ou r7 = new com.google.android.gms.internal.ads.Ou
            r7.<init>(r12)
            r13 = 8
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r14 = 7
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer[] r13 = new java.lang.Integer[]{r13, r14}
            java.lang.Object[] r14 = r7.f11266d
            if (r14 == 0) goto L_0x0158
            r14 = r4
        L_0x014f:
            if (r14 >= r9) goto L_0x016a
            r15 = r13[r14]
            r7.f(r15)
            int r14 = r14 + r1
            goto L_0x014f
        L_0x0158:
            com.google.android.gms.internal.ads.J7.B(r9, r13)
            r7.e(r9)
            java.lang.Object[] r14 = r7.f9801a
            int r15 = r7.f9802b
            java.lang.System.arraycopy(r13, r4, r14, r15, r9)
            int r13 = r7.f9802b
            int r13 = r13 + r9
            r7.f9802b = r13
        L_0x016a:
            r13 = 31
            if (r6 < r13) goto L_0x019e
            r13 = 26
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r14 = 27
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer[] r13 = new java.lang.Integer[]{r13, r14}
            java.lang.Object[] r14 = r7.f11266d
            if (r14 == 0) goto L_0x018c
            r14 = r4
        L_0x0183:
            if (r14 >= r9) goto L_0x019e
            r15 = r13[r14]
            r7.f(r15)
            int r14 = r14 + r1
            goto L_0x0183
        L_0x018c:
            com.google.android.gms.internal.ads.J7.B(r9, r13)
            r7.e(r9)
            java.lang.Object[] r14 = r7.f9801a
            int r15 = r7.f9802b
            java.lang.System.arraycopy(r13, r4, r14, r15, r9)
            int r13 = r7.f9802b
            int r13 = r13 + r9
            r7.f9802b = r13
        L_0x019e:
            if (r6 < r5) goto L_0x01a9
            r5 = 30
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r7.f(r5)
        L_0x01a9:
            com.google.android.gms.internal.ads.Pu r5 = r7.h()
            int r6 = r2.length
            r7 = r4
        L_0x01af:
            if (r7 >= r6) goto L_0x01c6
            r13 = r2[r7]
            int r13 = r13.getType()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            boolean r13 = r5.contains(r13)
            if (r13 == 0) goto L_0x01c4
            com.google.android.gms.internal.ads.IE r0 = f10264c
            return r0
        L_0x01c4:
            int r7 = r7 + r1
            goto L_0x01af
        L_0x01c6:
            com.google.android.gms.internal.ads.Ou r2 = new com.google.android.gms.internal.ads.Ou
            r2.<init>(r12)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            r2.f(r5)
            int r5 = com.google.android.gms.internal.ads.So.f11890a
            r6 = 29
            r7 = 10
            if (r5 < r6) goto L_0x026c
            boolean r5 = com.google.android.gms.internal.ads.So.e(r3)
            if (r5 != 0) goto L_0x01ea
            android.content.pm.PackageManager r5 = r3.getPackageManager()
            boolean r5 = r5.hasSystemFeature(r8)
            if (r5 == 0) goto L_0x026c
        L_0x01ea:
            com.google.android.gms.internal.ads.Ku r0 = com.google.android.gms.internal.ads.Mu.f10874s
            com.google.android.gms.internal.ads.Ju r0 = new com.google.android.gms.internal.ads.Ju
            r0.<init>(r12)
            com.google.android.gms.internal.ads.ev r1 = r10.f14332s
            if (r1 != 0) goto L_0x0206
            com.google.android.gms.internal.ads.fv r1 = new com.google.android.gms.internal.ads.fv
            int r3 = r10.f14336w
            java.lang.Object[] r5 = r10.f14335v
            r1.<init>(r5, r4, r3)
            com.google.android.gms.internal.ads.ev r3 = new com.google.android.gms.internal.ads.ev
            r3.<init>(r10, r1)
            r10.f14332s = r3
            r1 = r3
        L_0x0206:
            com.google.android.gms.internal.ads.qv r1 = r1.h()
        L_0x020a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x024c
            java.lang.Object r3 = r1.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            int r5 = com.google.android.gms.internal.ads.So.m(r4)
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            if (r6 < r5) goto L_0x020a
            android.media.AudioFormat$Builder r5 = new android.media.AudioFormat$Builder
            r5.<init>()
            android.media.AudioFormat$Builder r5 = r5.setChannelMask(r11)
            android.media.AudioFormat$Builder r4 = r5.setEncoding(r4)
            r5 = 48000(0xbb80, float:6.7262E-41)
            android.media.AudioFormat$Builder r4 = r4.setSampleRate(r5)
            android.media.AudioFormat r4 = r4.build()
            com.google.android.gms.internal.ads.X4 r5 = r18.a()
            java.lang.Object r5 = r5.f12678s
            android.media.AudioAttributes r5 = (android.media.AudioAttributes) r5
            boolean r4 = android.media.AudioTrack.isDirectPlaybackSupported(r4, r5)
            if (r4 == 0) goto L_0x020a
            r0.a(r3)
            goto L_0x020a
        L_0x024c:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r0.a(r1)
            com.google.android.gms.internal.ads.bv r0 = r0.f()
            r2.g(r0)
            com.google.android.gms.internal.ads.IE r0 = new com.google.android.gms.internal.ads.IE
            com.google.android.gms.internal.ads.Pu r1 = r2.h()
            int[] r1 = com.google.android.gms.internal.ads.J7.c0(r1)
            com.google.android.gms.internal.ads.bv r1 = d(r1, r7)
            r0.<init>(r1)
            return r0
        L_0x026c:
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r5 = "use_external_surround_sound_flag"
            int r5 = android.provider.Settings.Global.getInt(r3, r5, r4)
            if (r5 != r1) goto L_0x027a
            r5 = r1
            goto L_0x027b
        L_0x027a:
            r5 = r4
        L_0x027b:
            if (r5 != 0) goto L_0x028f
            java.lang.String r6 = android.os.Build.MANUFACTURER
            java.lang.String r8 = "Amazon"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x028f
            java.lang.String r8 = "Xiaomi"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x029c
        L_0x028f:
            java.lang.String r6 = "external_surround_sound_enabled"
            int r3 = android.provider.Settings.Global.getInt(r3, r6, r4)
            if (r3 != r1) goto L_0x029c
            com.google.android.gms.internal.ads.bv r3 = f10265d
            r2.g(r3)
        L_0x029c:
            if (r0 == 0) goto L_0x02cf
            if (r5 != 0) goto L_0x02cf
            java.lang.String r3 = "android.media.extra.AUDIO_PLUG_STATE"
            int r3 = r0.getIntExtra(r3, r4)
            if (r3 != r1) goto L_0x02cf
            java.lang.String r1 = "android.media.extra.ENCODINGS"
            int[] r1 = r0.getIntArrayExtra(r1)
            if (r1 == 0) goto L_0x02b7
            java.util.List r1 = com.google.android.gms.internal.ads.J7.a0(r1)
            r2.g(r1)
        L_0x02b7:
            com.google.android.gms.internal.ads.IE r1 = new com.google.android.gms.internal.ads.IE
            com.google.android.gms.internal.ads.Pu r2 = r2.h()
            int[] r2 = com.google.android.gms.internal.ads.J7.c0(r2)
            java.lang.String r3 = "android.media.extra.MAX_CHANNEL_COUNT"
            int r0 = r0.getIntExtra(r3, r7)
            com.google.android.gms.internal.ads.bv r0 = d(r2, r0)
            r1.<init>(r0)
            return r1
        L_0x02cf:
            com.google.android.gms.internal.ads.IE r0 = new com.google.android.gms.internal.ads.IE
            com.google.android.gms.internal.ads.Pu r1 = r2.h()
            int[] r1 = com.google.android.gms.internal.ads.J7.c0(r1)
            com.google.android.gms.internal.ads.bv r1 = d(r1, r7)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.IE.c(android.content.Context, android.content.Intent, com.google.android.gms.internal.ads.ym, com.google.android.gms.internal.ads.iq):com.google.android.gms.internal.ads.IE");
    }

    public static C0960bv d(int[] iArr, int i6) {
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < iArr.length) {
            HE he = new HE(iArr[i7], i6);
            int length = objArr.length;
            int i9 = i8 + 1;
            int d6 = Gu.d(length, i9);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i8] = he;
            i7++;
            i8 = i9;
        }
        return Mu.n(i8, objArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r4.indexOfKey(30) < 0) goto L_0x003d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair a(com.google.android.gms.internal.ads.WG r17, com.google.android.gms.internal.ads.C1960ym r18) {
        /*
            r16 = this;
            r0 = r17
            java.lang.String r1 = r0.f12553m
            r1.getClass()
            java.lang.String r2 = r0.j
            int r1 = com.google.android.gms.internal.ads.O5.a(r1, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.ads.gv r3 = f10266e
            boolean r2 = r3.containsKey(r2)
            if (r2 != 0) goto L_0x001d
            r2 = r16
            goto L_0x0128
        L_0x001d:
            r2 = r16
            android.util.SparseArray r4 = r2.f10267a
            r5 = 7
            r6 = 8
            r7 = 6
            r8 = 18
            if (r1 != r8) goto L_0x0033
            int r1 = r4.indexOfKey(r8)
            if (r1 < 0) goto L_0x0031
            r1 = r8
            goto L_0x0033
        L_0x0031:
            r1 = r7
            goto L_0x0049
        L_0x0033:
            if (r1 != r6) goto L_0x003f
            int r1 = r4.indexOfKey(r6)
            if (r1 < 0) goto L_0x003d
            r1 = r6
            goto L_0x003f
        L_0x003d:
            r1 = r5
            goto L_0x0049
        L_0x003f:
            r9 = 30
            if (r1 != r9) goto L_0x0049
            int r9 = r4.indexOfKey(r9)
            if (r9 < 0) goto L_0x003d
        L_0x0049:
            int r9 = r4.indexOfKey(r1)
            if (r9 < 0) goto L_0x0128
            java.lang.Object r4 = r4.get(r1)
            com.google.android.gms.internal.ads.HE r4 = (com.google.android.gms.internal.ads.HE) r4
            r4.getClass()
            r9 = -1
            r10 = 1
            r11 = 0
            r12 = 10
            int r13 = r4.f10171b
            com.google.android.gms.internal.ads.Pu r14 = r4.f10172c
            int r15 = r0.f12535C
            if (r15 == r9) goto L_0x0095
            if (r1 != r8) goto L_0x0068
            goto L_0x0095
        L_0x0068:
            java.lang.String r0 = r0.f12553m
            java.lang.String r3 = "audio/vnd.dts.uhd;profile=p2"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007c
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r3 = 33
            if (r0 >= r3) goto L_0x007c
            if (r15 <= r12) goto L_0x00ef
            goto L_0x0128
        L_0x007c:
            if (r14 != 0) goto L_0x0082
            if (r15 > r13) goto L_0x0091
            r11 = r10
            goto L_0x0091
        L_0x0082:
            int r0 = com.google.android.gms.internal.ads.So.n(r15)
            if (r0 != 0) goto L_0x0089
            goto L_0x0091
        L_0x0089:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r11 = r14.contains(r0)
        L_0x0091:
            if (r11 != 0) goto L_0x00ef
            goto L_0x0128
        L_0x0095:
            int r0 = r0.f12536D
            if (r0 != r9) goto L_0x009c
            r0 = 48000(0xbb80, float:6.7262E-41)
        L_0x009c:
            if (r14 == 0) goto L_0x00a0
            r11 = r13
            goto L_0x00ee
        L_0x00a0:
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            r9 = 29
            int r4 = r4.f10170a
            if (r8 < r9) goto L_0x00d9
        L_0x00a8:
            if (r12 <= 0) goto L_0x00ee
            int r3 = com.google.android.gms.internal.ads.So.n(r12)
            if (r3 != 0) goto L_0x00b1
            goto L_0x00d6
        L_0x00b1:
            android.media.AudioFormat$Builder r8 = new android.media.AudioFormat$Builder
            r8.<init>()
            android.media.AudioFormat$Builder r8 = r8.setEncoding(r4)
            android.media.AudioFormat$Builder r8 = r8.setSampleRate(r0)
            android.media.AudioFormat$Builder r3 = r8.setChannelMask(r3)
            android.media.AudioFormat r3 = r3.build()
            com.google.android.gms.internal.ads.X4 r8 = r18.a()
            java.lang.Object r8 = r8.f12678s
            android.media.AudioAttributes r8 = (android.media.AudioAttributes) r8
            boolean r3 = android.media.AudioTrack.isDirectPlaybackSupported(r3, r8)
            if (r3 == 0) goto L_0x00d6
            r11 = r12
            goto L_0x00ee
        L_0x00d6:
            int r12 = r12 + -1
            goto L_0x00a8
        L_0x00d9:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
            java.lang.Object r0 = r3.get(r0)
            if (r0 == 0) goto L_0x00e8
            r4 = r0
        L_0x00e8:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r11 = r4.intValue()
        L_0x00ee:
            r15 = r11
        L_0x00ef:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r3 = 28
            if (r0 > r3) goto L_0x0103
            if (r15 != r5) goto L_0x00f8
            goto L_0x0104
        L_0x00f8:
            r3 = 3
            if (r15 == r3) goto L_0x0101
            r3 = 4
            if (r15 == r3) goto L_0x0101
            r3 = 5
            if (r15 != r3) goto L_0x0103
        L_0x0101:
            r6 = r7
            goto L_0x0104
        L_0x0103:
            r6 = r15
        L_0x0104:
            r3 = 26
            if (r0 > r3) goto L_0x0115
            java.lang.String r0 = "fugu"
            java.lang.String r3 = android.os.Build.DEVICE
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0115
            if (r6 != r10) goto L_0x0115
            r6 = 2
        L_0x0115:
            int r0 = com.google.android.gms.internal.ads.So.n(r6)
            if (r0 == 0) goto L_0x0128
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.util.Pair r0 = android.util.Pair.create(r1, r0)
            return r0
        L_0x0128:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.IE.a(com.google.android.gms.internal.ads.WG, com.google.android.gms.internal.ads.ym):android.util.Pair");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        if (com.google.android.gms.internal.ads.EE.w(r0, r2) != false) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            if (r7 != r8) goto L_0x0003
            goto L_0x0044
        L_0x0003:
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.IE
            r1 = 0
            if (r0 != 0) goto L_0x0009
            goto L_0x0046
        L_0x0009:
            com.google.android.gms.internal.ads.IE r8 = (com.google.android.gms.internal.ads.IE) r8
            android.util.SparseArray r0 = r7.f10267a
            android.util.SparseArray r2 = r8.f10267a
            int r3 = com.google.android.gms.internal.ads.So.f11890a
            r4 = 31
            if (r3 < r4) goto L_0x001c
            boolean r0 = r0.contentEquals(r2)
            if (r0 == 0) goto L_0x0046
            goto L_0x003e
        L_0x001c:
            int r3 = r0.size()
            int r4 = r2.size()
            if (r3 != r4) goto L_0x0046
            r4 = r1
        L_0x0027:
            if (r4 >= r3) goto L_0x003e
            int r5 = r0.keyAt(r4)
            java.lang.Object r6 = r0.valueAt(r4)
            java.lang.Object r5 = r2.get(r5)
            boolean r5 = java.util.Objects.equals(r6, r5)
            if (r5 == 0) goto L_0x0046
            int r4 = r4 + 1
            goto L_0x0027
        L_0x003e:
            int r0 = r7.f10268b
            int r8 = r8.f10268b
            if (r0 != r8) goto L_0x0046
        L_0x0044:
            r8 = 1
            return r8
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.IE.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int i7 = So.f11890a;
        SparseArray sparseArray = this.f10267a;
        if (i7 >= 31) {
            i6 = sparseArray.contentHashCode();
        } else {
            int i8 = 17;
            for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                int keyAt = sparseArray.keyAt(i9);
                i8 = Objects.hashCode(sparseArray.valueAt(i9)) + ((keyAt + (i8 * 31)) * 31);
            }
            i6 = i8;
        }
        return (i6 * 31) + this.f10268b;
    }

    public final String toString() {
        String obj = this.f10267a.toString();
        return "AudioCapabilities[maxChannelCount=" + this.f10268b + ", audioProfiles=" + obj + "]";
    }
}

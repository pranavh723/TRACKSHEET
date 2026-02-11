package com.google.android.gms.internal.ads;

import L1.m;
import O4.C0262d;
import P1.F;
import P1.K;
import Q1.j;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import java.util.HashMap;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Md  reason: case insensitive filesystem */
public final class C0780Md extends C0787Nd implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: K  reason: collision with root package name */
    public static final HashMap f10815K;

    /* renamed from: A  reason: collision with root package name */
    public Uri f10816A;

    /* renamed from: B  reason: collision with root package name */
    public int f10817B;

    /* renamed from: C  reason: collision with root package name */
    public int f10818C;

    /* renamed from: D  reason: collision with root package name */
    public int f10819D;
    public C0836Ud E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f10820F;

    /* renamed from: G  reason: collision with root package name */
    public int f10821G;

    /* renamed from: H  reason: collision with root package name */
    public C0808Qd f10822H;
    public boolean I = false;

    /* renamed from: J  reason: collision with root package name */
    public Integer f10823J = null;

    /* renamed from: t  reason: collision with root package name */
    public final C0816Re f10824t;

    /* renamed from: u  reason: collision with root package name */
    public final C0850Wd f10825u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f10826v;

    /* renamed from: w  reason: collision with root package name */
    public final Yk f10827w;

    /* renamed from: x  reason: collision with root package name */
    public int f10828x = 0;

    /* renamed from: y  reason: collision with root package name */
    public int f10829y = 0;

    /* renamed from: z  reason: collision with root package name */
    public MediaPlayer f10830z;

    static {
        HashMap hashMap = new HashMap();
        f10815K = hashMap;
        hashMap.put(-1004, "MEDIA_ERROR_IO");
        hashMap.put(-1007, "MEDIA_ERROR_MALFORMED");
        hashMap.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        hashMap.put(-110, "MEDIA_ERROR_TIMED_OUT");
        hashMap.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        hashMap.put(100, "MEDIA_ERROR_SERVER_DIED");
        hashMap.put(1, "MEDIA_ERROR_UNKNOWN");
        hashMap.put(1, "MEDIA_INFO_UNKNOWN");
        hashMap.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        hashMap.put(701, "MEDIA_INFO_BUFFERING_START");
        hashMap.put(702, "MEDIA_INFO_BUFFERING_END");
        hashMap.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        hashMap.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        hashMap.put(802, "MEDIA_INFO_METADATA_UPDATE");
        hashMap.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        hashMap.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public C0780Md(Context context, C0816Re re, boolean z3, boolean z6, C0850Wd wd, Yk yk) {
        super(context);
        this.f10824t = re;
        this.f10825u = wd;
        this.f10820F = z3;
        this.f10826v = z6;
        wd.a(this);
        this.f10827w = yk;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:22|23|24|25) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0098 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E() {
        /*
            r6 = this;
            java.lang.String r0 = "AdMediaPlayerView init MediaPlayer"
            P1.F.m(r0)
            android.graphics.SurfaceTexture r0 = r6.getSurfaceTexture()
            android.net.Uri r1 = r6.f10816A
            if (r1 == 0) goto L_0x00e2
            if (r0 != 0) goto L_0x0011
            goto L_0x00e2
        L_0x0011:
            r1 = 0
            r6.F(r1)
            r2 = 1
            L1.m r3 = L1.m.f2706B     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            B2.C r3 = r3.f2726t     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = new android.media.MediaPlayer     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.<init>()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r6.f10830z = r3     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnBufferingUpdateListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnCompletionListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnErrorListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnInfoListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnPreparedListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setOnVideoSizeChangedListener(r6)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r6.f10819D = r1     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            boolean r3 = r6.f10820F     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            if (r3 == 0) goto L_0x00a5
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Sc     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            M1.r r4 = M1.r.f3035d     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            boolean r3 = r3.booleanValue()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            if (r3 == 0) goto L_0x006e
            com.google.android.gms.internal.ads.Yk r3 = r6.f10827w     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            if (r3 == 0) goto L_0x006e
            com.google.android.gms.internal.ads.Vb r3 = r3.a()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            java.lang.String r4 = "action"
            java.lang.String r5 = "svp_ampv"
            r3.l(r4, r5)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.s()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            goto L_0x006e
        L_0x0068:
            r0 = move-exception
            goto L_0x00ce
        L_0x006a:
            r0 = move-exception
            goto L_0x00ce
        L_0x006c:
            r0 = move-exception
            goto L_0x00ce
        L_0x006e:
            com.google.android.gms.internal.ads.Ud r3 = new com.google.android.gms.internal.ads.Ud     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.content.Context r4 = r6.getContext()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r6.E = r3     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            int r4 = r6.getWidth()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            int r5 = r6.getHeight()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.f12188D = r4     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.f12187C = r5     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.f12189F = r0     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            com.google.android.gms.internal.ads.Ud r3 = r6.E     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.start()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.graphics.SurfaceTexture r4 = r3.f12189F     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r5 = 0
            if (r4 != 0) goto L_0x0093
            r3 = r5
            goto L_0x009a
        L_0x0093:
            java.util.concurrent.CountDownLatch r4 = r3.f12193K     // Catch:{ InterruptedException -> 0x0098 }
            r4.await()     // Catch:{ InterruptedException -> 0x0098 }
        L_0x0098:
            android.graphics.SurfaceTexture r3 = r3.E     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
        L_0x009a:
            if (r3 == 0) goto L_0x009e
            r0 = r3
            goto L_0x00a5
        L_0x009e:
            com.google.android.gms.internal.ads.Ud r3 = r6.E     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.b()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r6.E = r5     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
        L_0x00a5:
            android.media.MediaPlayer r3 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.content.Context r4 = r6.getContext()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.net.Uri r5 = r6.f10816A     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.setDataSource(r4, r5)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.view.Surface r3 = new android.view.Surface     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r0 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r0.setSurface(r3)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r0 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r3 = 3
            r0.setAudioStreamType(r3)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r0 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r0.setScreenOnWhilePlaying(r2)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            android.media.MediaPlayer r0 = r6.f10830z     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r0.prepareAsync()     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            r6.G(r2)     // Catch:{ IOException -> 0x006c, IllegalArgumentException -> 0x006a, IllegalStateException -> 0x0068 }
            return
        L_0x00ce:
            android.net.Uri r3 = r6.f10816A
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "Failed to initialize MediaPlayer at "
            java.lang.String r3 = r4.concat(r3)
            Q1.j.j(r3, r0)
            android.media.MediaPlayer r0 = r6.f10830z
            r6.onError(r0, r2, r1)
        L_0x00e2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0780Md.E():void");
    }

    public final void F(boolean z3) {
        F.m("AdMediaPlayerView release");
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.b();
            this.E = null;
        }
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f10830z.release();
            this.f10830z = null;
            G(0);
            if (z3) {
                this.f10829y = 0;
            }
        }
    }

    public final void G(int i6) {
        C0864Yd yd = this.f11122s;
        C0850Wd wd = this.f10825u;
        if (i6 == 3) {
            wd.b();
            yd.f12887d = true;
            yd.a();
        } else if (this.f10828x == 3) {
            wd.f12584m = false;
            yd.f12887d = false;
            yd.a();
        }
        this.f10828x = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r2.f10828x;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean H() {
        /*
            r2 = this;
            android.media.MediaPlayer r0 = r2.f10830z
            if (r0 == 0) goto L_0x000f
            int r0 = r2.f10828x
            r1 = -1
            if (r0 == r1) goto L_0x000f
            if (r0 == 0) goto L_0x000f
            r1 = 1
            if (r0 == r1) goto L_0x000f
            return r1
        L_0x000f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0780Md.H():boolean");
    }

    public final int i() {
        if (H()) {
            return this.f10830z.getCurrentPosition();
        }
        return 0;
    }

    public final int j() {
        if (Build.VERSION.SDK_INT < 26 || !H()) {
            return -1;
        }
        return this.f10830z.getMetrics().getInt("android.media.mediaplayer.dropped");
    }

    public final int k() {
        if (H()) {
            return this.f10830z.getDuration();
        }
        return -1;
    }

    public final int l() {
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    public final int m() {
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public final void n() {
        float f6;
        C0864Yd yd = this.f11122s;
        float f7 = 0.0f;
        if (yd.f12888e) {
            f6 = 0.0f;
        } else {
            f6 = yd.f12889f;
        }
        if (yd.f12886c) {
            f7 = f6;
        }
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f7, f7);
            } catch (IllegalStateException unused) {
            }
        } else {
            j.i("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        }
    }

    public final long o() {
        return 0;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i6) {
        this.f10819D = i6;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        F.m("AdMediaPlayerView completion");
        G(5);
        this.f10829y = 5;
        K.f4520l.post(new C0766Kd(this, 0));
    }

    public final boolean onError(MediaPlayer mediaPlayer, int i6, int i7) {
        HashMap hashMap = f10815K;
        String str = (String) hashMap.get(Integer.valueOf(i6));
        String str2 = (String) hashMap.get(Integer.valueOf(i7));
        j.i("AdMediaPlayerView MediaPlayer error: " + str + ":" + str2);
        G(-1);
        this.f10829y = -1;
        K.f4520l.post(new C1710t(this, str, str2));
        return true;
    }

    public final boolean onInfo(MediaPlayer mediaPlayer, int i6, int i7) {
        HashMap hashMap = f10815K;
        F.m("AdMediaPlayerView MediaPlayer info: " + ((String) hashMap.get(Integer.valueOf(i6))) + ":" + ((String) hashMap.get(Integer.valueOf(i7))));
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        if (r1 > r6) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.f10817B
            int r0 = android.view.View.getDefaultSize(r0, r6)
            int r1 = r5.f10818C
            int r1 = android.view.View.getDefaultSize(r1, r7)
            int r2 = r5.f10817B
            if (r2 <= 0) goto L_0x007a
            int r2 = r5.f10818C
            if (r2 <= 0) goto L_0x007a
            com.google.android.gms.internal.ads.Ud r2 = r5.E
            if (r2 != 0) goto L_0x007a
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L_0x0043
            if (r1 != r2) goto L_0x0042
            int r0 = r5.f10817B
            int r1 = r0 * r7
            int r2 = r5.f10818C
            int r3 = r6 * r2
            if (r1 >= r3) goto L_0x003c
            int r0 = r1 / r2
        L_0x003a:
            r1 = r7
            goto L_0x007a
        L_0x003c:
            if (r1 <= r3) goto L_0x0060
            int r1 = r3 / r0
        L_0x0040:
            r0 = r6
            goto L_0x007a
        L_0x0042:
            r0 = r2
        L_0x0043:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L_0x0054
            int r0 = r5.f10818C
            int r0 = r0 * r6
            int r2 = r5.f10817B
            int r0 = r0 / r2
            if (r1 != r3) goto L_0x0052
            if (r0 <= r7) goto L_0x0052
            goto L_0x0060
        L_0x0052:
            r1 = r0
            goto L_0x0040
        L_0x0054:
            if (r1 != r2) goto L_0x0064
            int r1 = r5.f10817B
            int r1 = r1 * r7
            int r2 = r5.f10818C
            int r1 = r1 / r2
            if (r0 != r3) goto L_0x0062
            if (r1 <= r6) goto L_0x0062
        L_0x0060:
            r0 = r6
            goto L_0x003a
        L_0x0062:
            r0 = r1
            goto L_0x003a
        L_0x0064:
            int r2 = r5.f10817B
            int r4 = r5.f10818C
            if (r1 != r3) goto L_0x0070
            if (r4 <= r7) goto L_0x0070
            int r1 = r7 * r2
            int r1 = r1 / r4
            goto L_0x0072
        L_0x0070:
            r1 = r2
            r7 = r4
        L_0x0072:
            if (r0 != r3) goto L_0x0062
            if (r1 <= r6) goto L_0x0062
            int r4 = r4 * r6
            int r1 = r4 / r2
            goto L_0x0040
        L_0x007a:
            r5.setMeasuredDimension(r0, r1)
            com.google.android.gms.internal.ads.Ud r6 = r5.E
            if (r6 == 0) goto L_0x0084
            r6.a(r0, r1)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0780Md.onMeasure(int, int):void");
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        F.m("AdMediaPlayerView prepared");
        G(2);
        C0850Wd wd = this.f10825u;
        if (wd.f12581i && !wd.j) {
            C7.p(wd.f12577e, wd.f12576d, "vfr2");
            wd.j = true;
        }
        K.f4520l.post(new C1575pw(this, mediaPlayer, 12, false));
        this.f10817B = mediaPlayer.getVideoWidth();
        this.f10818C = mediaPlayer.getVideoHeight();
        int i6 = this.f10821G;
        if (i6 != 0) {
            u(i6);
        }
        if (this.f10826v && H() && this.f10830z.getCurrentPosition() > 0 && this.f10829y != 3) {
            F.m("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer2 = this.f10830z;
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                } catch (IllegalStateException unused) {
                }
            } else {
                j.i("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.f10830z.start();
            int currentPosition = this.f10830z.getCurrentPosition();
            m.f2706B.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            while (H() && this.f10830z.getCurrentPosition() == currentPosition) {
                m.f2706B.j.getClass();
                if (System.currentTimeMillis() - currentTimeMillis > 250) {
                    break;
                }
            }
            this.f10830z.pause();
            n();
        }
        int i7 = this.f10817B;
        int i8 = this.f10818C;
        j.h("AdMediaPlayerView stream dimensions: " + i7 + " x " + i8);
        if (this.f10829y == 3) {
            t();
        }
        n();
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        F.m("AdMediaPlayerView surface created");
        E();
        K.f4520l.post(new C0766Kd(this, 1));
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        F.m("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null && this.f10821G == 0) {
            this.f10821G = mediaPlayer.getCurrentPosition();
        }
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.b();
        }
        K.f4520l.post(new C0766Kd(this, 2));
        F(true);
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        F.m("AdMediaPlayerView surface changed");
        int i8 = this.f10829y;
        boolean z3 = false;
        if (this.f10817B == i6 && this.f10818C == i7) {
            z3 = true;
        }
        if (this.f10830z != null && i8 == 3 && z3) {
            int i9 = this.f10821G;
            if (i9 != 0) {
                u(i9);
            }
            t();
        }
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.a(i6, i7);
        }
        K.f4520l.post(new C0773Ld(this, i6, i7, 0));
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f10825u.d(this);
        this.f11121r.a(surfaceTexture, this.f10822H);
    }

    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i6, int i7) {
        F.m("AdMediaPlayerView size changed: " + i6 + " x " + i7);
        this.f10817B = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f10818C = videoHeight;
        if (this.f10817B != 0 && videoHeight != 0) {
            requestLayout();
        }
    }

    public final void onWindowVisibilityChanged(int i6) {
        F.m("AdMediaPlayerView window visibility changed to " + i6);
        K.f4520l.post(new C0262d((Object) this, i6, 5));
        super.onWindowVisibilityChanged(i6);
    }

    public final long p() {
        if (this.f10823J != null) {
            return (q() * ((long) this.f10819D)) / 100;
        }
        return -1;
    }

    public final long q() {
        if (this.f10823J != null) {
            return ((long) k()) * ((long) this.f10823J.intValue());
        }
        return -1;
    }

    public final String r() {
        return "MediaPlayer".concat(true != this.f10820F ? "" : " spherical");
    }

    public final void s() {
        F.m("AdMediaPlayerView pause");
        if (H() && this.f10830z.isPlaying()) {
            this.f10830z.pause();
            G(4);
            K.f4520l.post(new C0766Kd(this, 4));
        }
        this.f10829y = 4;
    }

    public final void t() {
        F.m("AdMediaPlayerView play");
        if (H()) {
            this.f10830z.start();
            G(3);
            this.f11121r.f11836c = true;
            K.f4520l.post(new C0766Kd(this, 3));
        }
        this.f10829y = 3;
    }

    public final String toString() {
        return C2477s.e(C0780Md.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    public final void u(int i6) {
        F.m("AdMediaPlayerView seek " + i6);
        if (H()) {
            this.f10830z.seekTo(i6);
            this.f10821G = 0;
            return;
        }
        this.f10821G = i6;
    }

    public final void v(C0808Qd qd) {
        this.f10822H = qd;
    }

    public final void w(String str) {
        Uri parse = Uri.parse(str);
        C1673s6 b6 = C1673s6.b(parse);
        if (b6 == null || b6.f16418r != null) {
            if (b6 != null) {
                parse = Uri.parse(b6.f16418r);
            }
            this.f10816A = parse;
            this.f10821G = 0;
            E();
            requestLayout();
            invalidate();
        }
    }

    public final void x() {
        F.m("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.f10830z;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f10830z.release();
            this.f10830z = null;
            G(0);
            this.f10829y = 0;
        }
        this.f10825u.c();
    }

    public final void y(float f6, float f7) {
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.c(f6, f7);
        }
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.google.android.gms.internal.ads.Ud  reason: case insensitive filesystem */
public final class C0836Ud extends Thread implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: S  reason: collision with root package name */
    public static final float[] f12184S = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};

    /* renamed from: A  reason: collision with root package name */
    public float f12185A;

    /* renamed from: B  reason: collision with root package name */
    public float f12186B;

    /* renamed from: C  reason: collision with root package name */
    public int f12187C;

    /* renamed from: D  reason: collision with root package name */
    public int f12188D;
    public SurfaceTexture E;

    /* renamed from: F  reason: collision with root package name */
    public SurfaceTexture f12189F;

    /* renamed from: G  reason: collision with root package name */
    public int f12190G;

    /* renamed from: H  reason: collision with root package name */
    public int f12191H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public final FloatBuffer f12192J;

    /* renamed from: K  reason: collision with root package name */
    public final CountDownLatch f12193K;

    /* renamed from: L  reason: collision with root package name */
    public final Object f12194L;

    /* renamed from: M  reason: collision with root package name */
    public EGL10 f12195M;

    /* renamed from: N  reason: collision with root package name */
    public EGLDisplay f12196N;

    /* renamed from: O  reason: collision with root package name */
    public EGLContext f12197O;

    /* renamed from: P  reason: collision with root package name */
    public EGLSurface f12198P;

    /* renamed from: Q  reason: collision with root package name */
    public volatile boolean f12199Q;

    /* renamed from: R  reason: collision with root package name */
    public volatile boolean f12200R;

    /* renamed from: r  reason: collision with root package name */
    public final C0829Td f12201r;

    /* renamed from: s  reason: collision with root package name */
    public final float[] f12202s = new float[9];

    /* renamed from: t  reason: collision with root package name */
    public final float[] f12203t = new float[9];

    /* renamed from: u  reason: collision with root package name */
    public final float[] f12204u = new float[9];

    /* renamed from: v  reason: collision with root package name */
    public final float[] f12205v = new float[9];

    /* renamed from: w  reason: collision with root package name */
    public final float[] f12206w = new float[9];

    /* renamed from: x  reason: collision with root package name */
    public final float[] f12207x = new float[9];

    /* renamed from: y  reason: collision with root package name */
    public final float[] f12208y = new float[9];

    /* renamed from: z  reason: collision with root package name */
    public float f12209z = Float.NaN;

    public C0836Ud(Context context) {
        super("SphericalVideoProcessor");
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f12192J = asFloatBuffer;
        asFloatBuffer.put(f12184S).position(0);
        C0829Td td = new C0829Td(context);
        this.f12201r = td;
        td.f11978h = this;
        this.f12193K = new CountDownLatch(1);
        this.f12194L = new Object();
    }

    public static final void e(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Log.e("SphericalVideoRenderer", str + ": glError " + glGetError);
        }
    }

    public static final void f(float[] fArr, float[] fArr2, float[] fArr3) {
        float f6 = fArr2[1];
        float f7 = fArr3[3];
        float f8 = fArr2[2];
        float f9 = fArr3[6];
        fArr[0] = (fArr2[0] * fArr3[0]) + (f6 * f7) + (f8 * f9);
        float f10 = fArr2[0];
        float f11 = fArr3[4];
        float f12 = fArr3[7];
        fArr[1] = (fArr3[1] * f10) + (f6 * f11) + (f8 * f12);
        float f13 = f10 * fArr3[2];
        float f14 = fArr2[1];
        float f15 = fArr3[5];
        float f16 = fArr3[8];
        fArr[2] = f13 + (f14 * f15) + (f8 * f16);
        float f17 = fArr2[3];
        float f18 = fArr3[0];
        float f19 = fArr2[4];
        float f20 = fArr2[5];
        fArr[3] = (f17 * f18) + (f7 * f19) + (f20 * f9);
        float f21 = fArr2[3];
        float f22 = fArr3[1];
        fArr[4] = (f21 * f22) + (f19 * f11) + (f20 * f12);
        float f23 = fArr3[2];
        fArr[5] = (f21 * f23) + (fArr2[4] * f15) + (f20 * f16);
        float f24 = fArr2[6] * f18;
        float f25 = fArr2[7];
        float f26 = fArr2[8];
        fArr[6] = f24 + (fArr3[3] * f25) + (f9 * f26);
        float f27 = fArr2[6];
        float f28 = f12 * f26;
        fArr[7] = f28 + (f25 * fArr3[4]) + (f22 * f27);
        fArr[8] = (f27 * f23) + (fArr2[7] * fArr3[5]) + (f26 * f16);
    }

    public static final void g(float[] fArr, float f6) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d6 = (double) f6;
        fArr[4] = (float) Math.cos(d6);
        fArr[5] = (float) (-Math.sin(d6));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d6);
        fArr[8] = (float) Math.cos(d6);
    }

    public static final void h(float[] fArr, float f6) {
        double d6 = (double) f6;
        fArr[0] = (float) Math.cos(d6);
        fArr[1] = (float) (-Math.sin(d6));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d6);
        fArr[4] = (float) Math.cos(d6);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    public static final int i(int i6, String str) {
        int glCreateShader = GLES20.glCreateShader(i6);
        e("createShader");
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            e("shaderSource");
            GLES20.glCompileShader(glCreateShader);
            e("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            e("getShaderiv");
            if (iArr[0] == 0) {
                Log.e("SphericalVideoRenderer", "Could not compile shader " + i6 + ":");
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(glCreateShader));
                GLES20.glDeleteShader(glCreateShader);
                e("deleteShader");
                return 0;
            }
        }
        return glCreateShader;
    }

    public final void a(int i6, int i7) {
        synchronized (this.f12194L) {
            this.f12188D = i6;
            this.f12187C = i7;
            this.f12199Q = true;
            this.f12194L.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.f12194L) {
            this.f12200R = true;
            this.f12189F = null;
            this.f12194L.notifyAll();
        }
    }

    public final void c(float f6, float f7) {
        int i6 = this.f12188D;
        int i7 = this.f12187C;
        if (i6 <= i7) {
            i6 = i7;
        }
        float f8 = (float) i6;
        this.f12185A -= (f6 * 1.7453293f) / f8;
        float f9 = this.f12186B - ((f7 * 1.7453293f) / f8);
        this.f12186B = f9;
        if (f9 < -1.5707964f) {
            this.f12186B = -1.5707964f;
            f9 = -1.5707964f;
        }
        if (f9 > 1.5707964f) {
            this.f12186B = 1.5707964f;
        }
    }

    public final void d() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f12198P;
        if (!(eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE))) {
            this.f12195M.eglMakeCurrent(this.f12196N, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.f12195M.eglDestroySurface(this.f12196N, this.f12198P);
            this.f12198P = null;
        }
        EGLContext eGLContext = this.f12197O;
        if (eGLContext != null) {
            this.f12195M.eglDestroyContext(this.f12196N, eGLContext);
            this.f12197O = null;
        }
        EGLDisplay eGLDisplay = this.f12196N;
        if (eGLDisplay != null) {
            this.f12195M.eglTerminate(eGLDisplay);
            this.f12196N = null;
        }
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.I++;
        synchronized (this.f12194L) {
            this.f12194L.notifyAll();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01c5 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r19 = this;
            r1 = r19
            r0 = 11
            r2 = 12344(0x3038, float:1.7298E-41)
            r3 = 4
            r4 = 1
            r5 = 2
            r6 = 3
            r7 = 0
            r8 = 8
            r9 = 0
            android.graphics.SurfaceTexture r10 = r1.f12189F
            if (r10 == 0) goto L_0x03ac
            javax.microedition.khronos.egl.EGL r10 = javax.microedition.khronos.egl.EGLContext.getEGL()
            javax.microedition.khronos.egl.EGL10 r10 = (javax.microedition.khronos.egl.EGL10) r10
            r1.f12195M = r10
            java.lang.Object r11 = javax.microedition.khronos.egl.EGL10.EGL_DEFAULT_DISPLAY
            javax.microedition.khronos.egl.EGLDisplay r10 = r10.eglGetDisplay(r11)
            r1.f12196N = r10
            javax.microedition.khronos.egl.EGLDisplay r11 = javax.microedition.khronos.egl.EGL10.EGL_NO_DISPLAY
            r12 = 0
            if (r10 != r11) goto L_0x002a
        L_0x0027:
            r2 = r7
            goto L_0x0091
        L_0x002a:
            int[] r11 = new int[r5]
            javax.microedition.khronos.egl.EGL10 r13 = r1.f12195M
            boolean r10 = r13.eglInitialize(r10, r11)
            if (r10 != 0) goto L_0x0035
            goto L_0x0027
        L_0x0035:
            int[] r10 = new int[r4]
            javax.microedition.khronos.egl.EGLConfig[] r11 = new javax.microedition.khronos.egl.EGLConfig[r4]
            int[] r15 = new int[r0]
            r15 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344} // fill-array
            javax.microedition.khronos.egl.EGL10 r13 = r1.f12195M
            javax.microedition.khronos.egl.EGLDisplay r14 = r1.f12196N
            r17 = 1
            r18 = r10
            r16 = r11
            boolean r10 = r13.eglChooseConfig(r14, r15, r16, r17, r18)
            if (r10 != 0) goto L_0x0050
        L_0x004e:
            r10 = r12
            goto L_0x0056
        L_0x0050:
            r10 = r18[r7]
            if (r10 <= 0) goto L_0x004e
            r10 = r16[r7]
        L_0x0056:
            if (r10 != 0) goto L_0x0059
            goto L_0x0027
        L_0x0059:
            r11 = 12440(0x3098, float:1.7432E-41)
            int[] r2 = new int[]{r11, r5, r2}
            javax.microedition.khronos.egl.EGL10 r11 = r1.f12195M
            javax.microedition.khronos.egl.EGLDisplay r13 = r1.f12196N
            javax.microedition.khronos.egl.EGLContext r14 = javax.microedition.khronos.egl.EGL10.EGL_NO_CONTEXT
            javax.microedition.khronos.egl.EGLContext r2 = r11.eglCreateContext(r13, r10, r14, r2)
            r1.f12197O = r2
            if (r2 == 0) goto L_0x0027
            if (r2 != r14) goto L_0x0070
            goto L_0x0027
        L_0x0070:
            javax.microedition.khronos.egl.EGL10 r2 = r1.f12195M
            javax.microedition.khronos.egl.EGLDisplay r11 = r1.f12196N
            android.graphics.SurfaceTexture r13 = r1.f12189F
            javax.microedition.khronos.egl.EGLSurface r2 = r2.eglCreateWindowSurface(r11, r10, r13, r12)
            r1.f12198P = r2
            if (r2 == 0) goto L_0x0027
            javax.microedition.khronos.egl.EGLSurface r10 = javax.microedition.khronos.egl.EGL10.EGL_NO_SURFACE
            if (r2 != r10) goto L_0x0083
            goto L_0x0027
        L_0x0083:
            javax.microedition.khronos.egl.EGL10 r10 = r1.f12195M
            javax.microedition.khronos.egl.EGLDisplay r11 = r1.f12196N
            javax.microedition.khronos.egl.EGLContext r13 = r1.f12197O
            boolean r2 = r10.eglMakeCurrent(r11, r2, r2, r13)
            if (r2 != 0) goto L_0x0090
            goto L_0x0027
        L_0x0090:
            r2 = r4
        L_0x0091:
            com.google.android.gms.internal.ads.D7 r10 = com.google.android.gms.internal.ads.H7.m1
            M1.r r11 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r13 = r11.f3038c
            java.lang.Object r13 = r13.a(r10)
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r10.f()
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L_0x00b0
            com.google.android.gms.internal.ads.F7 r13 = r11.f3038c
            java.lang.Object r10 = r13.a(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto L_0x00b2
        L_0x00b0:
            java.lang.String r10 = "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}"
        L_0x00b2:
            r13 = 35633(0x8b31, float:4.9932E-41)
            int r10 = i(r13, r10)
            if (r10 != 0) goto L_0x00be
        L_0x00bb:
            r14 = r7
            goto L_0x013c
        L_0x00be:
            com.google.android.gms.internal.ads.D7 r13 = com.google.android.gms.internal.ads.H7.f10074n1
            com.google.android.gms.internal.ads.F7 r14 = r11.f3038c
            java.lang.Object r14 = r14.a(r13)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r13.f()
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L_0x00db
            com.google.android.gms.internal.ads.F7 r11 = r11.f3038c
            java.lang.Object r11 = r11.a(r13)
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x00dd
        L_0x00db:
            java.lang.String r11 = "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}"
        L_0x00dd:
            r13 = 35632(0x8b30, float:4.9931E-41)
            int r11 = i(r13, r11)
            if (r11 != 0) goto L_0x00e7
            goto L_0x00bb
        L_0x00e7:
            java.lang.String r13 = "createProgram"
            int r14 = android.opengl.GLES20.glCreateProgram()
            e(r13)
            if (r14 == 0) goto L_0x013c
            android.opengl.GLES20.glAttachShader(r14, r10)
            java.lang.String r10 = "attachShader"
            e(r10)
            android.opengl.GLES20.glAttachShader(r14, r11)
            java.lang.String r10 = "attachShader"
            e(r10)
            android.opengl.GLES20.glLinkProgram(r14)
            java.lang.String r10 = "linkProgram"
            e(r10)
            int[] r10 = new int[r4]
            r11 = 35714(0x8b82, float:5.0046E-41)
            android.opengl.GLES20.glGetProgramiv(r14, r11, r10, r7)
            java.lang.String r11 = "getProgramiv"
            e(r11)
            r10 = r10[r7]
            if (r10 == r4) goto L_0x0134
            java.lang.String r10 = "SphericalVideoRenderer"
            java.lang.String r11 = "Could not link program: "
            android.util.Log.e(r10, r11)
            java.lang.String r10 = android.opengl.GLES20.glGetProgramInfoLog(r14)
            java.lang.String r11 = "SphericalVideoRenderer"
            android.util.Log.e(r11, r10)
            android.opengl.GLES20.glDeleteProgram(r14)
            java.lang.String r10 = "deleteProgram"
            e(r10)
            goto L_0x00bb
        L_0x0134:
            android.opengl.GLES20.glValidateProgram(r14)
            java.lang.String r10 = "validateProgram"
            e(r10)
        L_0x013c:
            r1.f12190G = r14
            android.opengl.GLES20.glUseProgram(r14)
            java.lang.String r10 = "useProgram"
            e(r10)
            int r10 = r1.f12190G
            java.lang.String r11 = "aPosition"
            int r13 = android.opengl.GLES20.glGetAttribLocation(r10, r11)
            java.nio.FloatBuffer r10 = r1.f12192J
            r15 = 5126(0x1406, float:7.183E-42)
            r16 = 0
            r14 = 3
            r17 = 12
            r18 = r10
            android.opengl.GLES20.glVertexAttribPointer(r13, r14, r15, r16, r17, r18)
            java.lang.String r10 = "vertexAttribPointer"
            e(r10)
            android.opengl.GLES20.glEnableVertexAttribArray(r13)
            java.lang.String r10 = "enableVertexAttribArray"
            e(r10)
            int[] r10 = new int[r4]
            android.opengl.GLES20.glGenTextures(r4, r10, r7)
            java.lang.String r11 = "genTextures"
            e(r11)
            r10 = r10[r7]
            r11 = 36197(0x8d65, float:5.0723E-41)
            android.opengl.GLES20.glBindTexture(r11, r10)
            java.lang.String r13 = "bindTextures"
            e(r13)
            r13 = 10240(0x2800, float:1.4349E-41)
            r14 = 9729(0x2601, float:1.3633E-41)
            android.opengl.GLES20.glTexParameteri(r11, r13, r14)
            java.lang.String r13 = "texParameteri"
            e(r13)
            r13 = 10241(0x2801, float:1.435E-41)
            android.opengl.GLES20.glTexParameteri(r11, r13, r14)
            java.lang.String r13 = "texParameteri"
            e(r13)
            r13 = 10242(0x2802, float:1.4352E-41)
            r14 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r11, r13, r14)
            java.lang.String r13 = "texParameteri"
            e(r13)
            r13 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r11, r13, r14)
            java.lang.String r11 = "texParameteri"
            e(r11)
            int r11 = r1.f12190G
            java.lang.String r13 = "uVMat"
            int r11 = android.opengl.GLES20.glGetUniformLocation(r11, r13)
            r1.f12191H = r11
            r13 = 9
            float[] r13 = new float[r13]
            r13 = {1065353216, 0, 0, 0, 1065353216, 0, 0, 0, 1065353216} // fill-array
            android.opengl.GLES20.glUniformMatrix3fv(r11, r4, r7, r13, r7)
            int r11 = r1.f12190G
            if (r2 == 0) goto L_0x037e
            if (r11 != 0) goto L_0x01c9
            goto L_0x037e
        L_0x01c9:
            android.graphics.SurfaceTexture r2 = new android.graphics.SurfaceTexture
            r2.<init>(r10)
            r1.E = r2
            r2.setOnFrameAvailableListener(r1)
            java.util.concurrent.CountDownLatch r2 = r1.f12193K
            r2.countDown()
            com.google.android.gms.internal.ads.Td r2 = r1.f12201r
            com.google.android.gms.internal.ads.mt r10 = r2.f11977g
            if (r10 == 0) goto L_0x01df
            goto L_0x0210
        L_0x01df:
            android.hardware.SensorManager r10 = r2.f11971a
            android.hardware.Sensor r0 = r10.getDefaultSensor(r0)
            if (r0 != 0) goto L_0x01ed
            java.lang.String r0 = "No Sensor of TYPE_ROTATION_VECTOR"
            Q1.j.f(r0)
            goto L_0x0210
        L_0x01ed:
            android.os.HandlerThread r11 = new android.os.HandlerThread
            java.lang.String r13 = "OrientationMonitor"
            r11.<init>(r13)
            r11.start()
            com.google.android.gms.internal.ads.mt r13 = new com.google.android.gms.internal.ads.mt
            android.os.Looper r11 = r11.getLooper()
            r13.<init>(r11, r7)
            r2.f11977g = r13
            boolean r0 = r10.registerListener(r2, r0, r7, r13)
            if (r0 != 0) goto L_0x0210
            java.lang.String r0 = "SensorManager.registerListener failed."
            Q1.j.f(r0)
            r2.b()
        L_0x0210:
            r1.f12199Q = r4     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
        L_0x0212:
            boolean r0 = r1.f12200R     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            if (r0 == 0) goto L_0x0218
            goto L_0x035e
        L_0x0218:
            int r0 = r1.I     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            if (r0 <= 0) goto L_0x022b
            android.graphics.SurfaceTexture r0 = r1.E     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r0.updateTexImage()     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r0 = r1.I     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r0 = r0 + -1
            r1.I = r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            goto L_0x0218
        L_0x0228:
            r0 = move-exception
            goto L_0x0348
        L_0x022b:
            com.google.android.gms.internal.ads.Td r0 = r1.f12201r     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r2 = r1.f12202s     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            boolean r0 = r0.c(r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r2 = -1077342245(0xffffffffbfc90fdb, float:-1.5707964)
            r10 = 5
            if (r0 == 0) goto L_0x0295
            float r0 = r1.f12209z     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            boolean r0 = java.lang.Float.isNaN(r0)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            if (r0 == 0) goto L_0x028a
            float[] r0 = r1.f12202s     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r11 = new float[r6]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r11 = {0, 1065353216, 0} // fill-array     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r13 = r0[r7]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r14 = r11[r7]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r13 = r13 * r14
            r15 = r0[r4]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r11 = r11[r4]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r15 = r15 * r11
            float r15 = r15 + r13
            r13 = r0[r5]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r13 = r13 * r9
            float r13 = r13 + r15
            r15 = r0[r6]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r15 = r15 * r14
            r16 = r0[r3]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r16 = r16 * r11
            float r15 = r15 + r16
            r16 = r0[r10]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r16 = r16 * r9
            float r16 = r16 + r15
            r15 = 6
            r15 = r0[r15]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r15 = r15 * r14
            r14 = 7
            r14 = r0[r14]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r14 = r14 * r11
            float r15 = r15 + r14
            r0 = r0[r8]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = r0 * r9
            float r0 = r0 + r15
            float[] r11 = new float[r6]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r11[r7] = r13     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r11[r4] = r16     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r11[r5] = r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r0 = r11[r4]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            double r13 = (double) r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r0 = r11[r7]     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            double r5 = (double) r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            double r5 = java.lang.Math.atan2(r13, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = (float) r5     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = r0 + r2
            float r0 = -r0
            r1.f12209z = r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
        L_0x028a:
            float[] r0 = r1.f12207x     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r2 = r1.f12209z     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r5 = r1.f12185A     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r2 = r2 + r5
            h(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            goto L_0x02a1
        L_0x0295:
            float[] r0 = r1.f12202s     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            g(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r0 = r1.f12207x     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r2 = r1.f12185A     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            h(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
        L_0x02a1:
            float[] r0 = r1.f12203t     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r2 = 1070141403(0x3fc90fdb, float:1.5707964)
            g(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r0 = r1.f12204u     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r2 = r1.f12207x     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r5 = r1.f12203t     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            f(r0, r2, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r0 = r1.f12205v     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r2 = r1.f12202s     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r5 = r1.f12204u     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            f(r0, r2, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r0 = r1.f12206w     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r2 = r1.f12186B     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            g(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r0 = r1.f12208y     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r2 = r1.f12206w     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r5 = r1.f12205v     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            f(r0, r2, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r0 = r1.f12191H     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float[] r2 = r1.f12208y     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            android.opengl.GLES20.glUniformMatrix3fv(r0, r4, r7, r2, r7)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            android.opengl.GLES20.glDrawArrays(r10, r7, r3)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            java.lang.String r0 = "drawArrays"
            e(r0)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            android.opengl.GLES20.glFinish()     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            javax.microedition.khronos.egl.EGL10 r0 = r1.f12195M     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            javax.microedition.khronos.egl.EGLDisplay r2 = r1.f12196N     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            javax.microedition.khronos.egl.EGLSurface r5 = r1.f12198P     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r0.eglSwapBuffers(r2, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            boolean r0 = r1.f12199Q     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            if (r0 == 0) goto L_0x032a
            int r0 = r1.f12188D     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r2 = r1.f12187C     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            android.opengl.GLES20.glViewport(r7, r7, r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            java.lang.String r0 = "viewport"
            e(r0)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r0 = r1.f12190G     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            java.lang.String r2 = "uFOVx"
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r2)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r2 = r1.f12190G     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            java.lang.String r5 = "uFOVy"
            int r2 = android.opengl.GLES20.glGetUniformLocation(r2, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r5 = r1.f12188D     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r6 = r1.f12187C     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            r10 = 1063216883(0x3f5f66f3, float:0.87266463)
            if (r5 <= r6) goto L_0x031e
            android.opengl.GLES20.glUniform1f(r0, r10)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            int r0 = r1.f12187C     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = (float) r0     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = r0 * r10
            int r5 = r1.f12188D     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r5 = (float) r5     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r0 = r0 / r5
            android.opengl.GLES20.glUniform1f(r2, r0)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            goto L_0x0328
        L_0x031e:
            float r5 = (float) r5     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r5 = r5 * r10
            float r6 = (float) r6     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            float r5 = r5 / r6
            android.opengl.GLES20.glUniform1f(r0, r5)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
            android.opengl.GLES20.glUniform1f(r2, r10)     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
        L_0x0328:
            r1.f12199Q = r7     // Catch:{ IllegalStateException -> 0x0359, all -> 0x0228 }
        L_0x032a:
            java.lang.Object r2 = r1.f12194L     // Catch:{ InterruptedException -> 0x0342 }
            monitor-enter(r2)     // Catch:{ InterruptedException -> 0x0342 }
            boolean r0 = r1.f12200R     // Catch:{ all -> 0x033f }
            if (r0 != 0) goto L_0x0341
            boolean r0 = r1.f12199Q     // Catch:{ all -> 0x033f }
            if (r0 != 0) goto L_0x0341
            int r0 = r1.I     // Catch:{ all -> 0x033f }
            if (r0 != 0) goto L_0x0341
            java.lang.Object r0 = r1.f12194L     // Catch:{ all -> 0x033f }
            r0.wait()     // Catch:{ all -> 0x033f }
            goto L_0x0341
        L_0x033f:
            r0 = move-exception
            goto L_0x0346
        L_0x0341:
            monitor-exit(r2)     // Catch:{ all -> 0x033f }
        L_0x0342:
            r5 = 2
            r6 = 3
            goto L_0x0212
        L_0x0346:
            monitor-exit(r2)     // Catch:{ all -> 0x033f }
            throw r0     // Catch:{ InterruptedException -> 0x0342 }
        L_0x0348:
            java.lang.String r2 = "SphericalVideoProcessor died."
            Q1.j.g(r2, r0)     // Catch:{ all -> 0x0357 }
            L1.m r2 = L1.m.f2706B     // Catch:{ all -> 0x0357 }
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g     // Catch:{ all -> 0x0357 }
            java.lang.String r3 = "SphericalVideoProcessor.run.2"
            r2.h(r3, r0)     // Catch:{ all -> 0x0357 }
            goto L_0x035e
        L_0x0357:
            r0 = move-exception
            goto L_0x036e
        L_0x0359:
            java.lang.String r0 = "SphericalVideoProcessor halted unexpectedly."
            Q1.j.i(r0)     // Catch:{ all -> 0x0357 }
        L_0x035e:
            com.google.android.gms.internal.ads.Td r0 = r1.f12201r
            r0.b()
            android.graphics.SurfaceTexture r0 = r1.E
            r0.setOnFrameAvailableListener(r12)
            r1.E = r12
            r1.d()
            return
        L_0x036e:
            com.google.android.gms.internal.ads.Td r2 = r1.f12201r
            r2.b()
            android.graphics.SurfaceTexture r2 = r1.E
            r2.setOnFrameAvailableListener(r12)
            r1.E = r12
            r1.d()
            throw r0
        L_0x037e:
            javax.microedition.khronos.egl.EGL10 r0 = r1.f12195M
            int r0 = r0.eglGetError()
            java.lang.String r0 = android.opengl.GLUtils.getEGLErrorString(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "EGL initialization failed: "
            java.lang.String r0 = r2.concat(r0)
            Q1.j.f(r0)
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>(r0)
            java.lang.String r0 = "SphericalVideoProcessor.run.1"
            r2.h(r0, r3)
            r1.d()
            java.util.concurrent.CountDownLatch r0 = r1.f12193K
            r0.countDown()
            return
        L_0x03ac:
            java.lang.String r0 = "SphericalVideoProcessor started with no output texture."
            Q1.j.f(r0)
            java.util.concurrent.CountDownLatch r0 = r1.f12193K
            r0.countDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0836Ud.run():void");
    }
}

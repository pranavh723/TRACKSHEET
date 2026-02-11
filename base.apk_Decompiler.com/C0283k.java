package O4;

import B1.f;
import G2.i;
import G2.r;
import M4.C0180c;
import M4.C0184g;
import M4.Z;
import M4.b0;
import M4.k0;
import N0.h;
import W3.k;
import W5.b;
import X3.l;
import com.google.android.gms.internal.ads.C1285jD;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import w4.C2801C;

/* renamed from: O4.k  reason: case insensitive filesystem */
public final class C0283k extends X {

    /* renamed from: a  reason: collision with root package name */
    public final A f4158a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f4159b = new AtomicInteger(-2147483647);

    /* renamed from: c  reason: collision with root package name */
    public volatile k0 f4160c;

    /* renamed from: d  reason: collision with root package name */
    public k0 f4161d;

    /* renamed from: e  reason: collision with root package name */
    public k0 f4162e;

    /* renamed from: f  reason: collision with root package name */
    public final h f4163f = new h(this);

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0286l f4164g;

    public C0283k(C0286l lVar, A a6, String str) {
        this.f4164g = lVar;
        C2801C.i("delegate", a6);
        this.f4158a = a6;
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(O4.C0283k r3) {
        /*
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f4159b     // Catch:{ all -> 0x000b }
            int r0 = r0.get()     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x000d
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r0 = move-exception
            goto L_0x0022
        L_0x000d:
            M4.k0 r0 = r3.f4161d     // Catch:{ all -> 0x000b }
            M4.k0 r1 = r3.f4162e     // Catch:{ all -> 0x000b }
            r2 = 0
            r3.f4161d = r2     // Catch:{ all -> 0x000b }
            r3.f4162e = r2     // Catch:{ all -> 0x000b }
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x001c
            super.d(r0)
        L_0x001c:
            if (r1 == 0) goto L_0x0021
            super.f(r1)
        L_0x0021:
            return
        L_0x0022:
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0283k.h(O4.k):void");
    }

    /*  JADX ERROR: IF instruction can be used only in fallback mode
        jadx.core.utils.exceptions.CodegenException: IF instruction can be used only in fallback mode
        	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:579)
        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:485)
        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:311)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:68)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
        	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(RegionGen.java:260)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:70)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.util.ArrayList.forEach(ArrayList.java:1259)
        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
        	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
        	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
        	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
        	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
        	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
        */
    public final O4.C0309t b(M4.b0 r9, M4.Z r10, M4.C0180c r11, M4.C0184g[] r12) {
        /*
            r8 = this;
            W3.k r0 = r11.f3116c
            if (r0 != 0) goto L_0x000b
            O4.l r0 = r8.f4164g
            r0.getClass()
            r0 = 0
            goto L_0x0010
        L_0x000b:
            O4.l r1 = r8.f4164g
            r1.getClass()
        L_0x0010:
            if (r0 == 0) goto L_0x00b1
            O4.e1 r1 = new O4.e1
            O4.A r2 = r8.f4158a
            N0.h r6 = r8.f4163f
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.util.concurrent.atomic.AtomicInteger r9 = r8.f4159b
            int r9 = r9.incrementAndGet()
            if (r9 <= 0) goto L_0x0040
            N0.h r9 = r8.f4163f
            java.lang.Object r9 = r9.f3354r
            O4.k r9 = (O4.C0283k) r9
            java.util.concurrent.atomic.AtomicInteger r10 = r9.f4159b
            int r10 = r10.decrementAndGet()
            if (r10 != 0) goto L_0x0038
            h(r9)
        L_0x0038:
            O4.V r9 = new O4.V
            M4.k0 r10 = r8.f4160c
            r9.<init>(r10, r7)
            return r9
        L_0x0040:
            O4.l r9 = r8.f4164g     // Catch:{ all -> 0x0087 }
            O4.H0 r9 = r9.f4173s     // Catch:{ all -> 0x0087 }
            O3.b r9 = r0.f6472a     // Catch:{ all -> 0x0087 }
            monitor-enter(r9)     // Catch:{ all -> 0x0087 }
            f3.c r10 = new f3.c     // Catch:{ all -> 0x0083 }
            java.lang.String r11 = "auth is not available"
            r10.<init>(r11)     // Catch:{ all -> 0x0083 }
            G2.r r10 = W5.b.o(r10)     // Catch:{ all -> 0x0083 }
            monitor-exit(r9)     // Catch:{ all -> 0x0087 }
            O3.a r9 = r0.f6473b     // Catch:{ all -> 0x0087 }
            monitor-enter(r9)     // Catch:{ all -> 0x0087 }
            f3.c r11 = new f3.c     // Catch:{ all -> 0x007f }
            java.lang.String r12 = "AppCheck is not available"
            r11.<init>(r12)     // Catch:{ all -> 0x007f }
            G2.r r11 = W5.b.o(r11)     // Catch:{ all -> 0x007f }
            monitor-exit(r9)     // Catch:{ all -> 0x0087 }
            r9 = 2
            G2.i[] r9 = new G2.i[r9]     // Catch:{ all -> 0x0087 }
            r12 = 0
            r9[r12] = r10     // Catch:{ all -> 0x0087 }
            r12 = 1
            r9[r12] = r11     // Catch:{ all -> 0x0087 }
            java.util.List r9 = java.util.Arrays.asList(r9)     // Catch:{ all -> 0x0087 }
            G2.r r9 = W5.b.C(r9)     // Catch:{ all -> 0x0087 }
            o.a r12 = X3.l.f6733b     // Catch:{ all -> 0x0087 }
            B1.f r0 = new B1.f     // Catch:{ all -> 0x0087 }
            r2 = 6
            r0.<init>(r10, r1, r11, r2)     // Catch:{ all -> 0x0087 }
            r9.c(r12, r0)     // Catch:{ all -> 0x0087 }
            goto L_0x0098
        L_0x007f:
            r0 = move-exception
            r10 = r0
            monitor-exit(r9)     // Catch:{ all -> 0x007f }
            throw r10     // Catch:{ all -> 0x0087 }
        L_0x0083:
            r0 = move-exception
            r10 = r0
            monitor-exit(r9)     // Catch:{ all -> 0x0083 }
            throw r10     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r0 = move-exception
            r9 = r0
            M4.k0 r10 = M4.k0.j
            java.lang.String r11 = "Credentials should use fail() instead of throwing exceptions"
            M4.k0 r10 = r10.g(r11)
            M4.k0 r9 = r10.f(r9)
            r1.a(r9)
        L_0x0098:
            java.lang.Object r9 = r1.f4112h
            monitor-enter(r9)
            O4.t r10 = r1.f4113i     // Catch:{ all -> 0x00aa }
            if (r10 != 0) goto L_0x00ad
            O4.O r10 = new O4.O     // Catch:{ all -> 0x00aa }
            r10.<init>()     // Catch:{ all -> 0x00aa }
            r1.f4114k = r10     // Catch:{ all -> 0x00aa }
            r1.f4113i = r10     // Catch:{ all -> 0x00aa }
            monitor-exit(r9)     // Catch:{ all -> 0x00aa }
            goto L_0x00ae
        L_0x00aa:
            r0 = move-exception
            r10 = r0
            goto L_0x00af
        L_0x00ad:
            monitor-exit(r9)     // Catch:{ all -> 0x00aa }
        L_0x00ae:
            return r10
        L_0x00af:
            monitor-exit(r9)     // Catch:{ all -> 0x00aa }
            throw r10
        L_0x00b1:
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            java.util.concurrent.atomic.AtomicInteger r9 = r8.f4159b
            int r9 = r9.get()
            if (r9 < 0) goto L_0x00c5
            O4.V r9 = new O4.V
            M4.k0 r10 = r8.f4160c
            r9.<init>(r10, r7)
            return r9
        L_0x00c5:
            O4.A r9 = r8.f4158a
            O4.t r9 = r9.b(r3, r4, r5, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0283k.b(M4.b0, M4.Z, M4.c, M4.g[]):O4.t");
    }

    public final void d(k0 k0Var) {
        C2801C.i("status", k0Var);
        synchronized (this) {
            try {
                if (this.f4159b.get() < 0) {
                    this.f4160c = k0Var;
                    this.f4159b.addAndGet(Integer.MAX_VALUE);
                    if (this.f4159b.get() != 0) {
                        this.f4161d = k0Var;
                    } else {
                        super.d(k0Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(k0 k0Var) {
        C2801C.i("status", k0Var);
        synchronized (this) {
            try {
                if (this.f4159b.get() < 0) {
                    this.f4160c = k0Var;
                    this.f4159b.addAndGet(Integer.MAX_VALUE);
                } else if (this.f4162e != null) {
                    return;
                }
                if (this.f4159b.get() != 0) {
                    this.f4162e = k0Var;
                } else {
                    super.f(k0Var);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final A g() {
        return this.f4158a;
    }
}

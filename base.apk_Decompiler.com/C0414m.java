package T;

import c5.C0686c;
import com.google.firebase.messaging.u;
import e5.C2254g;
import java.io.Serializable;
import java.util.Iterator;
import m5.l;

/* renamed from: T.m  reason: case insensitive filesystem */
public final class C0414m extends C2254g implements l {

    /* renamed from: r  reason: collision with root package name */
    public Object f5830r;

    /* renamed from: s  reason: collision with root package name */
    public Serializable f5831s;

    /* renamed from: t  reason: collision with root package name */
    public Object f5832t;

    /* renamed from: u  reason: collision with root package name */
    public Object f5833u;

    /* renamed from: v  reason: collision with root package name */
    public Iterator f5834v;

    /* renamed from: w  reason: collision with root package name */
    public int f5835w;

    /* renamed from: x  reason: collision with root package name */
    public int f5836x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ P f5837y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ u f5838z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0414m(P p6, u uVar, C0686c cVar) {
        super(1, cVar);
        this.f5837y = p6;
        this.f5838z = uVar;
    }

    public final C0686c create(C0686c cVar) {
        return new C0414m(this.f5837y, this.f5838z, cVar);
    }

    public final Object d(Object obj) {
        return ((C0414m) create((C0686c) obj)).invokeSuspend(Y4.l.f6971a);
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: n5.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: n5.p} */
    /* JADX WARNING: type inference failed for: r10v5, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bf A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r13.f5836x
            com.google.firebase.messaging.u r2 = r13.f5838z
            r3 = 4
            r4 = 3
            r5 = 2
            T.P r6 = r13.f5837y
            r7 = 1
            r8 = 0
            if (r1 == 0) goto L_0x0063
            if (r1 == r7) goto L_0x004f
            if (r1 == r5) goto L_0x0039
            if (r1 == r4) goto L_0x0028
            if (r1 != r3) goto L_0x0020
            int r0 = r13.f5835w
            java.lang.Object r1 = r13.f5830r
            w4.C2801C.A(r14)
            goto L_0x0101
        L_0x0020:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0028:
            java.lang.Object r1 = r13.f5832t
            F5.a r1 = (F5.a) r1
            java.io.Serializable r2 = r13.f5831s
            n5.p r2 = (n5.p) r2
            java.lang.Object r4 = r13.f5830r
            n5.n r4 = (n5.n) r4
            w4.C2801C.A(r14)
            goto L_0x00db
        L_0x0039:
            java.util.Iterator r1 = r13.f5834v
            java.lang.Object r9 = r13.f5833u
            T.l r9 = (T.C0413l) r9
            java.lang.Object r10 = r13.f5832t
            n5.p r10 = (n5.p) r10
            java.io.Serializable r11 = r13.f5831s
            n5.n r11 = (n5.n) r11
            java.lang.Object r12 = r13.f5830r
            F5.a r12 = (F5.a) r12
            w4.C2801C.A(r14)
            goto L_0x00a0
        L_0x004f:
            java.lang.Object r1 = r13.f5833u
            n5.p r1 = (n5.p) r1
            java.lang.Object r9 = r13.f5832t
            n5.p r9 = (n5.p) r9
            java.io.Serializable r10 = r13.f5831s
            n5.n r10 = (n5.n) r10
            java.lang.Object r11 = r13.f5830r
            F5.a r11 = (F5.a) r11
            w4.C2801C.A(r14)
            goto L_0x0087
        L_0x0063:
            w4.C2801C.A(r14)
            F5.e r11 = F5.f.a()
            n5.n r10 = new n5.n
            r10.<init>()
            n5.p r1 = new n5.p
            r1.<init>()
            r13.f5830r = r11
            r13.f5831s = r10
            r13.f5832t = r1
            r13.f5833u = r1
            r13.f5836x = r7
            java.lang.Object r14 = T.P.f(r6, r7, r13)
            if (r14 != r0) goto L_0x0086
            goto L_0x00fe
        L_0x0086:
            r9 = r1
        L_0x0087:
            T.d r14 = (T.C0405d) r14
            java.lang.Object r14 = r14.f5772b
            r1.f20840r = r14
            T.l r14 = new T.l
            r14.<init>(r11, r10, r9, r6)
            java.lang.Object r1 = r2.f18910u
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x00c3
            java.util.Iterator r1 = r1.iterator()
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r14
        L_0x00a0:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x00bf
            java.lang.Object r14 = r1.next()
            m5.p r14 = (m5.p) r14
            r13.f5830r = r12
            r13.f5831s = r11
            r13.f5832t = r10
            r13.f5833u = r9
            r13.f5834v = r1
            r13.f5836x = r5
            java.lang.Object r14 = r14.invoke(r9, r13)
            if (r14 != r0) goto L_0x00a0
            goto L_0x00fe
        L_0x00bf:
            r9 = r10
            r10 = r11
            r1 = r12
            goto L_0x00c4
        L_0x00c3:
            r1 = r11
        L_0x00c4:
            r2.f18910u = r8
            r13.f5830r = r10
            r13.f5831s = r9
            r13.f5832t = r1
            r13.f5833u = r8
            r13.f5834v = r8
            r13.f5836x = r4
            java.lang.Object r14 = r1.b(r13)
            if (r14 != r0) goto L_0x00d9
            goto L_0x00fe
        L_0x00d9:
            r2 = r9
            r4 = r10
        L_0x00db:
            r4.f20838r = r7     // Catch:{ all -> 0x010d }
            r1.a(r8)
            java.lang.Object r1 = r2.f20840r
            if (r1 == 0) goto L_0x00e9
            int r14 = r1.hashCode()
            goto L_0x00ea
        L_0x00e9:
            r14 = 0
        L_0x00ea:
            T.k0 r2 = r6.g()
            r13.f5830r = r1
            r13.f5831s = r8
            r13.f5832t = r8
            r13.f5835w = r14
            r13.f5836x = r3
            java.lang.Integer r2 = r2.a()
            if (r2 != r0) goto L_0x00ff
        L_0x00fe:
            return r0
        L_0x00ff:
            r0 = r14
            r14 = r2
        L_0x0101:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            T.d r2 = new T.d
            r2.<init>(r1, r0, r14)
            return r2
        L_0x010d:
            r14 = move-exception
            r1.a(r8)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C0414m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package w3;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: w3.l  reason: case insensitive filesystem */
public final class C2796l implements Closeable {

    /* renamed from: x  reason: collision with root package name */
    public static final Logger f22289x = Logger.getLogger(C2796l.class.getName());

    /* renamed from: r  reason: collision with root package name */
    public final RandomAccessFile f22290r;

    /* renamed from: s  reason: collision with root package name */
    public int f22291s;

    /* renamed from: t  reason: collision with root package name */
    public int f22292t;

    /* renamed from: u  reason: collision with root package name */
    public C2793i f22293u;

    /* renamed from: v  reason: collision with root package name */
    public C2793i f22294v;

    /* renamed from: w  reason: collision with root package name */
    public final byte[] f22295w;

    /* JADX INFO: finally extract failed */
    public C2796l(File file) {
        byte[] bArr = new byte[16];
        this.f22295w = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096);
                randomAccessFile.seek(0);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i6 = 0;
                for (int i7 = 0; i7 < 4; i7++) {
                    P(bArr2, i6, iArr[i7]);
                    i6 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f22290r = randomAccessFile2;
        randomAccessFile2.seek(0);
        randomAccessFile2.readFully(bArr);
        int t4 = t(0, bArr);
        this.f22291s = t4;
        if (((long) t4) <= randomAccessFile2.length()) {
            this.f22292t = t(4, bArr);
            int t6 = t(8, bArr);
            int t7 = t(12, bArr);
            this.f22293u = r(t6);
            this.f22294v = r(t7);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f22291s + ", Actual length: " + randomAccessFile2.length());
    }

    public static void P(byte[] bArr, int i6, int i7) {
        bArr[i6] = (byte) (i7 >> 24);
        bArr[i6 + 1] = (byte) (i7 >> 16);
        bArr[i6 + 2] = (byte) (i7 >> 8);
        bArr[i6 + 3] = (byte) i7;
    }

    public static int t(int i6, byte[] bArr) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    public final void B(byte[] bArr, int i6, int i7) {
        int F6 = F(i6);
        int i8 = F6 + i7;
        int i9 = this.f22291s;
        RandomAccessFile randomAccessFile = this.f22290r;
        if (i8 <= i9) {
            randomAccessFile.seek((long) F6);
            randomAccessFile.write(bArr, 0, i7);
            return;
        }
        int i10 = i9 - F6;
        randomAccessFile.seek((long) F6);
        randomAccessFile.write(bArr, 0, i10);
        randomAccessFile.seek(16);
        randomAccessFile.write(bArr, i10, i7 - i10);
    }

    public final int D() {
        if (this.f22292t == 0) {
            return 16;
        }
        C2793i iVar = this.f22294v;
        int i6 = iVar.f22284a;
        int i7 = this.f22293u.f22284a;
        if (i6 >= i7) {
            return (i6 - i7) + 4 + iVar.f22285b + 16;
        }
        return (((i6 + 4) + iVar.f22285b) + this.f22291s) - i7;
    }

    public final int F(int i6) {
        int i7 = this.f22291s;
        if (i6 < i7) {
            return i6;
        }
        return (i6 + 16) - i7;
    }

    public final void L(int i6, int i7, int i8, int i9) {
        int[] iArr = {i6, i7, i8, i9};
        byte[] bArr = this.f22295w;
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            P(bArr, i10, iArr[i11]);
            i10 += 4;
        }
        RandomAccessFile randomAccessFile = this.f22290r;
        randomAccessFile.seek(0);
        randomAccessFile.write(bArr);
    }

    public final void a(byte[] bArr) {
        int i6;
        int i7;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    b(length);
                    boolean p6 = p();
                    if (p6) {
                        i6 = 16;
                    } else {
                        C2793i iVar = this.f22294v;
                        i6 = F(iVar.f22284a + 4 + iVar.f22285b);
                    }
                    C2793i iVar2 = new C2793i(i6, length);
                    P(this.f22295w, 0, length);
                    B(this.f22295w, i6, 4);
                    B(bArr, i6 + 4, length);
                    if (p6) {
                        i7 = i6;
                    } else {
                        i7 = this.f22293u.f22284a;
                    }
                    L(this.f22291s, this.f22292t + 1, i7, i6);
                    this.f22294v = iVar2;
                    this.f22292t++;
                    if (p6) {
                        this.f22293u = iVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i6) {
        int i7 = i6 + 4;
        int D5 = this.f22291s - D();
        if (D5 < i7) {
            int i8 = this.f22291s;
            do {
                D5 += i8;
                i8 <<= 1;
            } while (D5 < i7);
            RandomAccessFile randomAccessFile = this.f22290r;
            randomAccessFile.setLength((long) i8);
            randomAccessFile.getChannel().force(true);
            C2793i iVar = this.f22294v;
            int F6 = F(iVar.f22284a + 4 + iVar.f22285b);
            if (F6 < this.f22293u.f22284a) {
                FileChannel channel = randomAccessFile.getChannel();
                channel.position((long) this.f22291s);
                long j = (long) (F6 - 4);
                if (channel.transferTo(16, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i9 = this.f22294v.f22284a;
            int i10 = this.f22293u.f22284a;
            if (i9 < i10) {
                int i11 = (this.f22291s + i9) - 16;
                L(i8, this.f22292t, i10, i11);
                this.f22294v = new C2793i(i11, this.f22294v.f22285b);
            } else {
                L(i8, this.f22292t, i10, i9);
            }
            this.f22291s = i8;
        }
    }

    public final synchronized void close() {
        this.f22290r.close();
    }

    public final synchronized void f(C2795k kVar) {
        int i6 = this.f22293u.f22284a;
        for (int i7 = 0; i7 < this.f22292t; i7++) {
            C2793i r6 = r(i6);
            kVar.a(new C2794j(this, r6), r6.f22285b);
            i6 = F(r6.f22284a + 4 + r6.f22285b);
        }
    }

    public final synchronized boolean p() {
        boolean z3;
        if (this.f22292t == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        return z3;
    }

    public final C2793i r(int i6) {
        if (i6 == 0) {
            return C2793i.f22283c;
        }
        RandomAccessFile randomAccessFile = this.f22290r;
        randomAccessFile.seek((long) i6);
        return new C2793i(i6, randomAccessFile.readInt());
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [H2.h, java.lang.Object, w3.k] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C2796l.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.f22291s);
        sb.append(", size=");
        sb.append(this.f22292t);
        sb.append(", first=");
        sb.append(this.f22293u);
        sb.append(", last=");
        sb.append(this.f22294v);
        sb.append(", element lengths=[");
        try {
            ? obj = new Object();
            obj.f2157s = sb;
            obj.f2156r = true;
            f(obj);
        } catch (IOException e4) {
            f22289x.log(Level.WARNING, "read error", e4);
        }
        sb.append("]]");
        return sb.toString();
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void u() {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.p()     // Catch:{ all -> 0x0065 }
            if (r0 != 0) goto L_0x0067
            int r0 = r6.f22292t     // Catch:{ all -> 0x0065 }
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L_0x0033
            monitor-enter(r6)     // Catch:{ all -> 0x0065 }
            r0 = 4096(0x1000, float:5.74E-42)
            r6.L(r0, r2, r2, r2)     // Catch:{ all -> 0x0030 }
            r6.f22292t = r2     // Catch:{ all -> 0x0030 }
            w3.i r2 = w3.C2793i.f22283c     // Catch:{ all -> 0x0030 }
            r6.f22293u = r2     // Catch:{ all -> 0x0030 }
            r6.f22294v = r2     // Catch:{ all -> 0x0030 }
            int r2 = r6.f22291s     // Catch:{ all -> 0x0030 }
            if (r2 <= r0) goto L_0x002c
            java.io.RandomAccessFile r2 = r6.f22290r     // Catch:{ all -> 0x0030 }
            long r3 = (long) r0     // Catch:{ all -> 0x0030 }
            r2.setLength(r3)     // Catch:{ all -> 0x0030 }
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch:{ all -> 0x0030 }
            r2.force(r1)     // Catch:{ all -> 0x0030 }
        L_0x002c:
            r6.f22291s = r0     // Catch:{ all -> 0x0030 }
            monitor-exit(r6)     // Catch:{ all -> 0x0065 }
            goto L_0x0063
        L_0x0030:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0030 }
            throw r0     // Catch:{ all -> 0x0065 }
        L_0x0033:
            w3.i r0 = r6.f22293u     // Catch:{ all -> 0x0065 }
            int r3 = r0.f22284a     // Catch:{ all -> 0x0065 }
            r4 = 4
            int r3 = r3 + r4
            int r0 = r0.f22285b     // Catch:{ all -> 0x0065 }
            int r3 = r3 + r0
            int r0 = r6.F(r3)     // Catch:{ all -> 0x0065 }
            byte[] r3 = r6.f22295w     // Catch:{ all -> 0x0065 }
            r6.y(r0, r2, r4, r3)     // Catch:{ all -> 0x0065 }
            byte[] r3 = r6.f22295w     // Catch:{ all -> 0x0065 }
            int r2 = t(r2, r3)     // Catch:{ all -> 0x0065 }
            int r3 = r6.f22291s     // Catch:{ all -> 0x0065 }
            int r4 = r6.f22292t     // Catch:{ all -> 0x0065 }
            int r4 = r4 - r1
            w3.i r5 = r6.f22294v     // Catch:{ all -> 0x0065 }
            int r5 = r5.f22284a     // Catch:{ all -> 0x0065 }
            r6.L(r3, r4, r0, r5)     // Catch:{ all -> 0x0065 }
            int r3 = r6.f22292t     // Catch:{ all -> 0x0065 }
            int r3 = r3 - r1
            r6.f22292t = r3     // Catch:{ all -> 0x0065 }
            w3.i r1 = new w3.i     // Catch:{ all -> 0x0065 }
            r1.<init>(r0, r2)     // Catch:{ all -> 0x0065 }
            r6.f22293u = r1     // Catch:{ all -> 0x0065 }
        L_0x0063:
            monitor-exit(r6)
            return
        L_0x0065:
            r0 = move-exception
            goto L_0x006d
        L_0x0067:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch:{ all -> 0x0065 }
            r0.<init>()     // Catch:{ all -> 0x0065 }
            throw r0     // Catch:{ all -> 0x0065 }
        L_0x006d:
            monitor-exit(r6)     // Catch:{ all -> 0x0065 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.C2796l.u():void");
    }

    public final void y(int i6, int i7, int i8, byte[] bArr) {
        int F6 = F(i6);
        int i9 = F6 + i8;
        int i10 = this.f22291s;
        RandomAccessFile randomAccessFile = this.f22290r;
        if (i9 <= i10) {
            randomAccessFile.seek((long) F6);
            randomAccessFile.readFully(bArr, i7, i8);
            return;
        }
        int i11 = i10 - F6;
        randomAccessFile.seek((long) F6);
        randomAccessFile.readFully(bArr, i7, i11);
        randomAccessFile.seek(16);
        randomAccessFile.readFully(bArr, i7 + i11, i8 - i11);
    }
}

package u3;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: u3.d  reason: case insensitive filesystem */
public final class C2689d {

    /* renamed from: b  reason: collision with root package name */
    public static final String f21729b = C2691f.h(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicLong f21730c = new AtomicLong(0);

    /* renamed from: a  reason: collision with root package name */
    public final String f21731a;

    public C2689d() {
        long time = new Date().getTime();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) (time / 1000));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        byte[] array = allocate.array();
        byte b6 = array[0];
        byte b7 = array[1];
        byte b8 = array[2];
        byte b9 = array[3];
        byte[] a6 = a(time % 1000);
        byte b10 = a6[0];
        byte b11 = a6[1];
        byte[] a7 = a(f21730c.incrementAndGet());
        byte b12 = a7[0];
        byte b13 = a7[1];
        byte[] a8 = a((long) Integer.valueOf(Process.myPid()).shortValue());
        String e4 = C2691f.e(new byte[]{b6, b7, b8, b9, b10, b11, b12, b13, a8[0], a8[1]});
        Locale locale = Locale.US;
        this.f21731a = String.format(locale, "%s%s%s%s", new Object[]{e4.substring(0, 12), e4.substring(12, 16), e4.subSequence(16, 20), f21729b.substring(0, 12)}).toUpperCase(locale);
    }

    public static byte[] a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) ((int) j));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public final String toString() {
        return this.f21731a;
    }
}

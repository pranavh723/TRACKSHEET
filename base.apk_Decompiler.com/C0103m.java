package C;

import android.media.AudioAttributes;

/* renamed from: C.m  reason: case insensitive filesystem */
public abstract class C0103m {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i6) {
        return builder.setContentType(i6);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i6) {
        return builder.setUsage(i6);
    }
}

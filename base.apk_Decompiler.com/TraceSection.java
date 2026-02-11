package io.flutter.util;

import P5.d;
import android.os.Trace;

public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(String str) {
        Trace.beginSection(d.F(cropSectionName(str)));
    }

    public static void beginAsyncSection(String str, int i6) {
        d.b(cropSectionName(str), i6);
    }

    private static String cropSectionName(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void end() {
        Trace.endSection();
    }

    public static void endAsyncSection(String str, int i6) {
        d.m(cropSectionName(str), i6);
    }

    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    public void close() {
        end();
    }
}

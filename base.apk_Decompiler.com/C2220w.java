package com.google.protobuf;

/* renamed from: com.google.protobuf.w  reason: case insensitive filesystem */
public abstract class C2220w {

    /* renamed from: a  reason: collision with root package name */
    public static final C2219v f19128a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C2219v f19129b;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.protobuf.v] */
    static {
        C2219v vVar;
        try {
            vVar = (C2219v) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            vVar = null;
        }
        f19129b = vVar;
    }
}

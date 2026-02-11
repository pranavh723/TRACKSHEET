package p1;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: p1.b  reason: case insensitive filesystem */
public final class C2571b implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f21125a;

    public C2571b(String str) {
        this.f21125a = str;
    }

    public final boolean accept(File file, String str) {
        return str.startsWith(this.f21125a);
    }
}

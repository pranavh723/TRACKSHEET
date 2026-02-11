package B5;

import A5.C0007h;
import java.util.concurrent.CancellationException;

/* renamed from: B5.a  reason: case insensitive filesystem */
public final class C0090a extends CancellationException {

    /* renamed from: r  reason: collision with root package name */
    public final transient C0007h f1453r;

    public C0090a(C0007h hVar) {
        super("Flow was aborted, no more elements needed");
        this.f1453r = hVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}

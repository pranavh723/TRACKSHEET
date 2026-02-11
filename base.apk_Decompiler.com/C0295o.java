package O4;

import M4.C0181d;
import M4.C0201y;
import M4.C0202z;
import M4.D;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.o  reason: case insensitive filesystem */
public final class C0295o {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f4196c = Logger.getLogger(C0181d.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final Object f4197a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final D f4198b;

    public C0295o(D d6, long j, String str) {
        C2801C.i("description", str);
        this.f4198b = d6;
        String concat = str.concat(" created");
        C0201y yVar = C0201y.f3234r;
        C2801C.i("description", concat);
        b(new C0202z(concat, yVar, j, (C0304r0) null));
    }

    public static void a(D d6, Level level, String str) {
        Logger logger = f4196c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + d6 + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void b(C0202z zVar) {
        Level level;
        int ordinal = zVar.f3239b.ordinal();
        if (ordinal == 2) {
            level = Level.FINER;
        } else if (ordinal != 3) {
            level = Level.FINEST;
        } else {
            level = Level.FINE;
        }
        synchronized (this.f4197a) {
        }
        a(this.f4198b, level, zVar.f3238a);
    }
}

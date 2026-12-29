package local.fqstart;

import android.os.Process;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public final class Entry implements IXposedHookLoadPackage {
    static void log(String message) {
        XposedBridge.log("FQStart2 pid=" + Process.myPid() + " " + message);
    }

    @Override
    public void handleLoadPackage(LoadPackageParam param) {
        if (!"com.dragon.read".equals(param.packageName) || Process.myUid() < 100000) return;
        try {
            log("load " + param.processName);
            Class<?> cls = Class.forName("com.dragon.read.social.base.CommunityModule", false, param.classLoader);
            Field names = cls.getDeclaredField("c");
            names.setAccessible(true);
            Method method = cls.getDeclaredMethod("b", int.class);
            if (method.getReturnType() != boolean.class || !Modifier.isStatic(names.getModifiers())) {
                log("unsupported");
                return;
            }
            XposedBridge.hookMethod(method, new XC_MethodHook() {
                private final AtomicInteger seen = new AtomicInteger();
                @Override
                protected void afterHookedMethod(MethodHookParam p) throws Throwable {
                    if (p.hasThrowable()) return;
                    int id = (Integer) p.args[0];
                    if (id != 25 && (id < 2 || id > 5)) return;
                    Object mapping = names.get(null);
                    if (!(mapping instanceof Map)) return;
                    boolean target = Pair.target(id, ((Map<?, ?>) mapping).get(id));
                    boolean wasOff = Boolean.FALSE.equals(p.getResult());
                    if (target && wasOff) p.setResult(Boolean.TRUE);
                    int bit = 1 << (id == 25 ? 0 : id);
                    if (!wasOff) bit <<= 8;
                    int old = seen.get();
                    if ((old & bit) == 0 && seen.compareAndSet(old, old | bit)) {
                        log("id=" + id + (target ? (wasOff ? " enabled" : " already on") : " mapping mismatch"));
                    }
                }
            });
            log("hook ready");
        } catch (Throwable error) {
            log("failed " + error.getClass().getName());
        }
    }
}

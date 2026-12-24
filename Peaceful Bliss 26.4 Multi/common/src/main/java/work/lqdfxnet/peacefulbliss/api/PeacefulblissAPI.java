package work.lqdfxnet.peacefulbliss.api;

import java.lang.reflect.InvocationTargetException;

public class PeacefulblissAPI {

    public static final String MOD_ID = "peacefulbliss";

    private static final InternalMethods __internalMethods;

    static {
        try {
            __internalMethods = (InternalMethods) Class.forName("work.lqdfxnet.peacefulbliss.InternalMethodsImpl").getConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}

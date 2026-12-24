package work.lqdfxnet.peacefulbliss.api.client;

import java.lang.reflect.InvocationTargetException;

public class PeacefulblissClientAPI {

    private static final InternalClientMethods __internalMethods;

    static {
        try {
            __internalMethods = (InternalClientMethods) Class.forName("work.lqdfxnet.peacefulbliss.client.InternalClientMethodsImpl").getConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}

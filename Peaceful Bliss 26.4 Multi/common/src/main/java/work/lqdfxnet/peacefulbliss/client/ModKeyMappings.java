package work.lqdfxnet.peacefulbliss.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.blay09.mods.kuma.api.InputBinding;
import net.blay09.mods.kuma.api.Kuma;
import net.blay09.mods.kuma.api.ManagedKeyMapping;
import work.lqdfxnet.peacefulbliss.Peacefulbliss;

import static work.lqdfxnet.peacefulbliss.Peacefulbliss.id;

public class ModKeyMappings {

    public static ManagedKeyMapping yourKey;

    public static void initialize() {
        yourKey = Kuma.createKeyMapping(id("your_key"))
                .withDefault(InputBinding.key(InputConstants.KEY_B))
                .handleScreenInput(event -> {
                    Peacefulbliss.logger.info("B was pressed - " + Peacefulbliss.MOD_ID);
                    return true;
                })
                .build();
    }
}

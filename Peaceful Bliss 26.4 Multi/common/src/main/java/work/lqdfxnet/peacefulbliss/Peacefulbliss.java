package work.lqdfxnet.peacefulbliss;

import net.blay09.mods.balm.Balm;
import net.minecraft.resources.Identifier;
import net.blay09.mods.balm.core.BalmRegistrars;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import work.lqdfxnet.peacefulbliss.block.ModBlocks;
import work.lqdfxnet.peacefulbliss.item.ModItems;

public class Peacefulbliss {

    public static final Logger logger = LoggerFactory.getLogger(Peacefulbliss.class);

    public static final String MOD_ID = "peacefulbliss";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static PeacefulblissConfig config() {
        return Balm.config().getActiveConfig(PeacefulblissConfig.class);
    }

    public static void initialize(BalmRegistrars registrars) {
        Balm.config().registerConfig(PeacefulblissConfig.class);

        registrars.blocks(ModBlocks::initialize);
        registrars.items(ModItems::initialize);
        registrars.creativeModeTabs(ModItems::initialize);
    }

}

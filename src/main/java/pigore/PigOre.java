package pigore;

import pigore.block.ModBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(PigOre.MODID)
public class PigOre {
    public static final String MODID = "pigore";

    public PigOre(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.PIG_ORE);
            event.accept(ModBlocks.DEEPSLATE_PIG_ORE);
        }
    }
}

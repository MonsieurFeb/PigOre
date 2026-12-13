package pigore.block;

import pigore.PigOre;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(PigOre.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PigOre.MODID);

    // Характеристики блоков
    public static final DeferredBlock<PigOreBlock> PIG_ORE = BLOCKS.register("pig_ore",
            () -> new PigOreBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0F, 3.0F) // Прочность как у железной руды
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<PigOreBlock> DEEPSLATE_PIG_ORE = BLOCKS.register("deepslate_pig_ore",
            () -> new PigOreBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(4.5F, 3.0F)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()));

    static {
        ITEMS.register("pig_ore", () -> new BlockItem(PIG_ORE.get(), new Item.Properties()));
        ITEMS.register("deepslate_pig_ore", () -> new BlockItem(DEEPSLATE_PIG_ORE.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }
}

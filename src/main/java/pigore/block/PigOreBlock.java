package pigore.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PigOreBlock extends Block {
    public PigOreBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void playerDestroy(@NotNull Level level, @NotNull Player player, @NotNull BlockPos pos, @NotNull BlockState state, @Nullable BlockEntity blockEntity, @NotNull ItemStack tool) {
        super.playerDestroy(level, player, pos, state, blockEntity, tool);

        // Проверяем, что код выполняется на сервере и инструмент — кирка
        if (!level.isClientSide && tool.is(ItemTags.PICKAXES)) {
            // Получаем уровень зачарования "Шёлковое касание" на инструменте
            var silkTouchHolder = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.SILK_TOUCH);
            int silkTouchLevel = tool.getEnchantmentLevel(silkTouchHolder);

            // Спавним свинью только если НЕТ Шёлкового касания
            if (silkTouchLevel == 0) {
                Pig pig = EntityType.PIG.create(level);
                if (pig != null) {
                    pig.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level.random.nextFloat() * 360F, 0.0F);
                    level.addFreshEntity(pig);
                }
            }
        }
    }
}

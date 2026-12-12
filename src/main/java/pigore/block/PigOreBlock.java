package pigore.block;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags; // Импорт тегов предметов
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class PigOreBlock extends Block {
    public PigOreBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        super.playerDestroy(level, player, pos, state, blockEntity, tool);

        // Проверяем, что код выполняется на сервере и инструмент — кирка
        if (!level.isClientSide && tool.is(ItemTags.PICKAXES)) {
            Pig pig = EntityType.PIG.create(level);
            if (pig != null) {
                // Спавним свинью в центре сломанного блока
                pig.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level.random.nextFloat() * 360F, 0.0F);
                level.addFreshEntity(pig);
            }
        }
    }
}

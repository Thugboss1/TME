// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileClayconia extends SubTileFunctional
{
    private static final int COST = 80;
    private static final int RANGE = 5;
    private static final int RANGE_Y = 3;
    private static final int RANGE_MINI = 2;
    private static final int RANGE_Y_MINI = 1;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.ticksExisted % 5 == 0 && this.mana >= 80) {
            final BlockPos coords = this.getCoordsToPut();
            if (coords != null) {
                this.supertile.func_145831_w().func_175698_g(coords);
                if (ConfigHandler.blockBreakParticles) {
                    this.supertile.func_145831_w().func_175718_b(2001, coords, Block.func_176210_f(Blocks.field_150354_m.func_176223_P()));
                }
                final EntityItem item = new EntityItem(this.supertile.func_145831_w(), coords.func_177958_n() + 0.5, coords.func_177956_o() + 0.5, coords.func_177952_p() + 0.5, new ItemStack(Items.field_151119_aD));
                this.supertile.func_145831_w().func_72838_d((Entity)item);
                this.mana -= 80;
            }
        }
    }
    
    public BlockPos getCoordsToPut() {
        final List<BlockPos> possibleCoords = new ArrayList<BlockPos>();
        final int range = this.getRange();
        final int rangeY = this.getRangeY();
        for (int i = -range; i < range + 1; ++i) {
            for (int j = -rangeY; j < rangeY + 1; ++j) {
                for (int k = -range; k < range + 1; ++k) {
                    final BlockPos pos = this.supertile.func_174877_v().func_177982_a(i, j, k);
                    final Block block = this.supertile.func_145831_w().func_180495_p(pos).func_177230_c();
                    if (block == Blocks.field_150354_m) {
                        possibleCoords.add(pos);
                    }
                }
            }
        }
        if (possibleCoords.isEmpty()) {
            return null;
        }
        return possibleCoords.get(this.supertile.func_145831_w().field_73012_v.nextInt(possibleCoords.size()));
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), this.getRange());
    }
    
    public int getRange() {
        return 5;
    }
    
    public int getRangeY() {
        return 3;
    }
    
    @Override
    public int getColor() {
        return 8095634;
    }
    
    @Override
    public int getMaxMana() {
        return 640;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.clayconia;
    }
    
    public static class Mini extends SubTileClayconia
    {
        @Override
        public int getRange() {
            return 2;
        }
        
        @Override
        public int getRangeY() {
            return 1;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCake;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileKekimurus extends SubTileGenerating
{
    private static final int RANGE = 5;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        final int mana = 1800;
        if (this.getMaxMana() - this.mana >= mana && !this.supertile.func_145831_w().field_72995_K && this.ticksExisted % 80 == 0) {
            for (int i = 0; i < 11; ++i) {
                for (int j = 0; j < 11; ++j) {
                    for (int k = 0; k < 11; ++k) {
                        final BlockPos pos = this.supertile.func_174877_v().func_177982_a(i - 5, j - 5, k - 5);
                        final IBlockState state = this.supertile.func_145831_w().func_180495_p(pos);
                        final Block block = state.func_177230_c();
                        if (block instanceof BlockCake) {
                            final int nextSlicesEaten = (int)state.func_177229_b((IProperty)BlockCake.field_176589_a) + 1;
                            if (nextSlicesEaten > 6) {
                                this.supertile.func_145831_w().func_175698_g(pos);
                            }
                            else {
                                this.supertile.func_145831_w().func_180501_a(pos, state.func_177226_a((IProperty)BlockCake.field_176589_a, (Comparable)nextSlicesEaten), 3);
                            }
                            this.supertile.func_145831_w().func_175718_b(2001, pos, Block.func_176210_f(state));
                            this.supertile.func_145831_w().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), SoundEvents.field_187537_bA, SoundCategory.BLOCKS, 1.0f, 0.5f + (float)Math.random() * 0.5f);
                            this.mana += mana;
                            this.sync();
                            return;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.kekimurus;
    }
    
    @Override
    public int getColor() {
        return 9657640;
    }
    
    @Override
    public int getMaxMana() {
        return 9001;
    }
}

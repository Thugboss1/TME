// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileJadedAmaranthus extends SubTileFunctional
{
    private static final int COST = 100;
    final int RANGE = 4;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0) {
            return;
        }
        if (this.ticksExisted % 30 == 0 && this.mana >= 100) {
            BlockPos pos = new BlockPos(this.supertile.func_174877_v().func_177958_n() - 4 + this.supertile.func_145831_w().field_73012_v.nextInt(9), this.supertile.func_174877_v().func_177956_o() + 4, this.supertile.func_174877_v().func_177952_p() - 4 + this.supertile.func_145831_w().field_73012_v.nextInt(9));
            BlockPos up = pos.func_177984_a();
            for (int i = 0; i < 8; ++i) {
                final IBlockState stateAbove = this.supertile.func_145831_w().func_180495_p(up);
                final Block blockAbove = stateAbove.func_177230_c();
                if ((this.supertile.func_145831_w().func_175623_d(up) || blockAbove.func_176200_f((IBlockAccess)this.supertile.func_145831_w(), up)) && stateAbove.func_185904_a() != Material.field_151586_h && ModBlocks.flower.func_176196_c(this.supertile.func_145831_w(), up)) {
                    final EnumDyeColor color = EnumDyeColor.func_176764_b(this.supertile.func_145831_w().field_73012_v.nextInt(16));
                    final IBlockState state = ModBlocks.flower.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)color);
                    if (ConfigHandler.blockBreakParticles) {
                        this.supertile.func_145831_w().func_175718_b(2001, up, Block.func_176210_f(state));
                    }
                    this.supertile.func_145831_w().func_180501_a(up, state, 3);
                    this.mana -= 100;
                    this.sync();
                    break;
                }
                up = pos;
                pos = pos.func_177977_b();
            }
        }
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getColor() {
        return 9835139;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 4);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.jadedAmaranthus;
    }
    
    @Override
    public int getMaxMana() {
        return 100;
    }
}

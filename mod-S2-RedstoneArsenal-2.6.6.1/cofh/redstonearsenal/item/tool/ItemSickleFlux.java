// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

public class ItemSickleFlux extends ItemToolFlux
{
    public int radius;
    
    public ItemSickleFlux(final Item.ToolMaterial toolMaterial) {
        super(-2.6f, toolMaterial);
        this.radius = 3;
        this.addToolClass("sickle");
        this.damage = 4;
        this.damageCharged = 6;
        this.energyPerUseCharged = 1200;
        this.field_150914_c.add((Object)Blocks.field_150321_G);
        this.field_150914_c.add((Object)Blocks.field_150395_bd);
        this.field_150914_c.add((Object)Blocks.field_150362_t);
        this.field_150914_c.add((Object)Blocks.field_150361_u);
        this.effectiveMaterials.add((Object)Material.field_151584_j);
        this.effectiveMaterials.add((Object)Material.field_151585_k);
        this.effectiveMaterials.add((Object)Material.field_151582_l);
        this.effectiveMaterials.add((Object)Material.field_151569_G);
    }
    
    public ItemSickleFlux setRadius(final int radius) {
        this.radius = radius;
        return this;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (!this.canHarvestBlock(state, stack)) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            return false;
        }
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        boolean used = false;
        final int boost = this.isEmpowered(stack) ? 2 : 0;
        if (player.func_70093_af()) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            return false;
        }
        for (int i = x - (this.radius + boost); i <= x + (this.radius + boost); ++i) {
            for (int k = z - (this.radius + boost); k <= z + (this.radius + boost); ++k) {
                for (int j = y - boost; j <= y + boost; ++j) {
                    used |= this.harvestBlock(world, new BlockPos(i, j, k), player);
                }
            }
        }
        if (used && !player.field_71075_bZ.field_75098_d) {
            this.useEnergy(stack, false);
        }
        return true;
    }
}

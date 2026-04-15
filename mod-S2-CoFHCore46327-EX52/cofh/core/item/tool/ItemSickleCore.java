// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import cofh.core.init.CoreEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;

public class ItemSickleCore extends ItemToolCore implements IEnchantableItem
{
    protected int radius;
    
    public ItemSickleCore(final Item.ToolMaterial toolMaterial) {
        super(2.5f, -2.6f, toolMaterial);
        this.radius = 3;
        this.addToolClass("sickle");
        this.func_77656_e(toolMaterial.func_77997_a() * 4);
        this.field_150914_c.add((Object)Blocks.field_150321_G);
        this.field_150914_c.add((Object)Blocks.field_150395_bd);
        this.field_150914_c.add((Object)Blocks.field_150362_t);
        this.field_150914_c.add((Object)Blocks.field_150361_u);
        this.effectiveMaterials.add((Object)Material.field_151584_j);
        this.effectiveMaterials.add((Object)Material.field_151585_k);
        this.effectiveMaterials.add((Object)Material.field_151582_l);
        this.effectiveMaterials.add((Object)Material.field_151569_G);
    }
    
    public ItemSickleCore setRadius(final int radius) {
        this.radius = radius;
        return this;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (!this.canHarvestBlock(state, stack)) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return false;
        }
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        int used = 0;
        if (player.func_70093_af()) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return false;
        }
        for (int i = x - this.radius; i <= x + this.radius; ++i) {
            for (int k = z - this.radius; k <= z + this.radius; ++k) {
                if (this.harvestBlock(world, new BlockPos(i, y, k), player)) {
                    ++used;
                }
            }
        }
        if (used > 0 && !player.field_71075_bZ.field_75098_d) {
            stack.func_77972_a(used, (EntityLivingBase)player);
        }
        return false;
    }
    
    @Override
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.leech || enchantment == CoreEnchantments.vorpal;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;

public class ItemAxeFlux extends ItemToolFlux implements IEnchantableItem
{
    public ItemAxeFlux(final Item.ToolMaterial toolMaterial) {
        super(-2.8f, toolMaterial);
        this.addToolClass("axe");
        this.damage = 7;
        this.damageCharged = 6;
        this.energyPerUseCharged = 1600;
        this.field_150914_c.addAll((Collection)ItemAxe.field_150917_c);
        this.effectiveMaterials.add((Object)Material.field_151575_d);
        this.effectiveMaterials.add((Object)Material.field_151585_k);
        this.effectiveMaterials.add((Object)Material.field_151582_l);
        this.effectiveMaterials.add((Object)Material.field_151570_A);
        this.effectiveMaterials.add((Object)Material.field_151572_C);
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        return enchantment.field_77351_y.func_77557_a((Item)this) || enchantment.func_92089_a(new ItemStack(Items.field_151036_c));
    }
    
    public boolean canDisableShield(final ItemStack stack, final ItemStack shield, final EntityLivingBase entity, final EntityLivingBase attacker) {
        return true;
    }
    
    @Override
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return super.canEnchant(stack, enchantment) || enchantment == CoreEnchantments.leech || enchantment == CoreEnchantments.vorpal;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        Block block = state.func_177230_c();
        final float refStrength = state.func_185903_a(player, world, pos);
        if (refStrength != 0.0f) {
            if (this.isEmpowered(stack) && (block.isWood((IBlockAccess)world, pos) || this.canHarvestBlock(state, stack))) {
                for (int i = x - 1; i <= x + 1; ++i) {
                    for (int k = z - 1; k <= z + 1; ++k) {
                        for (int j = y - 2; j <= y + 2; ++j) {
                            final BlockPos pos2 = new BlockPos(i, j, k);
                            block = world.func_180495_p(pos2).func_177230_c();
                            if (block.isWood((IBlockAccess)world, pos2) || this.canHarvestBlock(state, stack)) {
                                this.harvestBlock(world, pos2, player);
                            }
                        }
                    }
                }
            }
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
        }
        return false;
    }
}

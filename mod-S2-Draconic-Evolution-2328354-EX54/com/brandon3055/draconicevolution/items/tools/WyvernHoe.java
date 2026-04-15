// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.AOEConfigField;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import java.util.List;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraftforge.event.world.BlockEvent;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public abstract class WyvernHoe extends ToolBase
{
    protected int baseAOE;
    
    public WyvernHoe() {
        this.baseAOE = 1;
    }
    
    @Override
    public double getBaseAttackSpeedConfig() {
        return ToolStats.WYV_HOE_ATTACK_SPEED;
    }
    
    @Override
    public double getBaseAttackDamageConfig() {
        return ToolStats.WYV_HOE_ATTACK_DAMAGE;
    }
    
    @Override
    public void loadEnergyStats() {
        this.setEnergyStats(ToolStats.WYVERN_BASE_CAPACITY, 512000, 0);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!this.hoeBlock(stack, player, world, pos, facing)) {
            if (world.func_180495_p(pos).func_177230_c() != Blocks.field_150458_ak) {
                return EnumActionResult.FAIL;
            }
        }
        else {
            this.modifyEnergy(stack, -this.energyPerOperation);
        }
        if (player.func_70093_af()) {
            return EnumActionResult.SUCCESS;
        }
        final int AOE = ToolConfigHelper.getIntegerField("digAOE", stack);
        final boolean fill = ToolConfigHelper.getBooleanField("landFill", stack);
        final Iterable<BlockPos> blocks = BlockPos.func_177980_a(pos.func_177982_a(-AOE, 0, -AOE), pos.func_177982_a(AOE, 0, AOE));
        for (final BlockPos aoePos : blocks) {
            if (aoePos.equals((Object)pos)) {
                continue;
            }
            if (!fill) {
                if (world.func_175623_d(aoePos)) {
                    continue;
                }
                if (!world.func_175623_d(aoePos.func_177984_a())) {
                    continue;
                }
            }
            final boolean airOrReplaceable = world.func_175623_d(aoePos) || world.func_180495_p(aoePos).func_177230_c().func_176200_f((IBlockAccess)world, aoePos);
            final boolean lowerBlockOk = world.isSideSolid(aoePos.func_177977_b(), EnumFacing.UP) || world.func_180495_p(aoePos.func_177977_b()).func_177230_c() == Blocks.field_150458_ak;
            if (fill && airOrReplaceable && lowerBlockOk && (player.field_71075_bZ.field_75098_d || player.field_71071_by.func_70431_c(new ItemStack(Blocks.field_150346_d)))) {
                final BlockEvent.PlaceEvent event = ForgeEventFactory.onPlayerBlockPlace(player, new BlockSnapshot(world, aoePos, Blocks.field_150346_d.func_176223_P()), EnumFacing.UP, player.func_184600_cs());
                if (!event.isCanceled() && (player.field_71075_bZ.field_75098_d || InventoryUtils.consumeStack(new ItemStack(Blocks.field_150346_d), (IInventory)player.field_71071_by))) {
                    world.func_175656_a(aoePos, Blocks.field_150346_d.func_176223_P());
                }
            }
            final boolean canDropAbove = world.func_180495_p(aoePos.func_177984_a()).func_177230_c() == Blocks.field_150346_d || world.func_180495_p(aoePos.func_177984_a()).func_177230_c() == Blocks.field_150349_c || world.func_180495_p(aoePos.func_177984_a()).func_177230_c() == Blocks.field_150458_ak;
            final boolean canRemoveAbove = canDropAbove || world.func_180495_p(aoePos.func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, aoePos.func_177984_a());
            final boolean up2OK = world.func_175623_d(aoePos.func_177984_a().func_177984_a()) || world.func_180495_p(aoePos.func_177984_a().func_177984_a()).func_177230_c().func_176200_f((IBlockAccess)world, aoePos.func_177984_a().func_177984_a());
            if (fill && !world.func_175623_d(aoePos.func_177984_a()) && canRemoveAbove && up2OK) {
                if (canDropAbove) {
                    world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, new ItemStack(Blocks.field_150346_d)));
                }
                world.func_175698_g(aoePos.func_177984_a());
            }
            if (!this.hoeBlock(stack, player, world, aoePos, facing)) {
                continue;
            }
            this.modifyEnergy(stack, -this.energyPerOperation);
        }
        return EnumActionResult.SUCCESS;
    }
    
    private boolean hoeBlock(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing face) {
        if (this.getEnergyStored(stack) < this.energyPerOperation && !player.field_71075_bZ.field_75098_d) {
            return false;
        }
        if (!player.func_175151_a(pos, face, stack)) {
            return false;
        }
        final int hook = ForgeEventFactory.onHoeUse(stack, player, world, pos);
        if (hook != 0) {
            return hook > 0;
        }
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (face != EnumFacing.DOWN && world.func_175623_d(pos.func_177984_a())) {
            if (block == Blocks.field_150349_c || block == Blocks.field_185774_da) {
                this.setBlock(player, world, pos, Blocks.field_150458_ak.func_176223_P());
                return true;
            }
            if (block == Blocks.field_150346_d) {
                switch ((BlockDirt.DirtType)iblockstate.func_177229_b((IProperty)BlockDirt.field_176386_a)) {
                    case DIRT: {
                        this.setBlock(player, world, pos, Blocks.field_150458_ak.func_176223_P());
                        return true;
                    }
                    case COARSE_DIRT: {
                        this.setBlock(player, world, pos, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT));
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected void setBlock(final EntityPlayer player, final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_184133_a(player, pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!worldIn.field_72995_K) {
            worldIn.func_180501_a(pos, state, 11);
        }
    }
    
    @Override
    public List<String> getValidUpgrades(final ItemStack stack) {
        final List<String> list = super.getValidUpgrades(stack);
        list.add("digAOE");
        return list;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        final int maxAOE = this.baseAOE + UpgradeHelper.getUpgradeLevel(stack, "digAOE");
        registry.register(stack, new AOEConfigField("digAOE", 0, 0, maxAOE, "config.field.digAOE.description"));
        registry.register(stack, new BooleanConfigField("landFill", false, "config.field.landFill.description"));
        return registry;
    }
    
    @Override
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 2;
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !this.getDisabledEnchants(stack).containsKey(enchantment) && enchantment.field_77351_y == EnumEnchantmentType.ALL;
    }
    
    @Override
    public int getToolTier(final ItemStack stack) {
        return 0;
    }
}

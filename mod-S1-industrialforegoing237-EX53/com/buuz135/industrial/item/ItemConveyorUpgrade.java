// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemConveyorUpgrade extends IFCustomItem
{
    public ItemConveyorUpgrade() {
        super("conveyor_upgrade");
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof TileEntityConveyor && ((TileEntityConveyor)tile).getType().isVertical()) {
                return EnumActionResult.PASS;
            }
            if (tile instanceof IConveyorContainer) {
                final ConveyorUpgradeFactory factory = (ConveyorUpgradeFactory)IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValue(player.func_184586_b(hand).func_77960_j() + 1);
                if (factory != null) {
                    final EnumFacing side = factory.getSideForPlacement(worldIn, pos, player);
                    if (!((IConveyorContainer)tile).hasUpgrade(side)) {
                        ((IConveyorContainer)tile).addUpgrade(side, factory);
                        if (!player.func_184812_l_()) {
                            player.func_184586_b(hand).func_190918_g(1);
                        }
                        return EnumActionResult.SUCCESS;
                    }
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final ConveyorUpgradeFactory factory = (ConveyorUpgradeFactory)IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValue(stack.func_77960_j() + 1);
        if (factory == null) {
            return "conveyor.upgrade.error";
        }
        return String.format("conveyor.upgrade.%s.%s", factory.getRegistryName().func_110624_b(), factory.getRegistryName().func_110623_a());
    }
    
    @Override
    public void registerRender() {
        for (final ConveyorUpgradeFactory factory : IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValuesCollection()) {
            ModelLoader.setCustomModelResourceLocation((Item)this, IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getID((IForgeRegistryEntry)factory) - 1, new ModelResourceLocation(factory.getItemModel(), "inventory"));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final ConveyorUpgradeFactory factory : IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValuesCollection()) {
                items.add((Object)new ItemStack((Item)this, 1, IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getID((IForgeRegistryEntry)factory) - 1));
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockPowerBattery extends XUBlockStatic
{
    @Override
    public BoxModel getModel(final IBlockState state) {
        return BoxModel.newStandardBlock("transfernodes/battery_side").setTextures(0, "transfernodes/battery_top", 1, "transfernodes/battery_top");
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        tooltip.add(Lang.translate("Stores RF energy for wireless transmission"));
        tooltip.add(Lang.translate("Requires RF transmitters to send energy"));
        tooltip.add(Lang.translateArgs("Max Storage: %s RF", 3200));
        tooltip.add(Lang.translateArgs("Requires: %s GP", 4));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePowerBattery();
    }
    
    static {
        EnergyTransfer.init();
    }
}

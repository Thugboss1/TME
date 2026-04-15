// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class KitAssembler extends FacingHorizontalActiveEC
{
    public TileEntityFacing createTileEntity(final int meta) {
        return new TileEntityKitAssembler();
    }
    
    @Override
    protected int getBlockGuiId() {
        return 13;
    }
    
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_190948_a(stack, world, (List)tooltip, flag);
        CrossModLoader.getCrossMod("ic2").addEuInfo(tooltip);
    }
}

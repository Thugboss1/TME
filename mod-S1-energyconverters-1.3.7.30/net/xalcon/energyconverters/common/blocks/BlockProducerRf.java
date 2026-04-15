// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraft.client.resources.I18n;
import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.xalcon.energyconverters.common.tiles.TileEntityProducerRf;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockProducerRf extends BlockBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_producer_rf";
    
    public BlockProducerRf() {
        super(Material.field_151573_f, "energy_producer_rf");
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileEntityProducerRf();
    }
    
    public void func_190948_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_190948_a(stack, worldIn, (List)tooltip, flagIn);
        if (EnergyConvertersConfig.showInfoTooltips) {
            tooltip.add(I18n.func_135052_a("energyconverters.rf_warning", new Object[0]));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice0;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.common.IEContent;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.List;
import com.google.common.base.Function;

public class ChiselsAndBitsHelper extends IECompatModule implements Function<List, Boolean>
{
    @Override
    public void preInit() {
        FMLInterModComms.sendFunctionMessage("chiselsandbits", "forcestatecompatibility", this.getClass().getName());
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    @Nullable
    public Boolean apply(@Nullable final List list) {
        list.add(IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.CAPACITOR_LV.getMeta()));
        list.add(IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.CAPACITOR_MV.getMeta()));
        list.add(IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.CAPACITOR_HV.getMeta()));
        list.add(IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.CAPACITOR_CREATIVE.getMeta()));
        list.add(IEContent.blockMetalDevice0.func_176203_a(BlockTypes_MetalDevice0.BARREL.getMeta()));
        for (final EnumFacing f : EnumFacing.values()) {
            list.add(IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.FURNACE_HEATER.getMeta()).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)f));
            if (f.func_176740_k() != EnumFacing.Axis.Y) {
                list.add(IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.DYNAMO.getMeta()).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)f));
            }
        }
        list.add(IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.THERMOELECTRIC_GEN.getMeta()).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.UP));
        list.add(IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.THERMOELECTRIC_GEN.getMeta()).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.DOWN));
        list.add(IEContent.blockMetalDevice1.func_176203_a(BlockTypes_MetalDevice1.THERMOELECTRIC_GEN.getMeta()).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.NORTH));
        list.add(IEContent.blockWoodenDevice0.func_176203_a(BlockTypes_WoodenDevice0.CRATE.getMeta()));
        list.add(IEContent.blockWoodenDevice0.func_176203_a(BlockTypes_WoodenDevice0.BARREL.getMeta()));
        list.add(IEContent.blockWoodenDevice0.func_176203_a(BlockTypes_WoodenDevice0.SORTER.getMeta()));
        list.add(IEContent.blockWoodenDevice0.func_176203_a(BlockTypes_WoodenDevice0.GUNPOWDER_BARREL.getMeta()));
        list.add(IEContent.blockWoodenDevice0.func_176203_a(BlockTypes_WoodenDevice0.REINFORCED_CRATE.getMeta()));
        return true;
    }
}

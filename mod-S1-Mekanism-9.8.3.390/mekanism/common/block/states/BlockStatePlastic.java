// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockPlastic;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStatePlastic extends BlockStateContainer
{
    public static PropertyEnum<EnumDyeColor> colorProperty;
    
    public BlockStatePlastic(final BlockPlastic block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStatePlastic.colorProperty });
    }
    
    static {
        BlockStatePlastic.colorProperty = (PropertyEnum<EnumDyeColor>)PropertyEnum.func_177709_a("color", (Class)EnumDyeColor.class);
    }
    
    public enum PlasticBlockType implements IStringSerializable
    {
        PLASTIC, 
        SLICK, 
        GLOW, 
        REINFORCED, 
        ROAD;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
    
    public static class PlasticBlockStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final PlasticBlockType type = ((BlockPlastic)state.func_177230_c()).type;
            final String property = "type=" + type.func_176610_l();
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", "plastic_block");
            return new ModelResourceLocation(baseLocation, property);
        }
    }
}

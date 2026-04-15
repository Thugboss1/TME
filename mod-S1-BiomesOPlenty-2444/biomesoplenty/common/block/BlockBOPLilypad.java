// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.SoundType;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPLilypad;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockLilyPad;

public class BlockBOPLilypad extends BlockLilyPad implements IBOPBlock
{
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPLilypad.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPLilypad.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPLilypad.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        final LilypadType type = (LilypadType)state.func_177229_b((IProperty)BlockBOPLilypad.VARIANT);
        return "lily_" + type.func_176610_l();
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                if (tintIndex == 0) {
                    final boolean inWorld = world != null && pos != null;
                    switch ((LilypadType)state.func_177229_b((IProperty)BlockBOPLilypad.VARIANT)) {
                        case FLOWER: {
                            return inWorld ? 2129968 : 7455580;
                        }
                    }
                }
                return 16777215;
            }
        };
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPLilypad() {
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)LilypadType.MEDIUM));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)LilypadType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((LilypadType)state.func_177229_b((IProperty)BlockBOPLilypad.VARIANT)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Water;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)LilypadType.class);
    }
    
    public enum LilypadType implements IStringSerializable
    {
        MEDIUM, 
        SMALL, 
        TINY, 
        FLOWER;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}

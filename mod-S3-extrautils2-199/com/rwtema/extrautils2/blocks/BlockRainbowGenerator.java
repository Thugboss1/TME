// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.FontRainbow;
import net.minecraft.client.gui.FontRenderer;
import com.rwtema.extrautils2.tile.TileRainbowGenerator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockRainbowGenerator extends XUBlockStatic
{
    public static final PropertyEnumSimple<State> PROPERTY_STATE;
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addDropProperties((IProperty)BlockRainbowGenerator.PROPERTY_STATE).build();
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final IBlockState state = (IBlockState)this.xuBlockState.getStateFromItemStack(stack);
        if (state.func_177229_b((IProperty)BlockRainbowGenerator.PROPERTY_STATE) != State.FULL) {
            return;
        }
        tooltip.add(Lang.translate("When all other generators are creating power, taste the unlimited power of the rainbow"));
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        switch ((State)state.func_177229_b((IProperty)BlockRainbowGenerator.PROPERTY_STATE)) {
            case FULL: {
                return BoxModel.newStandardBlock("rainbow_generator");
            }
            case BOTTOM_HALF: {
                return new BoxModel(new Box(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f).setTextureSides("rainbow_generator", EnumFacing.UP, "rainbow_generator_center"));
            }
            case TOP_HALF: {
                return new BoxModel(new Box(0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f).setTextureSides("rainbow_generator", EnumFacing.DOWN, "rainbow_generator_center"));
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return state.func_177229_b((IProperty)BlockRainbowGenerator.PROPERTY_STATE) == State.FULL;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileRainbowGenerator();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public FontRenderer getFontRenderer(final ItemStack stack) {
        if (this.xuBlockState.getStateFromItemStack(stack).func_177229_b((IProperty)BlockRainbowGenerator.PROPERTY_STATE) == State.FULL) {
            return FontRainbow.INSTANCE.init(true);
        }
        return null;
    }
    
    static {
        PROPERTY_STATE = new PropertyEnumSimple<State>(State.class);
    }
    
    public enum State
    {
        FULL, 
        BOTTOM_HALF, 
        TOP_HALF;
    }
}

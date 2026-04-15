// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileTrashCanEnergy;
import com.rwtema.extrautils2.tile.TileTrashCanFluids;
import com.rwtema.extrautils2.tile.TileTrashCan;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockTrashCan extends XUBlockStaticRotation
{
    private String suffix;
    
    public BlockTrashCan() {
        this("");
    }
    
    public BlockTrashCan(final String suffix) {
        super(Material.field_151576_e);
        this.suffix = suffix;
        ExtraUtils2.proxy.registerTexture("trashcan", "trashcan_top", "trashcan_bottom");
        this.func_149711_c(3.5f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBox(0.125f, 0.0f, 0.125f, 0.875f, 0.625f, 0.875f);
        model.addBox(0.0625f, 0.625f, 0.0625f, 0.9375f, 0.875f, 0.9375f);
        model.addBox(0.3125f, 0.875f, 0.4375f, 0.6875f, 0.9375f, 0.5625f);
        model.setTextures("trashcan" + this.suffix, EnumFacing.DOWN, "trashcan_bottom" + this.suffix, EnumFacing.UP, "trashcan_top" + this.suffix);
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTrashCan();
    }
    
    public static class Fluid extends BlockTrashCan
    {
        public Fluid() {
            super("_fluid");
        }
        
        @Nonnull
        @Override
        public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
            return new TileTrashCanFluids();
        }
    }
    
    public static class Energy extends BlockTrashCan
    {
        public Energy() {
            super("_energy");
        }
        
        @Nonnull
        @Override
        public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
            return new TileTrashCanEnergy();
        }
    }
}

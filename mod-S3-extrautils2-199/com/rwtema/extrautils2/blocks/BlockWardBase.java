// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxDoubleSided;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public abstract class BlockWardBase extends XUBlockStaticRotation
{
    private final int irisColor;
    private final int tex_type;
    
    public BlockWardBase(final int irisColor, final int tex_type) {
        super(Material.field_151575_d);
        this.irisColor = irisColor;
        this.tex_type = tex_type;
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel model = new BoxModel();
        model.addBoxI(7, 0, 7, 9, 7, 9, "ward/ward_stick");
        model.add(new BoxDoubleSided(0.0f, 0.0f, 0.4375f, 1.0f, 1.0f, 0.5625f).setTexture("ward/ward_prongs").setInvisible(-13).setFlipU(2));
        final Box box = model.addBoxI(5, 8, 5, 11, 14, 11).setTextureSides(0, "ward/ward_eye_top_" + this.tex_type, "ward/ward_eye_top_" + this.tex_type, "ward/ward_eye_front_" + this.tex_type, "ward/ward_eye_back_" + this.tex_type, "ward/ward_eye_side_" + this.tex_type, "ward/ward_eye_side_" + this.tex_type);
        box.setFlipU(5);
        box.setFlipV(1);
        if (this.irisColor >= 0) {
            model.addBoxI(5, 8, 5, 11, 14, 11, "ward/ward_iris").setInvisible(-5).setTint(1);
        }
        for (final Box box2 : model) {
            box2.noCollide = true;
        }
        model.setLayer(BlockRenderLayer.CUTOUT);
        model.rotateY(2);
        return model;
    }
    
    @Nonnull
    public abstract TileEntity createTileEntity(@Nonnull final World p0, @Nonnull final IBlockState p1);
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.tile.TilePower;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.tile.TilePlayerChest;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.IMetaProperty;
import com.rwtema.extrautils2.backend.XUBlockStaticRotation;

public class BlockPlayerChest extends XUBlockStaticRotation
{
    public static final IMetaProperty<Boolean> PLAYER_ONLINE;
    
    public BlockPlayerChest() {
        super(Material.field_151575_d);
    }
    
    @Override
    protected BoxModel createBaseModel(final IBlockState baseState) {
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(1, 0, 1, 15, 14, 15, "player_chest_side").setTextureSides(0, "player_chest_bottom", 1, "player_chest_top", 3, "player_chest_front");
        return boxes;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePlayerChest();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_HORIZONTAL, EnumFacing.SOUTH).addMetaProperty(TilePower.ENABLED_STATE).addMetaProperty(BlockPlayerChest.PLAYER_ONLINE).build();
    }
    
    static {
        PLAYER_ONLINE = new IMetaProperty.WrapTile<Boolean, TilePlayerChest>(TilePlayerChest.class, (IProperty)PropertyBool.func_177716_a("player_online")) {
            @Override
            public Boolean getValue(final TilePlayerChest tile) {
                return tile.getOwnerPlayer() != null;
            }
        };
    }
}

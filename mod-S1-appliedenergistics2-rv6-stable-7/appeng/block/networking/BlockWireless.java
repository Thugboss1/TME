// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraft.util.IStringSerializable;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.tile.networking.TileWireless;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import appeng.helpers.AEGlassMaterial;
import net.minecraft.block.properties.PropertyEnum;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseTileBlock;

public class BlockWireless extends AEBaseTileBlock implements ICustomCollision
{
    public static final PropertyEnum<State> STATE;
    
    public BlockWireless() {
        super(AEGlassMaterial.INSTANCE);
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockWireless.STATE, (Comparable)State.OFF));
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        State teState = State.OFF;
        final TileWireless te = this.getTileEntity(worldIn, pos);
        if (te != null) {
            if (te.isActive()) {
                teState = State.HAS_CHANNEL;
            }
            else if (te.isPowered()) {
                teState = State.ON;
            }
        }
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockWireless.STATE, (Comparable)teState);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockWireless.STATE };
    }
    
    @Override
    public boolean func_180639_a(final World w, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileWireless tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null && !player.func_70093_af()) {
            if (Platform.isServer()) {
                Platform.openGUI(player, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_WIRELESS);
            }
            return true;
        }
        return super.func_180639_a(w, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final TileWireless tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile != null) {
            final EnumFacing forward = tile.getForward();
            double minX = 0.0;
            double minY = 0.0;
            double minZ = 0.0;
            double maxX = 1.0;
            double maxY = 1.0;
            double maxZ = 1.0;
            switch (forward) {
                case DOWN: {
                    minX = (minZ = 0.1875);
                    maxX = (maxZ = 0.8125);
                    maxY = 1.0;
                    minY = 0.3125;
                    break;
                }
                case EAST: {
                    minY = (minZ = 0.1875);
                    maxY = (maxZ = 0.8125);
                    maxX = 0.6875;
                    minX = 0.0;
                    break;
                }
                case NORTH: {
                    minX = (minY = 0.1875);
                    maxX = (maxY = 0.8125);
                    maxZ = 1.0;
                    minZ = 0.3125;
                    break;
                }
                case SOUTH: {
                    minX = (minY = 0.1875);
                    maxX = (maxY = 0.8125);
                    maxZ = 0.6875;
                    minZ = 0.0;
                    break;
                }
                case UP: {
                    minX = (minZ = 0.1875);
                    maxX = (maxZ = 0.8125);
                    maxY = 0.6875;
                    minY = 0.0;
                    break;
                }
                case WEST: {
                    minY = (minZ = 0.1875);
                    maxY = (maxZ = 0.8125);
                    maxX = 1.0;
                    minX = 0.3125;
                    break;
                }
            }
            return Collections.singletonList(new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ));
        }
        return Collections.singletonList(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        final TileWireless tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile != null) {
            final EnumFacing forward = tile.getForward();
            double minX = 0.0;
            double minY = 0.0;
            double minZ = 0.0;
            double maxX = 1.0;
            double maxY = 1.0;
            double maxZ = 1.0;
            switch (forward) {
                case DOWN: {
                    minX = (minZ = 0.1875);
                    maxX = (maxZ = 0.8125);
                    maxY = 1.0;
                    minY = 0.3125;
                    break;
                }
                case EAST: {
                    minY = (minZ = 0.1875);
                    maxY = (maxZ = 0.8125);
                    maxX = 0.6875;
                    minX = 0.0;
                    break;
                }
                case NORTH: {
                    minX = (minY = 0.1875);
                    maxX = (maxY = 0.8125);
                    maxZ = 1.0;
                    minZ = 0.3125;
                    break;
                }
                case SOUTH: {
                    minX = (minY = 0.1875);
                    maxX = (maxY = 0.8125);
                    maxZ = 0.6875;
                    minZ = 0.0;
                    break;
                }
                case UP: {
                    minX = (minZ = 0.1875);
                    maxX = (maxZ = 0.8125);
                    maxY = 0.6875;
                    minY = 0.0;
                    break;
                }
                case WEST: {
                    minY = (minZ = 0.1875);
                    maxY = (maxZ = 0.8125);
                    maxX = 1.0;
                    minX = 0.3125;
                    break;
                }
            }
            out.add(new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ));
        }
        else {
            out.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
        }
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    static {
        STATE = PropertyEnum.func_177709_a("state", (Class)State.class);
    }
    
    enum State implements IStringSerializable
    {
        OFF, 
        ON, 
        HAS_CHANNEL;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
}

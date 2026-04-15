// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import appeng.tile.storage.TileSkyChest;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.IBlockAccess;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseTileBlock;

public class BlockSkyChest extends AEBaseTileBlock implements ICustomCollision
{
    private static final double AABB_OFFSET_BOTTOM = 0.0;
    private static final double AABB_OFFSET_SIDES = 0.06;
    private static final double AABB_OFFSET_TOP = 0.125;
    public final SkyChestType type;
    
    public BlockSkyChest(final SkyChestType type) {
        super(Material.field_151576_e);
        this.setOpaque(this.setFullSize(false));
        this.field_149786_r = 0;
        this.func_149711_c(50.0f);
        this.field_149781_w = 150.0f;
        this.type = type;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getTileEntity((IBlockAccess)w, pos), AEPartLocation.fromFacing(side), GuiBridge.GUI_SKYCHEST);
        }
        return true;
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final AxisAlignedBB aabb = this.computeAABB(w, pos);
        return Collections.singletonList(aabb);
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        final AxisAlignedBB aabb = this.computeAABB(w, pos);
        out.add(aabb);
    }
    
    private AxisAlignedBB computeAABB(final World w, final BlockPos pos) {
        final TileSkyChest sk = this.getTileEntity((IBlockAccess)w, pos);
        EnumFacing o = EnumFacing.UP;
        if (sk != null) {
            o = sk.getUp();
        }
        final double offsetX = (o.func_82601_c() == 0) ? 0.06 : 0.0;
        final double offsetY = (o.func_96559_d() == 0) ? 0.06 : 0.0;
        final double offsetZ = (o.func_82599_e() == 0) ? 0.06 : 0.0;
        final double minX = Math.max(0.0, offsetX + ((o.func_82601_c() < 0) ? 0.0 : (o.func_82601_c() * 0.125)));
        final double minY = Math.max(0.0, offsetY + ((o.func_96559_d() < 0) ? 0.125 : (o.func_96559_d() * 0.0)));
        final double minZ = Math.max(0.0, offsetZ + ((o.func_82599_e() < 0) ? 0.0 : (o.func_82599_e() * 0.125)));
        final double maxX = Math.min(1.0, 1.0 - offsetX - ((o.func_82601_c() < 0) ? 0.125 : (o.func_82601_c() * 0.0)));
        final double maxY = Math.min(1.0, 1.0 - offsetY - ((o.func_96559_d() < 0) ? 0.0 : (o.func_96559_d() * 0.125)));
        final double maxZ = Math.min(1.0, 1.0 - offsetZ - ((o.func_82599_e() < 0) ? 0.125 : (o.func_82599_e() * 0.0)));
        return new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    public enum SkyChestType
    {
        STONE, 
        BLOCK;
    }
}

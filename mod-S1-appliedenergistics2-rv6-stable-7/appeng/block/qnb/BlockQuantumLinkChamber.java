// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.client.EffectType;
import appeng.core.AppEng;
import net.minecraft.world.IBlockAccess;
import appeng.tile.qnb.TileQuantumBridge;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import appeng.helpers.AEGlassMaterial;

public class BlockQuantumLinkChamber extends BlockQuantumBase
{
    public BlockQuantumLinkChamber() {
        super(AEGlassMaterial.INSTANCE);
    }
    
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random rand) {
        final TileQuantumBridge bridge = this.getTileEntity((IBlockAccess)w, pos);
        if (bridge != null && bridge.hasQES() && AppEng.proxy.shouldAddParticles(rand)) {
            AppEng.proxy.spawnEffect(EffectType.Energy, w, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, null);
        }
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileQuantumBridge tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_QNB);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final double onePixel = 0.125;
        return Collections.singletonList(new AxisAlignedBB(0.125, 0.125, 0.125, 0.875, 0.875, 0.875));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        final double onePixel = 0.125;
        out.add(new AxisAlignedBB(0.125, 0.125, 0.125, 0.875, 0.875, 0.875));
    }
}

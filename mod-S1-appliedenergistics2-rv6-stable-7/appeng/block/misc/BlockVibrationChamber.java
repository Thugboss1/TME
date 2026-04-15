// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import appeng.tile.AEBaseTile;
import net.minecraft.util.EnumParticleTypes;
import appeng.core.AEConfig;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.tile.misc.TileVibrationChamber;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.block.AEBaseTileBlock;

public final class BlockVibrationChamber extends AEBaseTileBlock
{
    private static final PropertyBool ACTIVE;
    
    public BlockVibrationChamber() {
        super(Material.field_151573_f);
        this.func_149711_c(4.2f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockVibrationChamber.ACTIVE, (Comparable)false));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileVibrationChamber te = this.getTileEntity(world, pos);
        final boolean active = te != null && te.isOn;
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockVibrationChamber.ACTIVE, (Comparable)active);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockVibrationChamber.ACTIVE };
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (Platform.isServer()) {
            final TileVibrationChamber tc = this.getTileEntity((IBlockAccess)w, pos);
            if (tc != null && !player.func_70093_af()) {
                Platform.openGUI(player, tc, AEPartLocation.fromFacing(side), GuiBridge.GUI_VIBRATION_CHAMBER);
                return true;
            }
        }
        return true;
    }
    
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        final AEBaseTile tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile instanceof TileVibrationChamber) {
            final TileVibrationChamber tc = (TileVibrationChamber)tile;
            if (tc.isOn) {
                float f1 = pos.func_177958_n() + 0.5f;
                float f2 = pos.func_177956_o() + 0.5f;
                float f3 = pos.func_177952_p() + 0.5f;
                final EnumFacing forward = tc.getForward();
                final EnumFacing up = tc.getUp();
                final int west_x = forward.func_96559_d() * up.func_82599_e() - forward.func_82599_e() * up.func_96559_d();
                final int west_y = forward.func_82599_e() * up.func_82601_c() - forward.func_82601_c() * up.func_82599_e();
                final int west_z = forward.func_82601_c() * up.func_96559_d() - forward.func_96559_d() * up.func_82601_c();
                f1 += (float)(forward.func_82601_c() * 0.6);
                f2 += (float)(forward.func_96559_d() * 0.6);
                f3 += (float)(forward.func_82599_e() * 0.6);
                final float ox = r.nextFloat();
                final float oy = r.nextFloat() * 0.2f;
                f1 += (float)(up.func_82601_c() * (-0.3 + oy));
                f2 += (float)(up.func_96559_d() * (-0.3 + oy));
                f3 += (float)(up.func_82599_e() * (-0.3 + oy));
                f1 += (float)(west_x * (0.3 * ox - 0.15));
                f2 += (float)(west_y * (0.3 * ox - 0.15));
                f3 += (float)(west_z * (0.3 * ox - 0.15));
                w.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)f1, (double)f2, (double)f3, 0.0, 0.0, 0.0, new int[0]);
                w.func_175688_a(EnumParticleTypes.FLAME, (double)f1, (double)f2, (double)f3, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    static {
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}

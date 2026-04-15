// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.multiblock;

import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.block.HasTE;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class BlockRedstoneSensorModule$class
{
    public static boolean onBlockActivated(final BlockRedstoneSensorModule $this, final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        final TileRedstoneSensorModule te = ((HasTE<TileRedstoneSensorModule>)$this).getTE(world, pos);
        if (te.getCore().isDefined()) {
            te.config().ensureValid((TileEntity)te.getCore().get());
            $this.doOpenGui(world, pos, player);
        }
        else {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("bdlib.multiblock.notconnected", new Object[0]), true);
        }
        return true;
    }
    
    public static void notifyTarget(final BlockRedstoneSensorModule $this, final World w, final BlockPos pos) {
        w.func_190524_a(pos.func_177972_a($this.getFacing((IBlockAccess)w, pos)), (Block)$this, pos);
    }
    
    public static void setSignal(final BlockRedstoneSensorModule $this, final World world, final BlockPos pos, final boolean signal) {
        $this.net$bdew$lib$sensors$multiblock$BlockRedstoneSensorModule$$super$setSignal(world, pos, signal);
        $this.notifyTarget(world, pos);
    }
    
    public static boolean canProvidePower(final BlockRedstoneSensorModule $this, final IBlockState state) {
        return true;
    }
    
    public static boolean isSideSolid(final BlockRedstoneSensorModule $this, final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public static int getWeakPower(final BlockRedstoneSensorModule $this, final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final EnumFacing func_176734_d = $this.getFacing(state).func_176734_d();
        if (side == null) {
            if (func_176734_d != null) {
                return 0;
            }
        }
        else if (!side.equals(func_176734_d)) {
            return 0;
        }
        if ($this.getSignal(state)) {
            return 15;
        }
        return 0;
    }
    
    public static void $init$(final BlockRedstoneSensorModule $this) {
    }
}

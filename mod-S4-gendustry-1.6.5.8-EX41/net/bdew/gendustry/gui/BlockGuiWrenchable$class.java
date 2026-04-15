// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui;

import net.minecraft.item.Item;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import scala.runtime.NonLocalReturnControl;
import scala.Function1;
import net.bdew.lib.capabilities.helpers.FluidHelper$;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class BlockGuiWrenchable$class
{
    public static boolean tryFluidInteract(final BlockGuiWrenchable $this, final World world, final BlockPos pos, final EntityPlayer player, final EnumFacing side) {
        final Object o = new Object();
        boolean value$mcZ$sp;
        try {
            final ItemStack original = player.func_184614_ca();
            if (original.func_190926_b()) {
                return false;
            }
            final ItemStack copy = original.func_77946_l();
            copy.func_190920_e(1);
            FluidHelper$.MODULE$.getFluidHandler(world, pos, side).foreach((Function1)new BlockGuiWrenchable$$anonfun$tryFluidInteract.BlockGuiWrenchable$$anonfun$tryFluidInteract$1($this, original, copy, o, world, player));
            value$mcZ$sp = false;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            value$mcZ$sp = nonLocalReturnControl.value$mcZ$sp();
        }
        return value$mcZ$sp;
    }
    
    public static boolean onBlockActivated(final BlockGuiWrenchable $this, final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if ($this.net$bdew$gendustry$gui$BlockGuiWrenchable$$super$onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ)) {
            return true;
        }
        if (player.func_70093_af()) {
            final Item equipped = player.func_184607_cu().func_77973_b();
            return false;
        }
        if ($this.tryFluidInteract(world, pos, player, facing)) {
            return true;
        }
        if (!world.field_72995_K) {
            player.openGui((Object)Gendustry$.MODULE$.instance(), $this.guiId(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public static void $init$(final BlockGuiWrenchable $this) {
    }
}

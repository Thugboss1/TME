// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.keyhandler;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.EnumActionResult;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;

public class ConstantRightClickHandler
{
    static BlockPos dest;
    static IBlockState state;
    static boolean rightClickReleased;
    
    public static void setPlayerRightClicking(final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            return;
        }
        ConstantRightClickHandler.state = world.func_180495_p(pos);
        ConstantRightClickHandler.dest = pos;
        ConstantRightClickHandler.rightClickReleased = false;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void constantRightClick(final TickEvent.ClientTickEvent event) {
        if (ConstantRightClickHandler.dest == null || ConstantRightClickHandler.state == null) {
            return;
        }
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayerSP thePlayer = mc.field_71439_g;
        if (mc.field_71441_e == null || thePlayer == null || thePlayer.func_70093_af() || thePlayer.func_184587_cr() || mc.field_71474_y.field_74312_F.func_151470_d() || mc.field_71474_y.field_74322_I.func_151470_d() || mc.field_71442_b.func_181040_m() || mc.field_71476_x == null || mc.field_71476_x.field_72313_a != RayTraceResult.Type.BLOCK || !ConstantRightClickHandler.dest.equals((Object)mc.field_71476_x.func_178782_a()) || mc.field_71441_e.func_180495_p(ConstantRightClickHandler.dest) != ConstantRightClickHandler.state || thePlayer.func_184838_M()) {
            ConstantRightClickHandler.dest = null;
            ConstantRightClickHandler.state = null;
            return;
        }
        if (mc.field_71467_ac > 1) {
            return;
        }
        mc.field_71467_ac = 5;
        final BlockPos blockpos = mc.field_71476_x.func_178782_a();
        if (mc.field_71441_e.func_175623_d(blockpos)) {
            return;
        }
        for (final EnumHand enumhand : EnumHand.values()) {
            final ItemStack itemstack = thePlayer.func_184586_b(enumhand);
            final int i = StackHelper.isNonNull(itemstack) ? StackHelper.getStacksize(itemstack) : 0;
            final EnumActionResult result = CompatClientHelper.processRightClick(mc, thePlayer, blockpos, enumhand, itemstack);
            if (result == EnumActionResult.SUCCESS) {
                thePlayer.func_184609_a(enumhand);
                if (StackHelper.isNonNull(itemstack)) {
                    if (StackHelper.isEmpty(itemstack)) {
                        thePlayer.func_184611_a(enumhand, StackHelper.empty());
                    }
                    else if (StackHelper.getStacksize(itemstack) != i || mc.field_71442_b.func_78758_h()) {
                        mc.field_71460_t.field_78516_c.func_187460_a(enumhand);
                    }
                }
                return;
            }
        }
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)new ConstantRightClickHandler());
    }
}

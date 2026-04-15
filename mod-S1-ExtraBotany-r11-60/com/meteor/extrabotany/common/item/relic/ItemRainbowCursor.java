// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.util.EnumActionResult;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Cursor;
import org.lwjgl.input.Mouse;
import com.meteor.extrabotany.client.core.handler.EventHandlerClient;
import com.meteor.extrabotany.common.core.handler.PlayerStatHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemRainbowCursor extends ItemMod
{
    public ItemRainbowCursor() {
        super("rainbowcursor");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        PlayerStatHandler.setCursor(player, !PlayerStatHandler.getCursor(player));
        if (world.field_72995_K) {
            if (PlayerStatHandler.getCursor(player)) {
                EventHandlerClient.loadCursor();
            }
            else {
                try {
                    Mouse.setNativeCursor((Cursor)null);
                }
                catch (final LWJGLException e) {
                    e.printStackTrace();
                }
            }
        }
        else {
            stack.func_190918_g(1);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SubscribeEvent
    public void playerLoggedIn(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            if (player.field_70170_p.field_72995_K && PlayerStatHandler.getCursor(player)) {
                EventHandlerClient.loadCursor();
            }
        }
    }
}

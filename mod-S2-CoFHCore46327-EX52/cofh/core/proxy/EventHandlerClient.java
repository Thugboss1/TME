// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.proxy;

import cofh.core.init.CoreTextures;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.item.ItemStack;
import cofh.core.item.IFOVUpdateItem;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class EventHandlerClient
{
    public static final EventHandlerClient INSTANCE;
    
    @SubscribeEvent
    public void handleClientTickEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ProxyClient.fontRenderer.func_78264_a(Minecraft.func_71410_x().func_152349_b());
        }
    }
    
    @SubscribeEvent
    public void handleFOVUpdateEvent(final FOVUpdateEvent event) {
        final ItemStack stack = event.getEntity().func_184607_cu();
        if (stack.func_77973_b() instanceof IFOVUpdateItem) {
            event.setNewfov(event.getFov() - ((IFOVUpdateItem)stack.func_77973_b()).getFOVMod(stack, event.getEntity()));
        }
    }
    
    @SubscribeEvent
    public void handleTextureStitchPreEvent(final TextureStitchEvent.Pre event) {
        CoreTextures.registerIcons(event.getMap());
    }
    
    static {
        INSTANCE = new EventHandlerClient();
    }
}

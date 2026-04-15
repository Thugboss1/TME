// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.proxy;

import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.advancements.AdvancementManager;
import java.util.Iterator;
import net.minecraft.advancements.Advancement;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.client.Minecraft;
import com.bloodnbonesgaming.triumph.events.BetterAdvancementsEventHandler;
import com.bloodnbonesgaming.triumph.Triumph;
import net.minecraftforge.common.MinecraftForge;
import com.bloodnbonesgaming.triumph.events.TClientEventHandler;

public class ClientProxy extends CommonProxy
{
    @Override
    public void registerEventHandlers() {
        super.registerEventHandlers();
        final TClientEventHandler eventHandler = new TClientEventHandler();
        MinecraftForge.EVENT_BUS.register((Object)eventHandler);
        if (Triumph.betterAdvancements) {
            Triumph.instance.getLog().info((Object)"Registering BetterAdvancements event handler");
            final BetterAdvancementsEventHandler BAEventHandler = new BetterAdvancementsEventHandler();
            MinecraftForge.EVENT_BUS.register((Object)BAEventHandler);
        }
    }
    
    @Override
    public void registerCommands() {
        super.registerCommands();
    }
    
    @Override
    public void scheduleAdvancementVisibilityUpdate() {
        super.scheduleAdvancementVisibilityUpdate();
        Minecraft.func_71410_x().func_152344_a(() -> {
            FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_184103_al().func_181057_v().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final EntityPlayerMP player = iterator.next();
                final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
                manager.func_192780_b().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Advancement advancement = iterator2.next();
                    final PlayerAdvancements playerAdvancements = player.func_192039_O();
                    final boolean flag = playerAdvancements.func_192738_c(advancement);
                    final boolean flag2 = playerAdvancements.field_192759_g.contains(advancement);
                    if (flag && !flag2) {
                        playerAdvancements.field_192759_g.add(advancement);
                        playerAdvancements.field_192760_h.add(advancement);
                    }
                    else if (!flag && flag2) {
                        playerAdvancements.field_192759_g.remove(advancement);
                        playerAdvancements.field_192760_h.add(advancement);
                    }
                    else {
                        continue;
                    }
                }
            }
        });
    }
}

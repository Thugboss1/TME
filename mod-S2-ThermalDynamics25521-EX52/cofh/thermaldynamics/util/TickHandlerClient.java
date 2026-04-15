// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import java.util.HashSet;

public class TickHandlerClient
{
    public static final TickHandlerClient INSTANCE;
    public static HashSet<DuctUnitItem> tickBlocks;
    public static HashSet<DuctUnitItem> tickBlocksToAdd;
    public static HashSet<DuctUnitItem> tickBlocksToRemove;
    boolean needsMenu;
    
    public TickHandlerClient() {
        this.needsMenu = false;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void tick(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.phase == TickEvent.Phase.END) {
            if (mc.field_71462_r instanceof GuiMainMenu) {
                if (this.needsMenu) {
                    this.onMainMenu();
                    this.needsMenu = false;
                }
            }
            else if (mc.field_71415_G) {
                this.needsMenu = true;
            }
            if (!TickHandlerClient.tickBlocksToAdd.isEmpty()) {
                TickHandlerClient.tickBlocks.addAll((Collection<?>)TickHandlerClient.tickBlocksToAdd);
                TickHandlerClient.tickBlocksToAdd.clear();
            }
            if (!mc.func_147113_T() && !TickHandlerClient.tickBlocks.isEmpty()) {
                final Iterator<DuctUnitItem> iterator = TickHandlerClient.tickBlocks.iterator();
                while (iterator.hasNext()) {
                    final DuctUnitItem aCond = iterator.next();
                    if (aCond.isOutdated()) {
                        iterator.remove();
                    }
                    else {
                        aCond.tickItemsClient();
                    }
                }
                TickHandlerClient.tickBlocks.removeAll(TickHandlerClient.tickBlocksToRemove);
                TickHandlerClient.tickBlocksToRemove.clear();
            }
        }
    }
    
    public void onMainMenu() {
        synchronized (TickHandler.HANDLERS) {
            TickHandler.HANDLERS.clear();
        }
        TickHandlerClient.tickBlocks.clear();
        TickHandlerClient.tickBlocksToAdd.clear();
        TickHandlerClient.tickBlocksToRemove.clear();
    }
    
    static {
        INSTANCE = new TickHandlerClient();
        TickHandlerClient.tickBlocks = new HashSet<DuctUnitItem>();
        TickHandlerClient.tickBlocksToAdd = new HashSet<DuctUnitItem>();
        TickHandlerClient.tickBlocksToRemove = new HashSet<DuctUnitItem>();
    }
}

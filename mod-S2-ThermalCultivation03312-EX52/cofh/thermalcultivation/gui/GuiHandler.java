// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.gui;

import cofh.thermalcultivation.gui.client.GuiSeedBag;
import javax.annotation.Nullable;
import cofh.thermalcultivation.gui.container.ContainerSeedBag;
import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalcultivation.init.TCItems;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int SEED_BAG_ID = 0;
    
    @Nullable
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 0: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TCItems.itemSeedBag, player)) {
                    return new ContainerSeedBag(player.func_184614_ca(), player.field_71071_by);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 0: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TCItems.itemSeedBag, player)) {
                    return new GuiSeedBag(player.field_71071_by, new ContainerSeedBag(player.func_184614_ca(), player.field_71071_by));
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
}

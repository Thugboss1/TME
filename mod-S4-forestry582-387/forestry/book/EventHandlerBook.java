// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.config.Config;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class EventHandlerBook
{
    private static final String HAS_BOOK = "forestry.spawned_book";
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (Config.spawnWithBook) {
            final NBTTagCompound playerData = event.player.getEntityData();
            final NBTTagCompound data = playerData.func_74764_b("PlayerPersisted") ? playerData.func_74775_l("PlayerPersisted") : new NBTTagCompound();
            if (!data.func_74767_n("forestry.spawned_book")) {
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack((Item)ModuleBook.getItems().book));
                data.func_74757_a("forestry.spawned_book", true);
                playerData.func_74782_a("PlayerPersisted", (NBTBase)data);
            }
        }
    }
}

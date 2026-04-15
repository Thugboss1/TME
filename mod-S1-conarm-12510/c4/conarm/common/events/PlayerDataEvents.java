// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.events;

import c4.conarm.lib.utils.ConstructUtils;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.ConfigHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class PlayerDataEvents
{
    public static final String TAG_PLAYER_HAS_BOOK;
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (ConfigHandler.spawnWithBook) {
            final NBTTagCompound playerData = event.player.getEntityData();
            final NBTTagCompound data = TagUtil.getTagSafe(playerData, "PlayerPersisted");
            if (!data.func_74767_n(PlayerDataEvents.TAG_PLAYER_HAS_BOOK)) {
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack((Item)ConstructsRegistry.book));
                data.func_74757_a(PlayerDataEvents.TAG_PLAYER_HAS_BOOK, true);
                playerData.func_74782_a("PlayerPersisted", (NBTBase)data);
            }
        }
    }
    
    static {
        TAG_PLAYER_HAS_BOOK = ConstructUtils.getPrefixedName("spawned_book");
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared;

import slimeknights.tconstruct.library.Util;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.common.config.Config;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class PlayerDataEvents
{
    public static final String TAG_PLAYER_HAS_BOOK;
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (Config.spawnWithBook) {
            final NBTTagCompound playerData = event.player.getEntityData();
            final NBTTagCompound data = TagUtil.getTagSafe(playerData, "PlayerPersisted");
            if (!data.func_74767_n(PlayerDataEvents.TAG_PLAYER_HAS_BOOK)) {
                ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack((Item)TinkerCommons.book));
                data.func_74757_a(PlayerDataEvents.TAG_PLAYER_HAS_BOOK, true);
                playerData.func_74782_a("PlayerPersisted", (NBTBase)data);
            }
        }
    }
    
    static {
        TAG_PLAYER_HAS_BOOK = Util.prefix("spawned_book");
    }
}

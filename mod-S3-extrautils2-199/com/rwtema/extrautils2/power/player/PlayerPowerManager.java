// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.player;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import java.util.Map;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import java.util.Collection;
import java.util.HashSet;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.datastructures.ID;
import org.apache.commons.lang3.tuple.Pair;
import java.util.HashMap;

public class PlayerPowerManager
{
    static HashMap<Pair<ID<EntityPlayer>, IPlayerPowerCreator>, PlayerPower> powerServer;
    
    public static void clear() {
        PlayerPowerManager.powerServer.clear();
    }
    
    @Nullable
    public static <T extends Item & IPlayerPowerCreator> PlayerPower get(final EntityPlayer player, final T item) {
        return PlayerPowerManager.powerServer.get(Pair.of((Object)new ID(player), (Object)item));
    }
    
    @SubscribeEvent
    public void tick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final HashSet<EntityPlayer> players = new HashSet<EntityPlayer>(FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v());
        final HashSet<PlayerPower> loadedPowers = new HashSet<PlayerPower>();
        final HashSet<PlayerPower> addedPowers = new HashSet<PlayerPower>();
        for (final EntityPlayer player : players) {
            for (final ItemStack stack : PlayerHelper.getAllPlayerItems(player)) {
                if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof IPlayerPowerCreator) {
                    final IPlayerPowerCreator creator = (IPlayerPowerCreator)stack.func_77973_b();
                    final Pair<ID<EntityPlayer>, IPlayerPowerCreator> key = (Pair<ID<EntityPlayer>, IPlayerPowerCreator>)Pair.of((Object)new ID(player), (Object)creator);
                    PlayerPower playerPower = PlayerPowerManager.powerServer.get(key);
                    if (playerPower == null || creator.shouldOverride(playerPower, player, stack, stack == player.field_71071_by.func_70448_g())) {
                        if (playerPower != null) {
                            playerPower.onRemove();
                        }
                        playerPower = creator.createPower(player, stack);
                        if (playerPower == null) {
                            continue;
                        }
                        PlayerPowerManager.powerServer.put(key, playerPower);
                        addedPowers.add(playerPower);
                    }
                    else if (!playerPower.shouldSustain(stack)) {
                        continue;
                    }
                    playerPower.update(player.field_71071_by.func_70448_g() == stack, stack);
                    playerPower.cooldown = 20;
                    loadedPowers.add(playerPower);
                }
            }
        }
        final Iterator<Map.Entry<Pair<ID<EntityPlayer>, IPlayerPowerCreator>, PlayerPower>> iterator = PlayerPowerManager.powerServer.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Pair<ID<EntityPlayer>, IPlayerPowerCreator>, PlayerPower> entry = iterator.next();
            final EntityPlayer player2 = (EntityPlayer)((ID)entry.getKey().getLeft()).object;
            final PlayerPower power = entry.getValue();
            final boolean playerIsLoaded = !players.contains(player2);
            final boolean incorrectDimension = player2.field_70170_p.field_73011_w.getDimension() != power.dimension;
            final boolean expired = !loadedPowers.contains(power);
            if (playerIsLoaded || incorrectDimension || expired) {
                this.removePlayer(power);
                iterator.remove();
            }
            else {
                if (addedPowers.contains(power)) {
                    continue;
                }
                power.tick();
            }
        }
        for (final PlayerPower playerPower2 : addedPowers) {
            playerPower2.onAdd();
            PowerManager.instance.addPowerHandler(playerPower2);
        }
    }
    
    public void removePlayer(final PlayerPower power) {
        power.invalid = true;
        power.onRemove();
        PowerManager.instance.removePowerHandler(power);
    }
    
    static {
        PlayerPowerManager.powerServer = new HashMap<Pair<ID<EntityPlayer>, IPlayerPowerCreator>, PlayerPower>();
    }
}

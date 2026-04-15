// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.HashMap;
import com.bloodnbonesgaming.triumph.config.data.PlayerPredicate;
import java.util.Map;

public class PlayerDataHandler
{
    private static final Map<String, Map<String, PlayerPredicate>> playerPredicateMap;
    
    public static void addPlayerPredicate(final String advancement, final String criterionName, final PlayerPredicate predicate) {
        if (!PlayerDataHandler.playerPredicateMap.containsKey(advancement)) {
            PlayerDataHandler.playerPredicateMap.put(advancement, new HashMap<String, PlayerPredicate>());
        }
        PlayerDataHandler.playerPredicateMap.get(advancement).put(criterionName, predicate);
    }
    
    public static boolean test(final EntityPlayerMP player, final String advancement, final String criterionName) {
        if (PlayerDataHandler.playerPredicateMap.containsKey(advancement)) {
            final PlayerPredicate predicate = (PlayerPredicate)PlayerDataHandler.playerPredicateMap.get(advancement).get(criterionName);
            if (predicate != null) {
                return predicate.func_192482_a(player, (Entity)player);
            }
        }
        return true;
    }
    
    public static void onAdvancementReload() {
        PlayerDataHandler.playerPredicateMap.clear();
    }
    
    public static void onServerAboutToStart() {
        PlayerDataHandler.playerPredicateMap.clear();
    }
    
    static {
        playerPredicateMap = new HashMap<String, Map<String, PlayerPredicate>>();
    }
}

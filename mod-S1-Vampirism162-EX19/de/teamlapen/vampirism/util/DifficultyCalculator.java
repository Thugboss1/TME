// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import java.util.Iterator;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import de.teamlapen.vampirism.api.difficulty.Difficulty;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;

public class DifficultyCalculator
{
    @Nullable
    private static Difficulty calculateDifficulty(final List<? extends EntityPlayer> playerList) {
        if (playerList == null || playerList.isEmpty()) {
            return null;
        }
        int min = Integer.MAX_VALUE;
        int max = 0;
        int sum = 0;
        for (final EntityPlayer p : playerList) {
            final IFactionPlayerHandler handler = FactionPlayerHandler.get(p);
            if (handler.getCurrentLevel() == 0) {
                min = 0;
            }
            else {
                final int level = (int)(handler.getCurrentLevel() / (float)handler.getCurrentFaction().getHighestReachableLevel() * 100.0f);
                if (level < min) {
                    min = level;
                }
                if (level > max) {
                    max = level;
                }
                sum += max;
            }
        }
        return new Difficulty(min, max, Math.round(sum / (float)playerList.size()));
    }
    
    public static Difficulty getWorldDifficulty(final World w) {
        return calculateDifficulty(w.field_73010_i);
    }
    
    public static Difficulty getLocalDifficulty(final World w, final BlockPos center, final int radius) {
        final List<EntityPlayer> list = w.func_72872_a((Class)EntityPlayer.class, UtilLib.createBB(center, radius, true));
        return calculateDifficulty(list);
    }
    
    public static Difficulty getGlobalDifficulty() {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            throw new IllegalStateException("You can only use this method on server side");
        }
        return calculateDifficulty(FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v());
    }
    
    @Nonnull
    public static Difficulty findDifficultyForPos(final World world, final BlockPos pos, final int radius) {
        Difficulty d = getLocalDifficulty(world, pos, radius);
        if (d == null) {
            d = getWorldDifficulty(world);
            if (d == null) {
                d = getGlobalDifficulty();
                if (d == null) {
                    d = new Difficulty(0, 0, 0);
                }
            }
        }
        return d;
    }
}

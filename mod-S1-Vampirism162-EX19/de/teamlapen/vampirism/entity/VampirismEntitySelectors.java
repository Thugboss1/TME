// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import javax.annotation.Nonnull;
import com.google.common.collect.Lists;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.IEntitySelectorFactory;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.command.ICommandSender;
import java.util.Map;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import java.util.List;

public class VampirismEntitySelectors
{
    private static final String FACTION = "vampirism:faction";
    private static final String LEVEL = "vampirism:level";
    private static final String MIN_LEVEL = "vampirism:minLevel";
    private static final String MAX_LEVEL = "vampirism:maxLevel";
    
    private static void addFactionSelector(final List<Predicate<Entity>> list, final Map<String, String> arguments, final ICommandSender sender) {
        String faction = arguments.get("vampirism:faction");
        if (faction != null) {
            final boolean invert = faction.startsWith("!");
            if (invert) {
                faction = faction.substring(1);
            }
            final IFaction[] factions2;
            final IFaction[] factions = factions2 = VampirismAPI.factionRegistry().getFactions();
            for (final IFaction f : factions2) {
                if (f.name().equalsIgnoreCase(faction)) {
                    list.add((Predicate<Entity>)(input -> {
                        if (input instanceof IFactionEntity) {
                            final boolean flag1 = f.equals(((IFactionEntity)input).getFaction());
                            return invert != flag1;
                        }
                        if (f instanceof IPlayableFaction && input instanceof EntityPlayer) {
                            final boolean flag1 = FactionPlayerHandler.get((EntityPlayer)input).isInFaction((IPlayableFaction)f);
                            return invert != flag1;
                        }
                        return invert;
                    }));
                    return;
                }
            }
            list.add((Predicate<Entity>)(input -> false));
            sender.func_145747_a((ITextComponent)new TextComponentString("Unknown faction: " + faction));
        }
    }
    
    private static void addLevelSelector(final List<Predicate<Entity>> list, final Map<String, String> arguments) {
        final String level = arguments.get("vampirism:level");
        if (level != null) {
            try {
                final int l = Integer.parseInt(level);
                list.add((Predicate<Entity>)(input -> input instanceof EntityPlayer && FactionPlayerHandler.get((EntityPlayer)input).getCurrentLevel() == l));
            }
            catch (final NumberFormatException e) {
                VampirismMod.log.w("EntitySelectors", "Failed to parse level (%s)", level);
                list.add((Predicate<Entity>)(input -> false));
            }
        }
        final String minLevel = arguments.get("vampirism:minLevel");
        if (minLevel != null) {
            try {
                final int i = Integer.parseInt(minLevel);
                list.add((Predicate<Entity>)(input -> input instanceof EntityPlayer && FactionPlayerHandler.get((EntityPlayer)input).getCurrentLevel() >= i));
            }
            catch (final NumberFormatException e2) {
                VampirismMod.log.w("EntitySelectors", "Failed to parse level (%s)", level);
                list.add((Predicate<Entity>)(input -> false));
            }
        }
        final String maxLevel = arguments.get("vampirism:maxLevel");
        if (maxLevel != null) {
            try {
                final int j = Integer.parseInt(maxLevel);
                list.add((Predicate<Entity>)(input -> input instanceof EntityPlayer && FactionPlayerHandler.get((EntityPlayer)input).getCurrentLevel() <= j));
            }
            catch (final NumberFormatException e3) {
                VampirismMod.log.w("EntitySelectors", "Failed to parse level (%s)", level);
                list.add((Predicate<Entity>)(input -> false));
            }
        }
    }
    
    public static void registerSelectors() {
        GameRegistry.registerEntitySelector((IEntitySelectorFactory)new IEntitySelectorFactory() {
            @Nonnull
            public List<Predicate<Entity>> createPredicates(final Map<String, String> arguments, final String mainSelector, final ICommandSender sender, final Vec3d position) {
                final List<Predicate<Entity>> list = Lists.newArrayList();
                addFactionSelector(list, arguments, sender);
                addLevelSelector(list, arguments);
                return list;
            }
        }, new String[] { "vampirism:faction", "vampirism:level", "vampirism:minLevel", "vampirism:maxLevel" });
    }
}

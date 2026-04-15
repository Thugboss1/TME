// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.registries.IRegistryDelegate;
import net.minecraft.potion.PotionHelper;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.world.World;
import java.util.Objects;
import com.rwtema.extrautils2.blocks.BlockCursedEarth;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldServer;
import com.rwtema.extrautils2.XU2Entries112;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Random;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import java.util.Optional;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.world.gen.ChunkGeneratorEnd;
import com.rwtema.extrautils2.backend.XUBlock;
import java.util.Collection;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.HashSet;

public class CompatHelper112
{
    static HashSet<ResourceLocation> registeredRecipes;
    
    @SideOnly(Side.CLIENT)
    public static List<String> getTooltip(final ItemStack itemStack, final EntityPlayer player, final boolean advancedItemTooltips) {
        return itemStack.func_82840_a(player, (ITooltipFlag)(advancedItemTooltips ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
    }
    
    public static Collection<? extends String> getTooltip(final ItemStack itemStack, final ItemTooltipEvent event) {
        return itemStack.func_82840_a(event.getEntityPlayer(), event.getFlags());
    }
    
    public static List<String> getTooltip(final ItemTooltipEvent event) {
        return event.getItemStack().func_82840_a(event.getEntityPlayer(), event.getFlags());
    }
    
    public static <T extends XUBlock> boolean isChunkProviderEnd(final Object provider) {
        return provider instanceof ChunkGeneratorEnd;
    }
    
    public static <T extends IForgeRegistryEntry<T>> void register(final T value) {
        GameRegistry.findRegistry(value.getRegistryType()).register((IForgeRegistryEntry)value);
    }
    
    public static <T> Optional<T> optionalOf(final T value) {
        return Optional.of(value);
    }
    
    public static VillagerRegistry.VillagerProfession getVillagerProfession(final String name1, final String texture1) {
        return new VillagerRegistry.VillagerProfession("extrautils2:" + name1, "extrautils2:textures/villagers/" + texture1 + ".png", "minecraft:textures/entity/zombie_villager/zombie_farmer.png");
    }
    
    public static void addRecipe(final IRecipe recipe) {
        if (!CompatHelper112.registeredRecipes.add(recipe.getRegistryName())) {
            throw new IllegalArgumentException(recipe.getRegistryName() + " was added twice");
        }
        register(recipe);
    }
    
    public static void damage(final ItemStack itemStackIn, final int amount, final Random rand) {
        itemStackIn.func_96631_a(amount, rand, (EntityPlayerMP)null);
    }
    
    public static void drainExperience(final EntityPlayer player, final int amount, final ItemStack recipeOutput) {
        player.func_192024_a(recipeOutput, amount);
    }
    
    public static void loadVersionSpecificEntries() {
        XU2Entries112.init();
    }
    
    public static EntityLiving getMobForSpawning(final WorldServer world, final Biome.SpawnListEntry entry) {
        final EntityEntry entityEntry = EntityRegistry.getEntry(entry.field_76300_b);
        EntityLiving mob;
        if (entityEntry == null || BlockCursedEarth.entity_blacklist.contains(Objects.toString(entityEntry.getRegistryName()))) {
            mob = null;
        }
        else {
            try {
                mob = (EntityLiving)entityEntry.newInstance((World)world);
            }
            catch (final Exception exception) {
                exception.printStackTrace();
                mob = null;
            }
        }
        return mob;
    }
    
    public static <T extends IForgeRegistryEntry.Impl<T>> T getPotionInput(final PotionHelper.MixPredicate<T> predicate) {
        final Object input = predicate.field_185198_a;
        if (input instanceof IRegistryDelegate) {
            return (T)((IRegistryDelegate)input).get();
        }
        return (T)input;
    }
    
    public static <T extends IForgeRegistryEntry.Impl<T>> T getPotionOutput(final PotionHelper.MixPredicate<T> predicate) {
        final Object output = predicate.field_185200_c;
        if (output instanceof IRegistryDelegate) {
            return (T)((IRegistryDelegate)output).get();
        }
        return (T)output;
    }
    
    public static <T extends IForgeRegistryEntry.Impl<T>> Pair<T, T> createLink(final PotionHelper.MixPredicate<T> t) {
        return (Pair<T, T>)Pair.of((Object)getPotionInput(t), (Object)getPotionOutput(t));
    }
    
    static {
        CompatHelper112.registeredRecipes = new HashSet<ResourceLocation>();
    }
}

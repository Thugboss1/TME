// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.events;

import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.common.lib.research.ResearchManager;
import thaumcraft.common.items.consumables.ItemPhial;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.common.config.ModConfig;
import thaumcraft.api.ThaumcraftApi;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.IFuelHandler;

@Mod.EventBusSubscriber
public class CraftingEvents implements IFuelHandler
{
    public int getBurnTime(final ItemStack fuel) {
        if (fuel.func_77969_a(new ItemStack(ItemsTC.alumentum))) {
            return 4800;
        }
        if (fuel.func_77969_a(new ItemStack(BlocksTC.logGreatwood))) {
            return 500;
        }
        if (fuel.func_77969_a(new ItemStack(BlocksTC.logSilverwood))) {
            return 400;
        }
        return 0;
    }
    
    @SubscribeEvent
    public static void onCrafting(final PlayerEvent.ItemCraftedEvent event) {
        final int warp = ThaumcraftApi.getWarp(event.crafting);
        if (!ModConfig.CONFIG_MISC.wussMode && warp > 0 && !event.player.field_70170_p.field_72995_K) {
            ThaumcraftApi.internalMethods.addWarpToPlayer(event.player, warp, IPlayerWarp.EnumWarpType.NORMAL);
        }
        if (event.crafting.func_77973_b() == ItemsTC.label && event.crafting.func_77942_o()) {
            for (int var2 = 0; var2 < 9; ++var2) {
                final ItemStack var3 = event.craftMatrix.func_70301_a(var2);
                if (var3 != null && var3.func_77973_b() instanceof ItemPhial) {
                    var3.func_190917_f(1);
                    event.craftMatrix.func_70299_a(var2, var3);
                }
            }
        }
        if (event.player != null && !event.player.field_70170_p.field_72995_K) {
            int stackHash = ResearchManager.createItemStackHash(event.crafting.func_77946_l());
            if (ResearchManager.craftingReferences.contains(stackHash)) {
                ResearchManager.completeResearch(event.player, "[#]" + stackHash);
            }
            else {
                stackHash = ResearchManager.createItemStackHash(new ItemStack(event.crafting.func_77973_b(), event.crafting.func_190916_E(), event.crafting.func_77952_i()));
                if (ResearchManager.craftingReferences.contains(stackHash)) {
                    ResearchManager.completeResearch(event.player, "[#]" + stackHash);
                }
            }
            try {
                final int[] oreIDs;
                final int[] ids = oreIDs = OreDictionary.getOreIDs(event.crafting.func_77946_l());
                for (final int id : oreIDs) {
                    final String ore = OreDictionary.getOreName(id);
                    if (ore != null) {
                        final int cd = ("oredict:" + ore).hashCode();
                        if (ore != null && ResearchManager.craftingReferences.contains(cd)) {
                            ResearchManager.completeResearch(event.player, "[#]" + cd);
                        }
                    }
                }
            }
            catch (final Exception ex) {}
        }
    }
    
    @SubscribeEvent
    public static void onAnvil(final AnvilUpdateEvent event) {
        if (event.getLeft().func_77973_b() == ItemsTC.primordialPearl || event.getRight().func_77973_b() == ItemsTC.primordialPearl) {
            event.setCanceled(true);
        }
    }
}

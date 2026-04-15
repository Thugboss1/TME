// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.elementium;

import javax.annotation.Nonnull;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.equipment.tool.terrasteel.ItemTerraPick;
import vazkii.botania.common.item.ModItems;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelPick;

public class ItemElementiumPick extends ItemManasteelPick
{
    public ItemElementiumPick() {
        super(BotaniaAPI.elementiumToolMaterial, "elementiumPick");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onHarvestDrops(final BlockEvent.HarvestDropsEvent event) {
        if (event.getHarvester() != null) {
            final ItemStack stack = event.getHarvester().func_184614_ca();
            if (!stack.func_190926_b() && (stack.func_77973_b() == this || (stack.func_77973_b() == ModItems.terraPick && ItemTerraPick.isTipped(stack)))) {
                event.getDrops().removeIf(s -> !s.func_190926_b() && (isDisposable(s) || (isSemiDisposable(s) && !event.getHarvester().func_70093_af())));
            }
        }
    }
    
    public static boolean isDisposable(final Block block) {
        return isDisposable(new ItemStack(block));
    }
    
    private static boolean isDisposable(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final int id : OreDictionary.getOreIDs(stack)) {
            final String name = OreDictionary.getOreName(id);
            if (BotaniaAPI.disposableBlocks.contains(name)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean isSemiDisposable(final ItemStack stack) {
        for (final int id : OreDictionary.getOreIDs(stack)) {
            final String name = OreDictionary.getOreName(id);
            if (BotaniaAPI.semiDisposableBlocks.contains(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, @Nonnull final ItemStack repairBy) {
        return (repairBy.func_77973_b() == ModItems.manaResource && repairBy.func_77952_i() == 7) || super.func_82789_a(toRepair, repairBy);
    }
}

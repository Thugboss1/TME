// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.block;

import me.paulf.wings.util.Util;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import me.paulf.wings.util.Reg;
import net.minecraft.creativetab.CreativeTabs;
import me.paulf.wings.server.item.group.ItemGroupWings;
import me.paulf.wings.util.HarvestLevel;
import me.paulf.wings.server.item.WingsItems;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("wings")
@Mod.EventBusSubscriber(modid = "wings")
public final class WingsBlocks
{
    public static final Block FAIRY_DUST_ORE;
    public static final Block AMETHYST_ORE;
    
    private WingsBlocks() {
    }
    
    @SubscribeEvent
    public static void register(final RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Block[] { Reg.withName(BlockWingsOre.create(() -> WingsItems.FAIRY_DUST, 0, 2, HarvestLevel.STONE).func_149647_a((CreativeTabs)ItemGroupWings.instance()), "fairy_dust_ore"), Reg.withName(BlockWingsOre.create(() -> WingsItems.AMETHYST, 3, 7, HarvestLevel.IRON).func_149647_a((CreativeTabs)ItemGroupWings.instance()), "amethyst_ore") });
    }
    
    static {
        FAIRY_DUST_ORE = Util.sneakyNull();
        AMETHYST_ORE = Util.sneakyNull();
    }
}

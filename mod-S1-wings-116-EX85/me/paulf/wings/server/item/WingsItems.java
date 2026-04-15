// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.item;

import me.paulf.wings.util.Util;
import me.paulf.wings.server.config.ConfigWingSettings;
import me.paulf.wings.util.CapabilityProviders;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import me.paulf.wings.server.config.WingsItemsConfig;
import me.paulf.wings.WingsMod;
import net.minecraft.init.Items;
import net.minecraft.creativetab.CreativeTabs;
import me.paulf.wings.server.item.group.ItemGroupWings;
import me.paulf.wings.util.Reg;
import me.paulf.wings.server.block.WingsBlocks;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("wings")
@Mod.EventBusSubscriber(modid = "wings")
public final class WingsItems
{
    public static final Item FAIRY_DUST;
    public static final Item AMETHYST;
    public static final Item BAT_BLOOD;
    public static final Item ANGEL_WINGS;
    public static final Item SLIME_WINGS;
    public static final Item BLUE_BUTTERFLY_WINGS;
    public static final Item MONARCH_BUTTERFLY_WINGS;
    public static final Item FIRE_WINGS;
    public static final Item BAT_WINGS;
    public static final Item FAIRY_WINGS;
    public static final Item EVIL_WINGS;
    public static final Item DRAGON_WINGS;
    
    private WingsItems() {
    }
    
    @SubscribeEvent
    public static void register(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { Reg.createItem(WingsBlocks.FAIRY_DUST_ORE), Reg.createItem(WingsBlocks.AMETHYST_ORE), Reg.withName(new Item().func_77637_a((CreativeTabs)ItemGroupWings.instance()), "fairy_dust"), Reg.withName(new Item().func_77637_a((CreativeTabs)ItemGroupWings.instance()), "amethyst"), Reg.withName(new Item().func_77637_a((CreativeTabs)ItemGroupWings.instance()).func_77642_a(Items.field_151069_bo), "bat_blood"), createWings(Names.ANGEL, WingsMod.instance()::createAvianWings, WingsItemsConfig.ANGEL), createWings(Names.SLIME, WingsMod.instance()::createInsectoidWings, WingsItemsConfig.SLIME), createWings(Names.BLUE_BUTTERFLY, WingsMod.instance()::createInsectoidWings, WingsItemsConfig.BLUE_BUTTERFLY), createWings(Names.MONARCH_BUTTERFLY, WingsMod.instance()::createInsectoidWings, WingsItemsConfig.MONARCH_BUTTERFLY), createWings(Names.FIRE, WingsMod.instance()::createAvianWings, WingsItemsConfig.FIRE), createWings(Names.BAT, WingsMod.instance()::createAvianWings, WingsItemsConfig.BAT), createWings(Names.FAIRY, WingsMod.instance()::createInsectoidWings, WingsItemsConfig.FAIRY), createWings(Names.EVIL, WingsMod.instance()::createAvianWings, WingsItemsConfig.EVIL), createWings(Names.DRAGON, WingsMod.instance()::createAvianWings, WingsItemsConfig.DRAGON) });
    }
    
    private static Item createWings(final ResourceLocation name, final Function<String, Consumer<CapabilityProviders.CompositeBuilder>> capabilities, final ConfigWingSettings attributes) {
        return Reg.withName(ItemWings.create(capabilities.apply(name.func_110623_a().replace("_wings", "")), attributes.toImmutable()), name.func_110623_a()).func_77637_a((CreativeTabs)ItemGroupWings.instance());
    }
    
    static {
        FAIRY_DUST = Util.sneakyNull();
        AMETHYST = Util.sneakyNull();
        BAT_BLOOD = Util.sneakyNull();
        ANGEL_WINGS = Util.sneakyNull();
        SLIME_WINGS = Util.sneakyNull();
        BLUE_BUTTERFLY_WINGS = Util.sneakyNull();
        MONARCH_BUTTERFLY_WINGS = Util.sneakyNull();
        FIRE_WINGS = Util.sneakyNull();
        BAT_WINGS = Util.sneakyNull();
        FAIRY_WINGS = Util.sneakyNull();
        EVIL_WINGS = Util.sneakyNull();
        DRAGON_WINGS = Util.sneakyNull();
    }
    
    public static final class Names
    {
        public static final ResourceLocation ANGEL;
        public static final ResourceLocation SLIME;
        public static final ResourceLocation BLUE_BUTTERFLY;
        public static final ResourceLocation MONARCH_BUTTERFLY;
        public static final ResourceLocation FIRE;
        public static final ResourceLocation BAT;
        public static final ResourceLocation FAIRY;
        public static final ResourceLocation EVIL;
        public static final ResourceLocation DRAGON;
        
        private Names() {
        }
        
        private static ResourceLocation create(final String path) {
            return new ResourceLocation("wings", path);
        }
        
        static {
            ANGEL = create("angel_wings");
            SLIME = create("slime_wings");
            BLUE_BUTTERFLY = create("blue_butterfly_wings");
            MONARCH_BUTTERFLY = create("monarch_butterfly_wings");
            FIRE = create("fire_wings");
            BAT = create("bat_wings");
            FAIRY = create("fairy_wings");
            EVIL = create("evil_wings");
            DRAGON = create("dragon_wings");
        }
    }
}

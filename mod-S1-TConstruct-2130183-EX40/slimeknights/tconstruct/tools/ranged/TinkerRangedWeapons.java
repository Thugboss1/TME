// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.ranged;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.item.ItemArrow;
import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.smeltery.ICastingRecipe;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import slimeknights.tconstruct.tools.ranged.item.Shuriken;
import net.minecraftforge.registries.IForgeRegistry;
import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import slimeknights.tconstruct.tools.common.entity.EntityShuriken;
import slimeknights.tconstruct.tools.common.entity.EntityBolt;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.tools.common.entity.EntityArrow;
import slimeknights.tconstruct.library.Util;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import java.util.List;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.tools.ranged.item.Bolt;
import slimeknights.tconstruct.tools.ranged.item.Arrow;
import slimeknights.tconstruct.tools.ranged.item.CrossBow;
import slimeknights.tconstruct.tools.ranged.item.LongBow;
import slimeknights.tconstruct.tools.ranged.item.ShortBow;
import net.minecraftforge.fml.common.SidedProxy;
import slimeknights.tconstruct.common.CommonProxy;
import org.apache.logging.log4j.Logger;
import slimeknights.mantle.pulsar.pulse.Pulse;
import slimeknights.tconstruct.tools.AbstractToolPulse;

@Pulse(id = "TinkerRangedWeapons", description = "All the ranged weapons in one handy package", pulsesRequired = "TinkerTools", forced = true)
public class TinkerRangedWeapons extends AbstractToolPulse
{
    public static final String PulseId = "TinkerRangedWeapons";
    static final Logger log;
    @SidedProxy(clientSide = "slimeknights.tconstruct.tools.ranged.RangedClientProxy", serverSide = "slimeknights.tconstruct.common.CommonProxy")
    public static CommonProxy proxy;
    public static ShortBow shortBow;
    public static LongBow longBow;
    public static CrossBow crossBow;
    public static Arrow arrow;
    public static Bolt bolt;
    public static ToolCore shuriken;
    private static List<Item> DISCOVERED_ARROWS;
    
    public static List<Item> getDiscoveredArrows() {
        return TinkerRangedWeapons.DISCOVERED_ARROWS;
    }
    
    @SubscribeEvent
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        super.registerItems(event);
    }
    
    @SubscribeEvent
    public void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        EntityRegistry.registerModEntity(Util.getResource("arrow"), (Class)EntityArrow.class, "arrow", 10, (Object)TConstruct.instance, 64, 1, false);
        EntityRegistry.registerModEntity(Util.getResource("bolt"), (Class)EntityBolt.class, "bolt", 11, (Object)TConstruct.instance, 64, 1, false);
        EntityRegistry.registerModEntity(Util.getResource("shuriken"), (Class)EntityShuriken.class, "shuriken", 12, (Object)TConstruct.instance, 64, 1, false);
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        TinkerRangedWeapons.proxy.registerModels();
    }
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        TinkerRangedWeapons.proxy.preInit();
    }
    
    @Override
    protected void registerTools(final IForgeRegistry<Item> registry) {
        TinkerRangedWeapons.shortBow = AbstractToolPulse.registerTool(registry, new ShortBow(), "shortbow");
        TinkerRangedWeapons.longBow = AbstractToolPulse.registerTool(registry, new LongBow(), "longbow");
        TinkerRangedWeapons.crossBow = AbstractToolPulse.registerTool(registry, new CrossBow(), "crossbow");
        TinkerRangedWeapons.arrow = AbstractToolPulse.registerTool(registry, new Arrow(), "arrow");
        TinkerRangedWeapons.bolt = AbstractToolPulse.registerTool(registry, new Bolt(), "bolt");
        TinkerRangedWeapons.shuriken = AbstractToolPulse.registerTool(registry, new Shuriken(), "shuriken");
    }
    
    @Subscribe
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        TinkerRangedWeapons.proxy.init();
    }
    
    @Override
    protected void registerToolBuilding() {
        TinkerRegistry.registerToolCrafting(TinkerRangedWeapons.shortBow);
        TinkerRegistry.registerToolForgeCrafting(TinkerRangedWeapons.longBow);
        TinkerRegistry.registerToolCrafting(TinkerRangedWeapons.arrow);
        TinkerRegistry.registerToolForgeCrafting(TinkerRangedWeapons.crossBow);
        TinkerRegistry.registerToolForgeCrafting(TinkerRangedWeapons.bolt);
        TinkerRegistry.registerToolForgeCrafting(TinkerRangedWeapons.shuriken);
    }
    
    @Subscribe
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        this.discoverArrows();
        TinkerRegistry.registerTableCasting(BoltCoreCastingRecipe.INSTANCE);
    }
    
    private void discoverArrows() {
        final Iterator<Item> iter = Item.field_150901_e.iterator();
        final ImmutableList.Builder<Item> builder = (ImmutableList.Builder<Item>)ImmutableList.builder();
        if (TinkerRangedWeapons.arrow != null) {
            builder.add((Object)TinkerRangedWeapons.arrow);
        }
        while (iter.hasNext()) {
            final Item item = iter.next();
            if (item instanceof ItemArrow) {
                builder.add((Object)item);
            }
        }
        TinkerRangedWeapons.DISCOVERED_ARROWS = (List<Item>)builder.build();
    }
    
    static {
        log = Util.getLogger("TinkerRangedWeapons");
        TinkerRangedWeapons.DISCOVERED_ARROWS = new ArrayList<Item>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.init;

import java.util.ArrayList;
import thaumicenergistics.item.ItemDummyAspect;
import thaumicenergistics.item.ItemMaterial;
import thaumicenergistics.item.part.ItemArcaneTerminal;
import thaumicenergistics.item.part.ItemEssentiaTerminal;
import thaumicenergistics.item.part.ItemEssentiaStorageBus;
import thaumicenergistics.item.part.ItemEssentiaExportBus;
import thaumicenergistics.item.part.ItemEssentiaImportBus;
import thaumicenergistics.item.ItemCreativeEssentiaCell;
import thaumicenergistics.item.ItemEssentiaCell;
import thaumicenergistics.definitions.ThEItemDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumicenergistics.client.render.IThEModel;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thaumicenergistics.util.ThELog;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import appeng.api.definitions.IItemDefinition;
import thaumicenergistics.item.ItemBase;
import java.util.List;
import net.minecraftforge.fml.common.Mod;
import thaumicenergistics.api.IThEItems;

@Mod.EventBusSubscriber
public class ThEItems implements IThEItems
{
    public static List<ItemBase> ITEMS;
    private final IItemDefinition itemEssentiaCell1k;
    private final IItemDefinition itemEssentiaCell4k;
    private final IItemDefinition itemEssentiaCell16k;
    private final IItemDefinition itemEssentiaCell64k;
    private final IItemDefinition itemEssentiaCellCreative;
    private final IItemDefinition itemEssentiaImportBus;
    private final IItemDefinition itemEssentiaExportBus;
    private final IItemDefinition itemEssentiaStorageBus;
    private final IItemDefinition itemEssentiaTerminal;
    private final IItemDefinition itemArcaneTerminal;
    private final IItemDefinition itemDiffusionCore;
    private final IItemDefinition itemCoalescenceCore;
    private final IItemDefinition itemEssentiaComponent1k;
    private final IItemDefinition itemEssentiaComponent4k;
    private final IItemDefinition itemEssentiaComponent16k;
    private final IItemDefinition itemEssentiaComponent64k;
    private final IItemDefinition itemUpgradeArcane;
    private final IItemDefinition itemDummyAspect;
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        ThELog.info("Registering {} Items", ThEItems.ITEMS.size());
        event.getRegistry().registerAll((IForgeRegistryEntry[])ThEItems.ITEMS.toArray((IForgeRegistryEntry[])new ItemBase[0]));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void registerModels(final ModelRegistryEvent event) {
        ThEItems.ITEMS.forEach(item -> {
            if (item instanceof IThEModel) {
                ((IThEModel)item).initModel();
            }
        });
    }
    
    private static IItemDefinition createItem(final ItemBase item) {
        ThEItems.ITEMS.add(item);
        return (IItemDefinition)new ThEItemDefinition(item);
    }
    
    public ThEItems() {
        this.itemEssentiaCell1k = createItem(new ItemEssentiaCell("1k", 1024, 12));
        this.itemEssentiaCell4k = createItem(new ItemEssentiaCell("4k", 4096, 12));
        this.itemEssentiaCell16k = createItem(new ItemEssentiaCell("16k", 16384, 12));
        this.itemEssentiaCell64k = createItem(new ItemEssentiaCell("64k", 65536, 12));
        this.itemEssentiaCellCreative = createItem(new ItemCreativeEssentiaCell());
        this.itemEssentiaImportBus = createItem(new ItemEssentiaImportBus("essentia_import"));
        this.itemEssentiaExportBus = createItem(new ItemEssentiaExportBus("essentia_export"));
        this.itemEssentiaStorageBus = createItem(new ItemEssentiaStorageBus("essentia_storage"));
        this.itemEssentiaTerminal = createItem(new ItemEssentiaTerminal("essentia_terminal"));
        this.itemArcaneTerminal = createItem(new ItemArcaneTerminal("arcane_terminal"));
        this.itemDiffusionCore = createItem(new ItemMaterial("diffusion_core"));
        this.itemCoalescenceCore = createItem(new ItemMaterial("coalescence_core"));
        this.itemEssentiaComponent1k = createItem(new ItemMaterial("essentia_component_1k"));
        this.itemEssentiaComponent4k = createItem(new ItemMaterial("essentia_component_4k"));
        this.itemEssentiaComponent16k = createItem(new ItemMaterial("essentia_component_16k"));
        this.itemEssentiaComponent64k = createItem(new ItemMaterial("essentia_component_64k"));
        this.itemUpgradeArcane = createItem(new ItemMaterial("upgrade_arcane"));
        this.itemDummyAspect = createItem(new ItemDummyAspect());
    }
    
    @Override
    public IItemDefinition essentiaCell1k() {
        return this.itemEssentiaCell1k;
    }
    
    @Override
    public IItemDefinition essentiaCell4k() {
        return this.itemEssentiaCell4k;
    }
    
    @Override
    public IItemDefinition essentiaCell16k() {
        return this.itemEssentiaCell16k;
    }
    
    @Override
    public IItemDefinition essentiaCell64k() {
        return this.itemEssentiaCell64k;
    }
    
    @Override
    public IItemDefinition essentiaCellCreative() {
        return this.itemEssentiaCellCreative;
    }
    
    @Override
    public IItemDefinition essentiaImportBus() {
        return this.itemEssentiaImportBus;
    }
    
    @Override
    public IItemDefinition essentiaExportBus() {
        return this.itemEssentiaExportBus;
    }
    
    @Override
    public IItemDefinition essentiaStorageBus() {
        return this.itemEssentiaStorageBus;
    }
    
    @Override
    public IItemDefinition essentiaTerminal() {
        return this.itemEssentiaTerminal;
    }
    
    @Override
    public IItemDefinition arcaneTerminal() {
        return this.itemArcaneTerminal;
    }
    
    @Override
    public IItemDefinition diffusionCore() {
        return this.itemDiffusionCore;
    }
    
    @Override
    public IItemDefinition coalescenceCore() {
        return this.itemCoalescenceCore;
    }
    
    @Override
    public IItemDefinition essentiaComponent1k() {
        return this.itemEssentiaComponent1k;
    }
    
    @Override
    public IItemDefinition essentiaComponent4k() {
        return this.itemEssentiaComponent4k;
    }
    
    @Override
    public IItemDefinition essentiaComponent16k() {
        return this.itemEssentiaComponent16k;
    }
    
    @Override
    public IItemDefinition essentiaComponent64k() {
        return this.itemEssentiaComponent64k;
    }
    
    @Override
    public IItemDefinition upgradeArcane() {
        return this.itemUpgradeArcane;
    }
    
    @Override
    public IItemDefinition dummyAspect() {
        return this.itemDummyAspect;
    }
    
    static {
        ThEItems.ITEMS = new ArrayList<ItemBase>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.apiculture.entities.EntityMinecartBeehouse;
import forestry.apiculture.entities.EntityMinecartApiary;
import forestry.book.items.ItemForesterBook;
import forestry.core.items.ItemSolderingIron;
import forestry.mail.items.ItemLetter;
import forestry.apiculture.items.ItemImprinter;
import forestry.apiculture.items.ItemHabitatLocator;
import forestry.mail.items.ItemCatalogue;
import forestry.core.items.ItemAlyzer;
import forestry.storage.items.ItemBackpackNaturalist;
import forestry.storage.items.ItemBackpack;
import java.util.Arrays;
import forestry.mail.tiles.TileTrader;
import forestry.mail.tiles.TileStampCollector;
import forestry.mail.tiles.TileMailbox;
import forestry.energy.tiles.TileEuGenerator;
import forestry.energy.tiles.TileEnginePeat;
import forestry.energy.tiles.TileEngineElectric;
import forestry.energy.tiles.TileEngineBiogas;
import forestry.cultivation.tiles.TilePlanter;
import forestry.sorting.tiles.TileGeneticFilter;
import forestry.climatology.tiles.TileHabitatFormer;
import forestry.farming.tiles.TileFarm;
import forestry.factory.tiles.TileRaintank;
import forestry.factory.tiles.TileStill;
import forestry.factory.tiles.TileSqueezer;
import forestry.factory.tiles.TileMoistener;
import forestry.factory.tiles.TileFermenter;
import forestry.factory.tiles.TileFabricator;
import forestry.factory.tiles.TileCentrifuge;
import forestry.factory.tiles.TileCarpenter;
import forestry.factory.tiles.TileBottler;
import forestry.database.tiles.TileDatabase;
import forestry.worktable.tiles.TileWorktable;
import forestry.core.tiles.TileNaturalistChest;
import forestry.core.tiles.TileEscritoire;
import forestry.core.tiles.TileAnalyzer;
import forestry.apiculture.tiles.TileBeeHouse;
import forestry.apiculture.tiles.TileApiary;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.apiculture.multiblock.TileAlveary;
import java.util.HashMap;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GuiIdRegistry
{
    private static final Map<Class<? extends IGuiHandlerForestry>, GuiId> classMap;
    private static final Map<Integer, GuiId> idMap;
    private static int nextId;
    
    private static void registerGuiHandlers(final GuiType guiType, final List<Class<? extends IGuiHandlerForestry>> guiHandlerClasses) {
        for (final Class<? extends IGuiHandlerForestry> tileGuiHandlerClass : guiHandlerClasses) {
            final GuiId guiId = new GuiId(GuiIdRegistry.nextId++, guiType, tileGuiHandlerClass);
            GuiIdRegistry.classMap.put(tileGuiHandlerClass, guiId);
            GuiIdRegistry.idMap.put(guiId.getId(), guiId);
        }
    }
    
    public static GuiId getGuiIdForGuiHandler(final IGuiHandlerForestry guiHandler) {
        final Class<? extends IGuiHandlerForestry> guiHandlerClass = guiHandler.getClass();
        GuiId guiId = GuiIdRegistry.classMap.get(guiHandlerClass);
        if (guiId == null) {
            for (final Map.Entry<Class<? extends IGuiHandlerForestry>, GuiId> classGuiIdEntry : GuiIdRegistry.classMap.entrySet()) {
                if (classGuiIdEntry.getKey().isAssignableFrom(guiHandlerClass)) {
                    guiId = classGuiIdEntry.getValue();
                    break;
                }
            }
        }
        if (guiId == null) {
            throw new IllegalStateException("No gui ID for gui handler: " + guiHandler);
        }
        return guiId;
    }
    
    @Nullable
    public static GuiId getGuiId(final int id) {
        return GuiIdRegistry.idMap.get(id);
    }
    
    static {
        classMap = new HashMap<Class<? extends IGuiHandlerForestry>, GuiId>();
        idMap = new HashMap<Integer, GuiId>();
        GuiIdRegistry.nextId = 0;
        registerGuiHandlers(GuiType.Tile, (List<Class<? extends IGuiHandlerForestry>>)Arrays.asList(TileAlveary.class, TileAlvearyHygroregulator.class, TileAlvearySieve.class, TileApiary.class, TileBeeHouse.class, TileAnalyzer.class, TileEscritoire.class, TileNaturalistChest.class, TileWorktable.class, TileDatabase.class, TileBottler.class, TileCarpenter.class, TileCentrifuge.class, TileFabricator.class, TileFermenter.class, TileMoistener.class, TileSqueezer.class, TileStill.class, TileRaintank.class, TileFarm.class, TileHabitatFormer.class, TileGeneticFilter.class, TilePlanter.class, TileEngineBiogas.class, TileEngineElectric.class, TileEnginePeat.class, TileEuGenerator.class, TileMailbox.class, TileStampCollector.class, TileTrader.class));
        registerGuiHandlers(GuiType.Item, (List<Class<? extends IGuiHandlerForestry>>)Arrays.asList(ItemBackpack.class, ItemBackpackNaturalist.class, ItemAlyzer.class, ItemCatalogue.class, ItemHabitatLocator.class, ItemImprinter.class, ItemLetter.class, ItemSolderingIron.class, ItemForesterBook.class));
        registerGuiHandlers(GuiType.Entity, (List<Class<? extends IGuiHandlerForestry>>)Arrays.asList(EntityMinecartApiary.class, EntityMinecartBeehouse.class));
    }
}

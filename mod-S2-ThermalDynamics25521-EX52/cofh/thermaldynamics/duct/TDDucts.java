// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.thermaldynamics.duct.tiles.TileStructuralDuct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.tiles.TileTransportDuct;
import cofh.thermaldynamics.duct.tiles.TileDuctItem;
import cofh.thermaldynamics.duct.tiles.TileDuctFluid;
import cofh.thermaldynamics.duct.tiles.TileDuctEnergySuper;
import cofh.thermaldynamics.duct.tiles.TileDuctEnergy;
import java.util.Iterator;
import java.util.List;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.thermaldynamics.duct.light.DuctLight;
import java.util.ArrayList;

public class TDDucts
{
    private static final String REDSTONE_STILL = "thermalfoundation:blocks/fluid/redstone_still";
    private static final String GLOWSTONE_STILL = "thermalfoundation:blocks/fluid/glowstone_still";
    private static final String CRYOTHEUM_STILL = "thermalfoundation:blocks/fluid/cryotheum_still";
    private static final String GREEN_GLASS = "thermaldynamics:blocks/duct/base/green_glass";
    private static final IDuctFactory STRUCTURAL;
    public static ArrayList<Duct> ductList;
    public static ArrayList<Duct> ductListSorted;
    public static int OFFSET_ENERGY;
    public static int OFFSET_FLUID;
    public static int OFFSET_ITEM;
    public static int OFFSET_STRUCTURE;
    public static int OFFSET_TRANSPORT;
    public static int OFFSET_ENDER;
    public static Duct energyBasic;
    public static Duct energyHardened;
    public static Duct energyReinforced;
    public static Duct energyResonant;
    public static Duct energySignalum;
    public static Duct energySuperCond;
    public static Duct energyReinforcedEmpty;
    public static Duct energyResonantEmpty;
    public static Duct energySignalumEmpty;
    public static Duct energySuperCondEmpty;
    public static Duct fluidBasic;
    public static Duct fluidBasicOpaque;
    public static Duct fluidHardened;
    public static Duct fluidHardenedOpaque;
    public static Duct fluidSuper;
    public static Duct fluidSuperOpaque;
    public static Duct fluidEnergy;
    public static Duct fluidEnergyOpaque;
    public static DuctItem itemBasic;
    public static DuctItem itemBasicOpaque;
    public static DuctItem itemFast;
    public static DuctItem itemFastOpaque;
    public static DuctItem itemEnergy;
    public static DuctItem itemEnergyOpaque;
    public static DuctItem itemEnergyFast;
    public static DuctItem itemEnergyFastOpaque;
    public static DuctItem itemOmni;
    public static DuctItem itemOmniOpaque;
    public static DuctItem ender;
    public static DuctItem enderOpaque;
    public static DuctTransport transportBasic;
    public static DuctTransport transportLongRange;
    public static DuctTransport transportLinking;
    public static DuctTransport transportFrame;
    public static Duct structure;
    public static DuctLight lightDuct;
    public static Duct structureInvis;
    
    private TDDucts() {
    }
    
    static Duct addDuct(final int id, final boolean opaque, final int pathWeight, final int type, final String name, final Duct.Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency, final String frameTexture, final String frameFluidTexture, final int frameFluidTransparency) {
        final Duct newDuct = new Duct(id, opaque, pathWeight, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, frameTexture, frameFluidTexture, frameFluidTransparency);
        return registerDuct(newDuct);
    }
    
    static DuctItem addDuctItem(final int id, final boolean opaque, final int pathWeight, final int type, final String name, final Duct.Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency, final String frameTexture, final String frameFluidTexture, final int frameFluidTransparency) {
        final DuctItem newDuct = new DuctItem(id, opaque, pathWeight, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, frameTexture, frameFluidTexture, frameFluidTransparency);
        return registerDuct(newDuct);
    }
    
    static DuctTransport addDuctTransport(final int id, final boolean opaque, final int pathWeight, final int type, final String name, final Duct.Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency, final String frameTexture, final String frameFluidTexture, final int frameFluidTransparency) {
        final DuctTransport newDuct = new DuctTransport(id, opaque, pathWeight, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, frameTexture, frameFluidTexture, frameFluidTransparency);
        return registerDuct(newDuct);
    }
    
    static <T extends Duct> T registerDuct(final T newDuct) {
        final int id = newDuct.id;
        while (id >= TDDucts.ductList.size()) {
            TDDucts.ductList.add(null);
        }
        final Duct oldDuct = TDDucts.ductList.set(id, newDuct);
        if (oldDuct != null) {
            ThermalDynamics.LOG.info("Replacing " + oldDuct.unlocalizedName + " with " + newDuct.unlocalizedName);
        }
        return newDuct;
    }
    
    public static Duct getDuct(final int id) {
        if (isValid(id)) {
            return TDDucts.ductList.get(id);
        }
        return TDDucts.structure;
    }
    
    public static List<Duct> getSortedDucts() {
        if (TDDucts.ductListSorted == null) {
            TDDucts.ductListSorted = new ArrayList<Duct>();
            for (final Duct duct : TDDucts.ductList) {
                if (duct != null) {
                    TDDucts.ductListSorted.add(duct);
                }
            }
            TDDucts.ductListSorted.sort((o1, o2) -> {
                int i = o1.ductType.compareTo(o2.ductType);
                if (i == 0) {
                    i = o1.compareTo(o2);
                }
                return i;
            });
        }
        return TDDucts.ductListSorted;
    }
    
    public static boolean isValid(final int id) {
        return id < TDDucts.ductList.size() && TDDucts.ductList.get(id) != null;
    }
    
    public static Duct getType(final int id) {
        return (TDDucts.ductList.get(id) != null) ? TDDucts.ductList.get(id) : TDDucts.structure;
    }
    
    public static void addDucts() {
        addEnergyDucts();
        addFluidDucts();
        addItemDucts();
        addSupportDucts();
        addTransportDucts();
    }
    
    static void addEnergyDucts() {
        final int redstoneFluidTransparency = 192;
        TDDucts.energyBasic = addDuct(TDDucts.OFFSET_ENERGY, false, 1, 0, "energyBasic", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergy.Basic(), "lead", "lead", "thermaldynamics:blocks/duct/base/redstone_background", 255, null, null, 0);
        TDDucts.energyHardened = addDuct(TDDucts.OFFSET_ENERGY + 1, false, 1, 1, "energyHardened", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergy.Hardened(), "invar", "invar", "thermaldynamics:blocks/duct/base/redstone_background", 255, null, null, 0);
        TDDucts.energyReinforced = addDuct(TDDucts.OFFSET_ENERGY + 2, false, 1, 2, "energyReinforced", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergy.Reinforced(), "electrum", "electrum", "thermalfoundation:blocks/fluid/redstone_still", 192, null, null, 0);
        TDDucts.energySignalum = addDuct(TDDucts.OFFSET_ENERGY + 3, false, 1, 3, "energySignalum", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergy.Signalum(), "signalum", "signalum", "thermalfoundation:blocks/fluid/redstone_still", 192, null, null, 0);
        TDDucts.energyResonant = addDuct(TDDucts.OFFSET_ENERGY + 4, false, 1, 4, "energyResonant", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergy.Resonant(), "enderium", "enderium", "thermalfoundation:blocks/fluid/redstone_still", 192, null, null, 0);
        TDDucts.energySuperCond = addDuct(TDDucts.OFFSET_ENERGY + 5, false, 1, 5, "energySuper", Duct.Type.ENERGY, (duct, worldObj) -> new TileDuctEnergySuper(), "enderium", "enderium", "thermalfoundation:blocks/fluid/redstone_still", 255, "electrum", "thermalfoundation:blocks/fluid/cryotheum_still", 96);
        TDDucts.energyReinforcedEmpty = addDuct(TDDucts.OFFSET_ENERGY + 6, false, 1, -1, "energyReinforcedEmpty", Duct.Type.CRAFTING, TDDucts.STRUCTURAL, "electrum", "electrum", null, 0, null, null, 0);
        TDDucts.energySignalumEmpty = addDuct(TDDucts.OFFSET_ENERGY + 7, false, 1, -1, "energySignalumEmpty", Duct.Type.CRAFTING, TDDucts.STRUCTURAL, "signalum", "signalum", null, 0, null, null, 0);
        TDDucts.energyResonantEmpty = addDuct(TDDucts.OFFSET_ENERGY + 8, false, 1, -1, "energyResonantEmpty", Duct.Type.CRAFTING, TDDucts.STRUCTURAL, "enderium", "enderium", null, 0, null, null, 0);
        TDDucts.energySuperCondEmpty = addDuct(TDDucts.OFFSET_ENERGY + 9, false, 1, -1, "energySuperEmpty", Duct.Type.CRAFTING, TDDucts.STRUCTURAL, "enderium", "enderium", "thermalfoundation:blocks/fluid/redstone_still", 192, "electrum", null, 0);
        TDDucts.energyReinforced.setRarity(1);
        TDDucts.energySignalum.setRarity(1);
        TDDucts.energyResonant.setRarity(2);
        TDDucts.energySuperCond.setRarity(2);
        TDDucts.energyReinforcedEmpty.setRarity(1);
        TDDucts.energySignalumEmpty.setRarity(1);
        TDDucts.energyResonantEmpty.setRarity(2);
        TDDucts.energySuperCondEmpty.setRarity(2);
    }
    
    static void addFluidDucts() {
        TDDucts.fluidBasic = addDuct(TDDucts.OFFSET_FLUID, false, 1, 0, "fluidBasic", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Basic.Transparent(), "copper", "copper", null, 0, null, null, 0);
        TDDucts.fluidBasicOpaque = addDuct(TDDucts.OFFSET_FLUID + 1, true, 1, 0, "fluidBasic", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Basic.Opaque(), "copper", "copper", null, 0, null, null, 0);
        TDDucts.fluidHardened = addDuct(TDDucts.OFFSET_FLUID + 2, false, 1, 1, "fluidHardened", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Hardened.Transparent(), "invar", "invar", null, 0, null, null, 0);
        TDDucts.fluidHardenedOpaque = addDuct(TDDucts.OFFSET_FLUID + 3, true, 1, 1, "fluidHardened", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Hardened.Opaque(), "invar", "invar", null, 0, null, null, 0);
        TDDucts.fluidEnergy = addDuct(TDDucts.OFFSET_FLUID + 4, false, 1, 2, "fluidEnergy", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Energy.Transparent(), "invar_signalum", "invar", null, 0, null, null, 0);
        TDDucts.fluidEnergyOpaque = addDuct(TDDucts.OFFSET_FLUID + 5, true, 1, 2, "fluidEnergy", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Energy.Opaque(), "invar_signalum", "invar", null, 0, null, null, 0);
        TDDucts.fluidSuper = addDuct(TDDucts.OFFSET_FLUID + 6, false, 1, 3, "fluidSuper", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Super.Transparent(), "invar", "invar", null, 0, "bronze_large", null, 0);
        TDDucts.fluidSuperOpaque = addDuct(TDDucts.OFFSET_FLUID + 7, true, 1, 3, "fluidSuper", Duct.Type.FLUID, (duct, worldObj) -> new TileDuctFluid.Super.Opaque(), "invar", "invar", null, 0, "bronze_large", null, 0);
        TDDucts.fluidHardened.setRarity(1);
        TDDucts.fluidHardenedOpaque.setRarity(1);
        TDDucts.fluidEnergy.setRarity(1);
        TDDucts.fluidEnergyOpaque.setRarity(1);
        TDDucts.fluidSuper.setRarity(2);
        TDDucts.fluidSuperOpaque.setRarity(2);
    }
    
    static void addItemDucts() {
        TDDucts.itemBasic = addDuctItem(TDDucts.OFFSET_ITEM + 0, false, 1, 0, "itemBasic", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Basic.Transparent(), "tin", "tin", null, 0, null, null, 0);
        TDDucts.itemBasicOpaque = addDuctItem(TDDucts.OFFSET_ITEM + 1, true, 1, 0, "itemBasic", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Basic.Opaque(), "tin", "tin", null, 0, null, null, 0);
        TDDucts.itemFast = addDuctItem(TDDucts.OFFSET_ITEM + 2, false, 1, 1, "itemFast", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Fast.Transparent(), "tin", "tin", "thermalfoundation:blocks/fluid/glowstone_still", 80, null, null, 0);
        TDDucts.itemFastOpaque = addDuctItem(TDDucts.OFFSET_ITEM + 3, true, 1, 1, "itemFast", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Fast.Opaque(), "tin_alt", "tin", null, 0, null, null, 0);
        TDDucts.itemEnergy = addDuctItem(TDDucts.OFFSET_ITEM + 4, false, 1, 2, "itemEnergy", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Energy.Transparent(), "tin_signalum", "tin", null, 0, null, null, 0);
        TDDucts.itemEnergyOpaque = addDuctItem(TDDucts.OFFSET_ITEM + 5, true, 1, 2, "itemEnergy", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Energy.Opaque(), "tin_signalum", "tin", null, 0, null, null, 0);
        TDDucts.itemEnergyFast = addDuctItem(TDDucts.OFFSET_ITEM + 6, false, 1, 3, "itemEnergyFast", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.EnergyFast.Transparent(), "tin_signalum", "tin", "thermalfoundation:blocks/fluid/glowstone_still", 80, null, null, 0);
        TDDucts.itemEnergyFastOpaque = addDuctItem(TDDucts.OFFSET_ITEM + 7, true, 1, 3, "itemEnergyFast", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.EnergyFast.Opaque(), "tin_alt_signalum", "tin", null, 0, null, null, 0);
        TDDucts.itemFast.setRarity(1);
        TDDucts.itemFastOpaque.setRarity(1);
        TDDucts.itemEnergy.setRarity(1);
        TDDucts.itemEnergyOpaque.setRarity(1);
        TDDucts.itemEnergyFast.setRarity(1);
        TDDucts.itemEnergyFastOpaque.setRarity(1);
    }
    
    static void addEnderDucts() {
        TDDucts.ender = addDuctItem(TDDucts.OFFSET_ENDER + 0, false, 1, 0, "itemBasic", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Basic.Transparent(), "tin", "tin", null, 0, null, null, 0);
        TDDucts.enderOpaque = addDuctItem(TDDucts.OFFSET_ENDER + 1, true, 1, 0, "itemBasic", Duct.Type.ITEM, (duct, worldObj) -> new TileDuctItem.Basic.Opaque(), "tin", "tin", null, 0, null, null, 0);
    }
    
    static void addTransportDucts() {
        TDDucts.transportBasic = addDuctTransport(TDDucts.OFFSET_TRANSPORT, false, 1, 0, "transportBasic", Duct.Type.TRANSPORT, (duct, worldObj) -> new TileTransportDuct(), null, null, null, 255, "copper", "thermaldynamics:blocks/duct/base/green_glass", 96);
        TDDucts.transportLongRange = addDuctTransport(TDDucts.OFFSET_TRANSPORT + 1, false, 1, 1, "transportLongRange", Duct.Type.TRANSPORT, (duct, worldObj) -> new TileTransportDuct.LongRange(), null, null, null, 255, "lead", "thermaldynamics:blocks/duct/base/green_glass", 80);
        TDDucts.transportLinking = addDuctTransport(TDDucts.OFFSET_TRANSPORT + 2, false, 1, 2, "transportLinking", Duct.Type.TRANSPORT, (duct, worldObj) -> new TileTransportDuct.Linking(), null, null, null, 255, "enderium", "thermaldynamics:blocks/duct/base/green_glass", 128);
        TDDucts.transportFrame = addDuctTransport(TDDucts.OFFSET_TRANSPORT + 3, false, 1, 0, "transportFrame", Duct.Type.TRANSPORT, TDDucts.STRUCTURAL, null, null, null, 255, "copper", null, 128);
        TDDucts.transportBasic.setRarity(1);
        TDDucts.transportLongRange.setRarity(1);
        TDDucts.transportLinking.setRarity(1);
        TDDucts.transportFrame.setRarity(1);
    }
    
    static void addSupportDucts() {
        TDDucts.structure = addDuct(TDDucts.OFFSET_STRUCTURE, true, 1, -1, "structure", Duct.Type.STRUCTURAL, TDDucts.STRUCTURAL, "structure", null, null, 0, null, null, 0);
    }
    
    static {
        STRUCTURAL = ((duct, worldObj) -> new TileStructuralDuct());
        TDDucts.ductList = new ArrayList<Duct>();
        TDDucts.ductListSorted = null;
        TDDucts.OFFSET_ENERGY = 0;
        TDDucts.OFFSET_FLUID = 16;
        TDDucts.OFFSET_ITEM = 32;
        TDDucts.OFFSET_STRUCTURE = 48;
        TDDucts.OFFSET_TRANSPORT = 64;
        TDDucts.OFFSET_ENDER = 80;
        TDDucts.structureInvis = new Duct(-1, false, 1, -1, "structure", Duct.Type.STRUCTURAL, TDDucts.STRUCTURAL, "structure", null, null, 0, null, null, 0);
    }
}

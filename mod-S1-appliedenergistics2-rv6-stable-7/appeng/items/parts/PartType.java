// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import appeng.fluids.parts.PartFluidTerminal;
import appeng.parts.reporting.PartInterfaceTerminal;
import appeng.parts.p2p.PartP2PFEPower;
import appeng.parts.p2p.PartP2PLight;
import appeng.parts.p2p.PartP2PIC2Power;
import appeng.parts.p2p.PartP2PFluids;
import appeng.parts.p2p.PartP2PItems;
import appeng.parts.p2p.PartP2PRedstone;
import appeng.parts.p2p.PartP2PTunnelME;
import appeng.fluids.parts.PartFluidInterface;
import appeng.parts.misc.PartInterface;
import appeng.parts.reporting.PartConversionMonitor;
import appeng.parts.reporting.PartStorageMonitor;
import appeng.parts.reporting.PartTerminal;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.fluids.parts.PartFluidFormationPlane;
import appeng.parts.automation.PartFormationPlane;
import appeng.fluids.parts.PartFluidAnnihilationPlane;
import appeng.parts.automation.PartIdentityAnnihilationPlane;
import appeng.parts.automation.PartAnnihilationPlane;
import appeng.fluids.parts.PartFluidLevelEmitter;
import appeng.parts.automation.PartLevelEmitter;
import appeng.fluids.parts.PartFluidExportBus;
import appeng.parts.automation.PartExportBus;
import appeng.fluids.parts.PartFluidImportBus;
import appeng.parts.automation.PartImportBus;
import appeng.fluids.parts.PartFluidStorageBus;
import appeng.parts.misc.PartStorageBus;
import appeng.parts.reporting.PartDarkPanel;
import appeng.parts.reporting.PartSemiDarkPanel;
import appeng.parts.reporting.PartPanel;
import appeng.parts.networking.PartQuartzFiber;
import appeng.parts.misc.PartCableAnchor;
import appeng.parts.misc.PartInvertedToggleBus;
import appeng.parts.misc.PartToggleBus;
import appeng.parts.networking.PartDenseCableCovered;
import appeng.parts.networking.PartDenseCableSmart;
import appeng.parts.networking.PartCableSmart;
import appeng.parts.networking.PartCableCovered;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import appeng.api.util.AEColor;
import appeng.parts.networking.PartCableGlass;
import java.util.EnumSet;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import appeng.util.Platform;
import appeng.integration.IntegrationRegistry;
import java.util.function.Predicate;
import appeng.core.AEConfig;
import java.util.Collections;
import java.lang.reflect.Constructor;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.List;
import appeng.core.localization.GuiText;
import appeng.api.parts.IPart;
import appeng.integration.IntegrationType;
import appeng.core.features.AEFeature;
import java.util.Set;

public enum PartType
{
    INVALID_TYPE(-1, "invalid", (Set<AEFeature>)EnumSet.of(AEFeature.CORE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)null), 
    CABLE_GLASS(0, "cable_glass", (Set)EnumSet.of(AEFeature.GLASS_CABLES), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartCableGlass.class) {
        @Override
        public boolean isCable() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected List<ModelResourceLocation> createItemModels(final String baseName) {
            return Arrays.stream(AEColor.values()).map(color -> modelFromBaseName(baseName + "_" + color.name().toLowerCase())).collect((Collector<? super Object, ?, List<ModelResourceLocation>>)Collectors.toList());
        }
    }, 
    CABLE_COVERED(20, "cable_covered", (Set)EnumSet.of(AEFeature.COVERED_CABLES), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartCableCovered.class) {
        @Override
        public boolean isCable() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected List<ModelResourceLocation> createItemModels(final String baseName) {
            return Arrays.stream(AEColor.values()).map(color -> modelFromBaseName(baseName + "_" + color.name().toLowerCase())).collect((Collector<? super Object, ?, List<ModelResourceLocation>>)Collectors.toList());
        }
    }, 
    CABLE_SMART(40, "cable_smart", (Set)EnumSet.of(AEFeature.CHANNELS, AEFeature.SMART_CABLES), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartCableSmart.class) {
        @Override
        public boolean isCable() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected List<ModelResourceLocation> createItemModels(final String baseName) {
            return Arrays.stream(AEColor.values()).map(color -> modelFromBaseName(baseName + "_" + color.name().toLowerCase())).collect((Collector<? super Object, ?, List<ModelResourceLocation>>)Collectors.toList());
        }
    }, 
    CABLE_DENSE_SMART(60, "cable_dense_smart", (Set)EnumSet.of(AEFeature.CHANNELS, AEFeature.DENSE_CABLES), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartDenseCableSmart.class) {
        @Override
        public boolean isCable() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected List<ModelResourceLocation> createItemModels(final String baseName) {
            return Arrays.stream(AEColor.values()).map(color -> modelFromBaseName(baseName + "_" + color.name().toLowerCase())).collect((Collector<? super Object, ?, List<ModelResourceLocation>>)Collectors.toList());
        }
    }, 
    CABLE_DENSE_COVERED(500, "cable_dense_covered", (Set)EnumSet.of(AEFeature.CHANNELS, AEFeature.DENSE_CABLES), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartDenseCableCovered.class) {
        @Override
        public boolean isCable() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected List<ModelResourceLocation> createItemModels(final String baseName) {
            return Arrays.stream(AEColor.values()).map(color -> modelFromBaseName(baseName + "_" + color.name().toLowerCase())).collect((Collector<? super Object, ?, List<ModelResourceLocation>>)Collectors.toList());
        }
    }, 
    TOGGLE_BUS(80, "toggle_bus", (Set<AEFeature>)EnumSet.of(AEFeature.TOGGLE_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartToggleBus.class), 
    INVERTED_TOGGLE_BUS(100, "inverted_toggle_bus", (Set<AEFeature>)EnumSet.of(AEFeature.TOGGLE_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartInvertedToggleBus.class), 
    CABLE_ANCHOR(120, "cable_anchor", (Set<AEFeature>)EnumSet.of(AEFeature.CABLE_ANCHOR), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartCableAnchor.class), 
    QUARTZ_FIBER(140, "quartz_fiber", (Set<AEFeature>)EnumSet.of(AEFeature.QUARTZ_FIBER), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartQuartzFiber.class), 
    MONITOR(160, "monitor", (Set<AEFeature>)EnumSet.of(AEFeature.PANELS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartPanel.class, "itemIlluminatedPanel"), 
    SEMI_DARK_MONITOR(180, "semi_dark_monitor", (Set<AEFeature>)EnumSet.of(AEFeature.PANELS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartSemiDarkPanel.class, "itemIlluminatedPanel"), 
    DARK_MONITOR(200, "dark_monitor", (Set<AEFeature>)EnumSet.of(AEFeature.PANELS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartDarkPanel.class, "itemIlluminatedPanel"), 
    STORAGE_BUS(220, "storage_bus", (Set<AEFeature>)EnumSet.of(AEFeature.STORAGE_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartStorageBus.class), 
    FLUID_STORAGE_BUS(221, "fluid_storage_bus", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_STORAGE_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidStorageBus.class), 
    IMPORT_BUS(240, "import_bus", (Set<AEFeature>)EnumSet.of(AEFeature.IMPORT_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartImportBus.class), 
    FLUID_IMPORT_BUS(241, "fluid_import_bus", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_IMPORT_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidImportBus.class), 
    EXPORT_BUS(260, "export_bus", (Set<AEFeature>)EnumSet.of(AEFeature.EXPORT_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartExportBus.class), 
    FLUID_EXPORT_BUS(261, "fluid_export_bus", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_EXPORT_BUS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidExportBus.class), 
    LEVEL_EMITTER(280, "level_emitter", (Set<AEFeature>)EnumSet.of(AEFeature.LEVEL_EMITTER), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartLevelEmitter.class), 
    FLUID_LEVEL_EMITTER(281, "fluid_level_emitter", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_LEVEL_EMITTER), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidLevelEmitter.class), 
    ANNIHILATION_PLANE(300, "annihilation_plane", (Set<AEFeature>)EnumSet.of(AEFeature.ANNIHILATION_PLANE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartAnnihilationPlane.class), 
    IDENTITY_ANNIHILATION_PLANE(301, "identity_annihilation_plane", (Set<AEFeature>)EnumSet.of(AEFeature.ANNIHILATION_PLANE, AEFeature.IDENTITY_ANNIHILATION_PLANE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartIdentityAnnihilationPlane.class), 
    FLUID_ANNIHILATION_PLANE(302, "fluid_annihilation_plane", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_ANNIHILATION_PLANE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidAnnihilationPlane.class), 
    FORMATION_PLANE(320, "formation_plane", (Set<AEFeature>)EnumSet.of(AEFeature.FORMATION_PLANE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFormationPlane.class), 
    FLUID_FORMATION_PLANE(321, "fluid_formation_plane", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_FORMATION_PLANE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidFormationPlane.class), 
    PATTERN_TERMINAL(340, "pattern_terminal", (Set<AEFeature>)EnumSet.of(AEFeature.PATTERNS), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartPatternTerminal.class), 
    CRAFTING_TERMINAL(360, "crafting_terminal", (Set<AEFeature>)EnumSet.of(AEFeature.CRAFTING_TERMINAL), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartCraftingTerminal.class), 
    TERMINAL(380, "terminal", (Set<AEFeature>)EnumSet.of(AEFeature.TERMINAL), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartTerminal.class), 
    STORAGE_MONITOR(400, "storage_monitor", (Set<AEFeature>)EnumSet.of(AEFeature.STORAGE_MONITOR), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartStorageMonitor.class), 
    CONVERSION_MONITOR(420, "conversion_monitor", (Set<AEFeature>)EnumSet.of(AEFeature.PART_CONVERSION_MONITOR), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartConversionMonitor.class), 
    INTERFACE(440, "interface", (Set<AEFeature>)EnumSet.of(AEFeature.INTERFACE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartInterface.class), 
    FLUID_INTERFACE(441, "fluid_interface", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_INTERFACE), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidInterface.class), 
    P2P_TUNNEL_ME(460, "p2p_tunnel_me", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_ME), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PTunnelME.class, GuiText.METunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_REDSTONE(461, "p2p_tunnel_redstone", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_REDSTONE), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PRedstone.class, GuiText.RedstoneTunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_ITEMS(462, "p2p_tunnel_items", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_ITEMS), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PItems.class, GuiText.ItemTunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_FLUIDS(463, "p2p_tunnel_fluids", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_FLUIDS), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PFluids.class, GuiText.FluidTunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_IC2(465, "p2p_tunnel_ic2", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_EU), (Set)EnumSet.of(IntegrationType.IC2), (Class)PartP2PIC2Power.class, GuiText.EUTunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_LIGHT(467, "p2p_tunnel_light", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_LIGHT), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PLight.class, GuiText.LightTunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    P2P_TUNNEL_FE(469, "p2p_tunnel_fe", (Set)EnumSet.of(AEFeature.P2P_TUNNEL, AEFeature.P2P_TUNNEL_FE), (Set)EnumSet.noneOf(IntegrationType.class), (Class)PartP2PFEPower.class, GuiText.FETunnel) {
        @Override
        String getUnlocalizedName() {
            return "p2p_tunnel";
        }
    }, 
    INTERFACE_TERMINAL(480, "interface_terminal", (Set<AEFeature>)EnumSet.of(AEFeature.INTERFACE_TERMINAL), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartInterfaceTerminal.class), 
    FLUID_TERMINAL(520, "fluid_terminal", (Set<AEFeature>)EnumSet.of(AEFeature.FLUID_TERMINAL), (Set<IntegrationType>)EnumSet.noneOf(IntegrationType.class), (Class<? extends IPart>)PartFluidTerminal.class);
    
    private final int baseDamage;
    private final Set<AEFeature> features;
    private final Set<IntegrationType> integrations;
    private final Class<? extends IPart> myPart;
    private final GuiText extraName;
    @SideOnly(Side.CLIENT)
    private List<ModelResourceLocation> itemModels;
    private final Set<ResourceLocation> models;
    private final boolean enabled;
    private Constructor<? extends IPart> constructor;
    private final String oreName;
    
    private PartType(final int baseMetaValue, final String itemModel, final Set<AEFeature> features, final Set<IntegrationType> integrations, final Class<? extends IPart> c) {
        this(baseMetaValue, itemModel, features, integrations, c, null, null);
    }
    
    private PartType(final int baseMetaValue, final String itemModel, final Set<AEFeature> features, final Set<IntegrationType> integrations, final Class<? extends IPart> c, final String oreDict) {
        this(baseMetaValue, itemModel, features, integrations, c, null, oreDict);
    }
    
    private PartType(final int baseMetaValue, final String itemModel, final Set<AEFeature> features, final Set<IntegrationType> integrations, final Class<? extends IPart> c, final GuiText en) {
        this(baseMetaValue, itemModel, features, integrations, c, en, null);
    }
    
    private PartType(final int baseMetaValue, final String itemModel, final Set<AEFeature> features, final Set<IntegrationType> integrations, final Class<? extends IPart> c, final GuiText en, final String oreDict) {
        this.baseDamage = baseMetaValue;
        this.features = Collections.unmodifiableSet((Set<? extends AEFeature>)features);
        this.integrations = Collections.unmodifiableSet((Set<? extends IntegrationType>)integrations);
        this.myPart = c;
        this.extraName = en;
        this.oreName = oreDict;
        this.enabled = (features.stream().allMatch((Predicate<? super Object>)AEConfig.instance()::isFeatureEnabled) && integrations.stream().allMatch((Predicate<? super Object>)IntegrationRegistry.INSTANCE::isEnabled));
        if (this.enabled) {
            if (Platform.isClientInstall()) {
                this.itemModels = this.createItemModels(itemModel);
            }
            if (c != null) {
                this.models = new HashSet<ResourceLocation>(PartModelsHelper.createModels(c));
            }
            else {
                this.models = Collections.emptySet();
            }
        }
        else {
            if (Platform.isClientInstall()) {
                this.itemModels = Collections.emptyList();
            }
            this.models = Collections.emptySet();
        }
    }
    
    @SideOnly(Side.CLIENT)
    protected List<ModelResourceLocation> createItemModels(final String baseName) {
        return (List<ModelResourceLocation>)ImmutableList.of((Object)modelFromBaseName(baseName));
    }
    
    @SideOnly(Side.CLIENT)
    private static ModelResourceLocation modelFromBaseName(final String baseName) {
        return new ModelResourceLocation(new ResourceLocation("appliedenergistics2", "part/" + baseName), "inventory");
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    int getBaseDamage() {
        return this.baseDamage;
    }
    
    public boolean isCable() {
        return false;
    }
    
    Set<AEFeature> getFeature() {
        return this.features;
    }
    
    Set<IntegrationType> getIntegrations() {
        return this.integrations;
    }
    
    Class<? extends IPart> getPart() {
        return this.myPart;
    }
    
    String getUnlocalizedName() {
        return this.name().toLowerCase();
    }
    
    GuiText getExtraName() {
        return this.extraName;
    }
    
    Constructor<? extends IPart> getConstructor() {
        return this.constructor;
    }
    
    void setConstructor(final Constructor<? extends IPart> constructor) {
        this.constructor = constructor;
    }
    
    public String getOreName() {
        return this.oreName;
    }
    
    @SideOnly(Side.CLIENT)
    public List<ModelResourceLocation> getItemModels() {
        return this.itemModels;
    }
    
    public Set<ResourceLocation> getModels() {
        return this.models;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

import binnie.core.proxy.IProxyCore;
import binnie.core.models.ModelManager;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import binnie.core.network.BinniePacketHandler;
import binnie.core.config.ConfigurationMain;
import binnie.core.network.BinnieCorePacketID;
import binnie.core.network.IPacketID;
import binnie.core.proxy.IBinnieProxy;
import binnie.core.gui.BinnieCoreGUI;
import binnie.core.gui.IBinnieGUID;
import binnie.core.triggers.ModuleTrigger;
import net.minecraftforge.fml.common.Loader;
import binnie.core.item.ModuleItems;
import binnie.core.machines.storage.ModuleStorage;
import binnie.core.gui.minecraft.ModuleCraftGUI;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import binnie.core.block.TileEntityMetadata;
import net.minecraftforge.fml.common.network.IGuiHandler;
import binnie.core.gui.BinnieGUIHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import binnie.core.util.MigrationUtil;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.ErrorStateRegistry;
import binnie.core.machines.errors.CoreErrorCode;
import net.minecraft.item.Item;
import binnie.core.liquid.FluidContainerType;
import binnie.core.modules.ModuleContainer;
import forestry.api.modules.IModuleContainer;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.Iterator;
import java.util.ArrayList;
import binnie.core.integration.extrabees.ExtraBeesIntegration;
import binnie.core.config.ConfigurationMods;
import forestry.api.core.ForestryAPI;
import com.google.common.base.Preconditions;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.FluidRegistry;
import binnie.core.liquid.ItemFluidContainer;
import binnie.core.item.ItemFieldKit;
import binnie.core.item.ItemGenesis;
import javax.annotation.Nullable;
import binnie.core.machines.MachineGroup;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.core.proxy.BinnieProxy;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "binniecore", name = "Binnie Core", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:forge@[14.23.5.2816,);required-after:forestry@[5.8.2.367,);after:jei@[4.7.8,);")
public final class BinnieCore extends AbstractMod
{
    private static final List<AbstractMod> modList;
    @Mod.Instance("binniecore")
    private static BinnieCore instance;
    @SidedProxy(clientSide = "binnie.core.proxy.BinnieProxyClient", serverSide = "binnie.core.proxy.BinnieProxyServer")
    private static BinnieProxy proxy;
    @Nullable
    private static MachineGroup packageCompartment;
    @Nullable
    private static ItemGenesis genesis;
    @Nullable
    private static ItemFieldKit fieldKit;
    @Nullable
    private static ItemFluidContainer glassBottle;
    
    public BinnieCore() {
        FluidRegistry.enableUniversalBucket();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public static MachineGroup getPackageCompartment() {
        Preconditions.checkState(BinnieCore.packageCompartment != null, (Object)"packageCompartment has not been init");
        return BinnieCore.packageCompartment;
    }
    
    public static void setPackageCompartment(final MachineGroup packageCompartment) {
        BinnieCore.packageCompartment = packageCompartment;
    }
    
    public static ItemGenesis getGenesis() {
        Preconditions.checkState(BinnieCore.genesis != null, (Object)"genesis has not been init");
        return BinnieCore.genesis;
    }
    
    public static void setGenesis(final ItemGenesis genesis) {
        BinnieCore.genesis = genesis;
    }
    
    public static ItemFieldKit getFieldKit() {
        Preconditions.checkState(BinnieCore.fieldKit != null, (Object)"fieldKit has not been init");
        return BinnieCore.fieldKit;
    }
    
    public static ItemFluidContainer getGlassBottle() {
        Preconditions.checkState(BinnieCore.glassBottle != null, (Object)"glassBottle has not been init");
        return BinnieCore.glassBottle;
    }
    
    public static void setFieldKit(final ItemFieldKit fieldKit) {
        BinnieCore.fieldKit = fieldKit;
    }
    
    public static BinnieCore getInstance() {
        return BinnieCore.instance;
    }
    
    public static BinnieProxy getBinnieProxy() {
        return BinnieCore.proxy;
    }
    
    public static boolean isLepidopteryActive() {
        return ForestryAPI.moduleManager.isModuleEnabled("forestry", "lepidopterology");
    }
    
    public static boolean isApicultureActive() {
        return ForestryAPI.moduleManager.isModuleEnabled("forestry", "apiculture");
    }
    
    public static boolean isBotanyActive() {
        return ConfigurationMods.botany;
    }
    
    public static boolean isGeneticsActive() {
        return ConfigurationMods.genetics;
    }
    
    public static boolean isExtraBeesActive() {
        return ExtraBeesIntegration.isLoaded() && isApicultureActive();
    }
    
    public static boolean isExtraTreesActive() {
        return ConfigurationMods.extraTrees;
    }
    
    static void registerMod(final AbstractMod mod) {
        BinnieCore.modList.add(mod);
    }
    
    private static List<AbstractMod> getActiveMods() {
        final List<AbstractMod> list = new ArrayList<AbstractMod>();
        for (final AbstractMod mod : BinnieCore.modList) {
            if (mod.isAvailable()) {
                list.add(mod);
            }
        }
        return list;
    }
    
    @Mod.EventHandler
    @Override
    public void preInit(final FMLPreInitializationEvent evt) {
        MinecraftForge.EVENT_BUS.register((Object)Binnie.LIQUID);
        Binnie.CONFIGURATION.registerConfiguration(ConfigurationMods.class, this);
        for (final IModuleContainer container : ForestryAPI.moduleManager.getContainers()) {
            if (!(container instanceof ModuleContainer)) {
                continue;
            }
            ((ModuleContainer)container).setupAPI();
        }
        for (final FluidContainerType container2 : FluidContainerType.getBinnieContainers()) {
            final ItemFluidContainer item = new ItemFluidContainer(container2);
            this.getProxy().registerItem((Item)item);
            if (container2 == FluidContainerType.GLASS) {
                BinnieCore.glassBottle = item;
            }
        }
        for (final CoreErrorCode errorCode : CoreErrorCode.values()) {
            ErrorStateRegistry.registerErrorState(errorCode);
        }
        MigrationUtil.RegisterFixable();
        super.preInit(evt);
    }
    
    @Mod.EventHandler
    @Override
    public void init(final FMLInitializationEvent evt) {
        super.init(evt);
        for (final AbstractMod mod : getActiveMods()) {
            NetworkRegistry.INSTANCE.registerGuiHandler(mod.getMod(), (IGuiHandler)new BinnieGUIHandler(mod.getGUIDs()));
        }
        GameRegistry.registerTileEntity((Class)TileEntityMetadata.class, new ResourceLocation("binniecore:tile.metadata"));
    }
    
    @Mod.EventHandler
    @Override
    public void postInit(final FMLPostInitializationEvent evt) {
        super.postInit(evt);
    }
    
    @Override
    protected void registerModules() {
        for (final ManagerBase baseManager : Binnie.MANAGERS) {
            this.addModule(baseManager);
        }
        this.addModule(new ModuleCraftGUI());
        this.addModule(new ModuleStorage());
        this.addModule(new ModuleItems());
        if (Loader.isModLoaded("buildcraftlib")) {
            this.addModule(new ModuleTrigger());
        }
        if (ExtraBeesIntegration.isLoaded()) {
            this.addModule(new ExtraBeesIntegration());
        }
    }
    
    @Override
    public IBinnieGUID[] getGUIDs() {
        return BinnieCoreGUI.values();
    }
    
    @Override
    public String getChannel() {
        return "BIN";
    }
    
    @Override
    public IBinnieProxy getProxy() {
        return BinnieCore.proxy;
    }
    
    @Override
    public String getModId() {
        return "binniecore";
    }
    
    @Override
    public IPacketID[] getPacketIDs() {
        return BinnieCorePacketID.values();
    }
    
    @Override
    public Class<?>[] getConfigs() {
        return new Class[] { ConfigurationMain.class };
    }
    
    @Override
    protected Class<? extends BinniePacketHandler> getPacketHandler() {
        return PacketHandler.class;
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleTextureRemap(final TextureStitchEvent.Pre event) {
        Binnie.RESOURCE.registerSprites();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleModelBake(final ModelBakeEvent event) {
        ModelManager.registerCustomModels(event);
    }
    
    static {
        modList = new ArrayList<AbstractMod>();
    }
    
    public static class PacketHandler extends BinniePacketHandler
    {
        public PacketHandler() {
            super(BinnieCore.getInstance());
        }
    }
}

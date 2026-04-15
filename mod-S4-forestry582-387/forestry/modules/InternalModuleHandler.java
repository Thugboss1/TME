// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.google.common.collect.ImmutableList;
import forestry.core.IResupplyHandler;
import forestry.core.ISaveEventHandler;
import forestry.core.IPickupHandler;
import forestry.core.network.IPacketRegistry;
import net.minecraftforge.fml.relauncher.Side;
import forestry.core.utils.Log;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedHashSet;
import forestry.api.modules.IForestryModule;
import java.util.Set;

public class InternalModuleHandler
{
    protected final Set<BlankForestryModule> modules;
    protected final Set<IForestryModule> disabledModules;
    protected final ModuleManager moduleManager;
    private Stage stage;
    
    public InternalModuleHandler(final ModuleManager moduleManager) {
        this.modules = new LinkedHashSet<BlankForestryModule>();
        this.disabledModules = new LinkedHashSet<IForestryModule>();
        this.stage = Stage.SETUP;
        this.moduleManager = moduleManager;
    }
    
    public void addModules(final Collection<IForestryModule> modules, final Collection<IForestryModule> disabledModules) {
        if (this.stage != Stage.SETUP) {
            throw new RuntimeException("Tried to register Modules outside of SETUP");
        }
        for (final IForestryModule module : modules) {
            if (!(module instanceof BlankForestryModule)) {
                continue;
            }
            this.modules.add((BlankForestryModule)module);
        }
        this.disabledModules.addAll(disabledModules);
    }
    
    public Stage getStage() {
        return this.stage;
    }
    
    public void runSetup() {
        this.stage = Stage.SETUP;
        for (final IForestryModule module : this.modules) {
            Log.debug("Setup API Start: {}", module);
            module.setupAPI();
            Log.debug("Setup API Complete: {}", module);
        }
        this.stage = Stage.SETUP_DISABLED;
        for (final IForestryModule module : this.disabledModules) {
            Log.debug("Disabled-Setup Start: {}", module);
            module.disabledSetupAPI();
            Log.debug("Disabled-Setup Complete: {}", module);
        }
        this.stage = Stage.REGISTER;
        for (final IForestryModule module : this.modules) {
            Log.debug("Register Items and Blocks Start: {}", module);
            module.registerItemsAndBlocks();
            Log.debug("Register Items and Blocks Complete: {}", module);
        }
    }
    
    public void runPreInit(final Side side) {
        this.stage = Stage.PRE_INIT;
        for (final BlankForestryModule module : this.modules) {
            Log.debug("Pre-Init Start: {}", module);
            this.registerHandlers(module, side);
            module.preInit();
            if (this.moduleManager.isModuleEnabled("forestry_compat", "buildcraft.statements")) {
                module.registerTriggers();
            }
            Log.debug("Pre-Init Complete: {}", module);
        }
    }
    
    private void registerHandlers(final BlankForestryModule module, final Side side) {
        Log.debug("Registering Handlers for Module: {}", module);
        final IPacketRegistry packetRegistry = module.getPacketRegistry();
        if (packetRegistry != null) {
            packetRegistry.registerPacketsServer();
            if (side == Side.CLIENT) {
                packetRegistry.registerPacketsClient();
            }
        }
        final IPickupHandler pickupHandler = module.getPickupHandler();
        if (pickupHandler != null) {
            ModuleManager.pickupHandlers.add(pickupHandler);
        }
        final ISaveEventHandler saveHandler = module.getSaveEventHandler();
        if (saveHandler != null) {
            ModuleManager.saveEventHandlers.add(saveHandler);
        }
        final IResupplyHandler resupplyHandler = module.getResupplyHandler();
        if (resupplyHandler != null) {
            ModuleManager.resupplyHandlers.add(resupplyHandler);
        }
    }
    
    public void runInit() {
        this.stage = Stage.INIT;
        for (final IForestryModule module : this.modules) {
            Log.debug("Init Start: {}", module);
            module.doInit();
            module.registerRecipes();
            Log.debug("Init Complete: {}", module);
        }
    }
    
    public void runPostInit() {
        this.stage = Stage.POST_INIT;
        for (final IForestryModule module : this.modules) {
            Log.debug("Post-Init Start: {}", module);
            module.postInit();
            Log.debug("Post-Init Complete: {}", module);
        }
        this.stage = Stage.FINISHED;
    }
    
    public void runRegisterBackpacksAndCrates() {
        this.stage = Stage.BACKPACKS_CRATES;
        for (final BlankForestryModule module : this.modules) {
            if (this.moduleManager.isModuleEnabled("forestry", "backpacks")) {
                Log.debug("Backpacks Start: {}", module);
                module.registerBackpackItems();
                Log.debug("Backpacks Complete: {}", module);
            }
            if (this.moduleManager.isModuleEnabled("forestry", "crates")) {
                Log.debug("Crates Start: {}", module);
                module.registerCrates();
                Log.debug("Crates Complete: {}", module);
            }
        }
    }
    
    public void runBookInit() {
        for (final IForestryModule module : this.modules) {
            Log.debug("Book Entry Registration Start: {}", module);
            Log.debug("Book Entry Registration  Complete: {}", module);
        }
    }
    
    public void processIMCMessages(final ImmutableList<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage message : messages) {
            for (final BlankForestryModule module : this.modules) {
                if (module.processIMCMessage(message)) {
                    break;
                }
            }
        }
    }
    
    public void populateChunk(final IChunkGenerator chunkProvider, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
        for (final BlankForestryModule module : this.modules) {
            module.populateChunk(chunkProvider, world, rand, chunkX, chunkZ, hasVillageGenerated);
        }
    }
    
    public void decorateBiome(final World world, final Random rand, final BlockPos pos) {
        for (final BlankForestryModule module : this.modules) {
            module.decorateBiome(world, rand, pos);
        }
    }
    
    public void populateChunkRetroGen(final World world, final Random rand, final int chunkX, final int chunkZ) {
        for (final BlankForestryModule module : this.modules) {
            module.populateChunkRetroGen(world, rand, chunkX, chunkZ);
        }
    }
    
    public List<ItemStack> getHiddenItems() {
        final List<ItemStack> hiddenItems = new ArrayList<ItemStack>();
        for (final BlankForestryModule module : this.modules) {
            module.getHiddenItems(hiddenItems);
        }
        return hiddenItems;
    }
    
    public enum Stage
    {
        SETUP, 
        SETUP_DISABLED, 
        REGISTER, 
        PRE_INIT, 
        BACKPACKS_CRATES, 
        INIT, 
        POST_INIT, 
        FINISHED;
    }
}

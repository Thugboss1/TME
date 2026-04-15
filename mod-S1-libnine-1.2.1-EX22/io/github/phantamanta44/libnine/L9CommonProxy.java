// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine;

import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.libnine.recipe.input.ItemStackInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.recipe.IRecipeList;
import net.minecraft.item.crafting.FurnaceRecipes;
import io.github.phantamanta44.libnine.recipe.type.SmeltingRecipe;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Map;
import java.util.Iterator;
import net.minecraftforge.fml.common.discovery.asm.ModAnnotation;
import net.minecraftforge.fml.relauncher.Side;
import io.github.phantamanta44.libnine.event.ModDependentEventBusSubscriber;
import net.minecraftforge.fml.common.Loader;
import java.util.List;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import javax.annotation.Nullable;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import io.github.phantamanta44.libnine.network.PacketServerSyncTileEntity;
import io.github.phantamanta44.libnine.tile.L9TileEntity;
import io.github.phantamanta44.libnine.recipe.IRecipeManager;
import io.github.phantamanta44.libnine.event.TileEntityDispatchHandler;
import io.github.phantamanta44.libnine.recipe.RecipeManager;

public class L9CommonProxy
{
    private final Registrar registrar;
    private final RecipeManager recipeManager;
    private final TileEntityDispatchHandler teDispatcher;
    
    public L9CommonProxy() {
        this.teDispatcher = new TileEntityDispatchHandler();
        this.registrar = this.initRegistrar();
        this.recipeManager = this.initRecipeManager();
    }
    
    protected Registrar initRegistrar() {
        return new Registrar();
    }
    
    protected RecipeManager initRecipeManager() {
        return new RecipeManager();
    }
    
    public Registrar getRegistrar() {
        return this.registrar;
    }
    
    public IRecipeManager getRecipeManager() {
        return this.recipeManager;
    }
    
    public TileEntityDispatchHandler getTileEntityDispatcher() {
        return this.teDispatcher;
    }
    
    public void dispatchTileUpdate(final L9TileEntity tile) {
        final BlockPos pos = tile.func_174877_v();
        this.getRegistrar().lookUpTileVirtue(tile.getClass()).getNetworkHandler().sendToAllAround((IMessage)new PacketServerSyncTileEntity(tile), new NetworkRegistry.TargetPoint(tile.func_145831_w().field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 64.0));
    }
    
    public World getAnySidedWorld() {
        return FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
    }
    
    @Nullable
    public World getDimensionWorld(final int dim) {
        return (World)DimensionManager.getWorld(dim);
    }
    
    public World getDimensionWorldStrict(final int dim) {
        final World world = this.getDimensionWorld(dim);
        if (world == null) {
            throw new IllegalStateException("Nonexistent dimension: " + dim);
        }
        return world;
    }
    
    protected void onPreInit(final FMLPreInitializationEvent event) {
        this.registrar.hookEvents();
        MinecraftForge.EVENT_BUS.register((Object)this.teDispatcher);
        this.processAnnotations(event.getAsmData());
    }
    
    private void processAnnotations(final ASMDataTable asmData) {
        final Side actualSide = FMLCommonHandler.instance().getSide();
    Label_0022:
        for (final ASMDataTable.ASMData target : asmData.getAll(RegisterTile.class.getName())) {
            final List<String> deps = target.getAnnotationInfo().get("deps");
            if (deps != null) {
                for (final String dep : deps) {
                    if (!Loader.isModLoaded(dep)) {
                        continue Label_0022;
                    }
                }
            }
            this.getRegistrar().queueTileEntityReg(target.getAnnotationInfo().get("value"), target.getClassName());
        }
        Label_0157:
        for (final ASMDataTable.ASMData annot : asmData.getAll(ModDependentEventBusSubscriber.class.getName())) {
            final Map<String, Object> data = annot.getAnnotationInfo();
            final List<Side> acceptedSides = data.get("side");
            if (acceptedSides != null && !acceptedSides.contains(actualSide)) {
                continue;
            }
            for (final String depModId : data.get("dependencies")) {
                if (!Loader.isModLoaded(depModId)) {
                    continue Label_0157;
                }
            }
            try {
                MinecraftForge.EVENT_BUS.register((Object)Class.forName(annot.getClassName()));
            }
            catch (final ClassNotFoundException e) {
                LibNine.LOGGER.warn("Failed to register mod-dependent event subscriber: " + annot.getClassName(), (Throwable)e);
            }
        }
        for (final ASMDataTable.ASMData target : asmData.getAll(InitMe.class.getName())) {
            final List<ModAnnotation.EnumHolder> sides = target.getAnnotationInfo().get("sides");
            boolean shouldContinue = true;
            if (sides != null) {
                shouldContinue = false;
                for (final ModAnnotation.EnumHolder side : sides) {
                    if (actualSide == Side.valueOf(side.getValue())) {
                        shouldContinue = true;
                    }
                }
            }
            if (shouldContinue) {
                final String modId = target.getAnnotationInfo().get("value");
                final boolean bind = modId != null && !modId.isEmpty();
                if (bind) {
                    this.getRegistrar().begin(Virtue.forMod(modId));
                }
                try {
                    String methodName = target.getObjectName();
                    methodName = methodName.substring(0, methodName.lastIndexOf(40));
                    Class.forName(target.getClassName()).getDeclaredMethod(methodName, (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                }
                catch (final Exception e2) {
                    LibNine.LOGGER.error("Failed to run initializer {}::{} for virtue {}", (Object)target.getClassName(), (Object)target.getObjectName(), (Object)modId);
                    LibNine.LOGGER.error("", (Throwable)e2);
                }
                if (!bind) {
                    continue;
                }
                this.getRegistrar().end();
            }
        }
    }
    
    protected void onInit(final FMLInitializationEvent event) {
    }
    
    protected void onPostInit(final FMLPostInitializationEvent event) {
    }
    
    protected void onLoadComplete(final FMLLoadCompleteEvent event) {
        final IRecipeList<ItemStack, ItemStackInput, ItemStackOutput, SmeltingRecipe> smeltingRecipes = this.recipeManager.getRecipeList(SmeltingRecipe.class);
        FurnaceRecipes.func_77602_a().func_77599_b().forEach((i, o) -> smeltingRecipes.add(new SmeltingRecipe(i, o)));
    }
}

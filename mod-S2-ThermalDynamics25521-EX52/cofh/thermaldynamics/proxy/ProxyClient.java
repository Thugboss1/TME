// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.proxy;

import java.util.ArrayList;
import codechicken.lib.render.block.ICCBlockRenderer;
import cofh.thermaldynamics.render.RenderDuct;
import codechicken.lib.render.block.BlockRenderingRegistry;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import cofh.thermaldynamics.duct.attachments.cover.CoverRenderer;
import cofh.thermaldynamics.render.RenderDuctFluids;
import cofh.thermaldynamics.duct.tiles.TileDuctFluid;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import cofh.thermaldynamics.render.RenderDuctItems;
import cofh.thermaldynamics.duct.tiles.TileDuctItem;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Iterator;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import cofh.thermaldynamics.duct.entity.RenderTransport;
import cofh.thermaldynamics.duct.entity.EntityTransport;
import net.minecraft.item.Item;
import codechicken.lib.model.ModelRegistryHelper;
import cofh.thermaldynamics.render.item.RenderItemCover;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.command.ICommand;
import cofh.thermaldynamics.util.CoverBlacklistCommand;
import net.minecraftforge.client.ClientCommandHandler;
import cofh.thermaldynamics.util.TickHandlerClient;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import cofh.core.render.IModelRegister;
import java.util.List;
import net.minecraft.util.EnumBlockRenderType;

public class ProxyClient extends Proxy
{
    public static EnumBlockRenderType renderType;
    private static List<IModelRegister> modelRegisters;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        MinecraftForge.EVENT_BUS.register((Object)EventHandlerClient.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)TickHandlerClient.INSTANCE);
        ClientCommandHandler.instance.func_71560_a((ICommand)new CoverBlacklistCommand());
        ModelRegistryHelper.registerItemRenderer((Item)TDItems.itemCover, RenderItemCover.INSTANCE);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTransport.class, RenderTransport::new);
        for (final IModelRegister register : ProxyClient.modelRegisters) {
            register.registerModels();
        }
    }
    
    @Override
    public void initialize(final FMLInitializationEvent event) {
        super.initialize(event);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctItem.Basic.Transparent.class, (TileEntitySpecialRenderer)RenderDuctItems.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctItem.Fast.Transparent.class, (TileEntitySpecialRenderer)RenderDuctItems.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctItem.Energy.Transparent.class, (TileEntitySpecialRenderer)RenderDuctItems.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctItem.EnergyFast.Transparent.class, (TileEntitySpecialRenderer)RenderDuctItems.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctFluid.Basic.Transparent.class, (TileEntitySpecialRenderer)RenderDuctFluids.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctFluid.Super.Transparent.class, (TileEntitySpecialRenderer)RenderDuctFluids.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctFluid.Hardened.Transparent.class, (TileEntitySpecialRenderer)RenderDuctFluids.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDuctFluid.Energy.Transparent.class, (TileEntitySpecialRenderer)RenderDuctFluids.INSTANCE);
        CoverRenderer.init();
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        BlockRenderingRegistry.registerRenderer(ProxyClient.renderType = BlockRenderingRegistry.createRenderType("thermaldynamics"), (ICCBlockRenderer)RenderDuct.INSTANCE);
    }
    
    @Override
    public boolean addIModelRegister(final IModelRegister register) {
        return ProxyClient.modelRegisters.add(register);
    }
    
    static {
        ProxyClient.modelRegisters = new ArrayList<IModelRegister>();
    }
}

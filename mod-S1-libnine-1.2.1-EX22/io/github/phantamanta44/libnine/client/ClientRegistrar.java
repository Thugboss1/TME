// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import io.github.phantamanta44.libnine.Virtue;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.Container;
import io.github.phantamanta44.libnine.gui.L9GuiHandler;
import io.github.phantamanta44.libnine.gui.GuiIdentity;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.Minecraft;
import io.github.phantamanta44.libnine.block.state.IBlockModelMapper;
import io.github.phantamanta44.libnine.block.L9BlockStated;
import io.github.phantamanta44.libnine.item.L9Item;
import java.util.LinkedList;
import io.github.phantamanta44.libnine.block.L9Block;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import io.github.phantamanta44.libnine.util.tuple.ITriple;
import java.util.List;
import io.github.phantamanta44.libnine.Registrar;

public class ClientRegistrar extends Registrar
{
    private final List<ITriple<Item, Integer, ModelResourceLocation>> rqItemModels;
    private final List<IPair<Block, IStateMapper>> rqBlockStateMappers;
    private final List<IPair<IItemColor, Item[]>> rqItemColourHandlers;
    private final List<IPair<IBlockColor, L9Block[]>> rqBlockColourHandlers;
    
    public ClientRegistrar() {
        this.rqItemModels = new LinkedList<ITriple<Item, Integer, ModelResourceLocation>>();
        this.rqBlockStateMappers = new LinkedList<IPair<Block, IStateMapper>>();
        this.rqItemColourHandlers = new LinkedList<IPair<IItemColor, Item[]>>();
        this.rqBlockColourHandlers = new LinkedList<IPair<IBlockColor, L9Block[]>>();
    }
    
    @Override
    public void queueItemModelReg(final L9Item item, final int meta, final String model, final String variant) {
        this.rqItemModels.add((ITriple<Item, Integer, ModelResourceLocation>)ITriple.of(item, meta, this.getBound().newModelResourceLocation(model, variant)));
    }
    
    @Override
    public void queueItemModelReg(final L9Item item, final int meta, final String model) {
        this.queueItemModelReg(item, meta, model, "inventory");
    }
    
    @Override
    public void queueItemModelReg(final L9Item item, final String model) {
        this.queueItemModelReg(item, 0, model);
    }
    
    @Override
    public void queueItemBlockModelReg(final L9Block block, final int meta, final String model, final String variant) {
        this.rqItemModels.add(ITriple.of((Item)block.getItemBlock(), meta, this.getBound().newModelResourceLocation(model, variant)));
    }
    
    @Override
    public void queueItemBlockModelReg(final L9Block block, final int meta, final String model) {
        this.queueItemBlockModelReg(block, meta, model, "inventory");
    }
    
    @Override
    public void queueItemBlockModelReg(final L9Block block, final String model) {
        this.queueItemBlockModelReg(block, 0, model);
    }
    
    @Override
    public void queueBlockStateMapperReg(final L9BlockStated block, final IBlockModelMapper mapper) {
        this.rqBlockStateMappers.add((IPair<Block, IStateMapper>)IPair.of(block, new StateMapperAdapter(mapper, this.getBound())));
    }
    
    @Override
    public void queueItemColourHandlerReg(final IItemColor handler, final Item... items) {
        this.rqItemColourHandlers.add(IPair.of(handler, items));
    }
    
    @Override
    public void queueBlockColourHandlerReg(final IBlockColor handler, final L9Block... blocks) {
        this.rqBlockColourHandlers.add(IPair.of(handler, blocks));
    }
    
    @Override
    public void onRegisterColourHandlers() {
        this.rqItemColourHandlers.forEach(h -> h.sprexec(Minecraft.func_71410_x().getItemColors()::func_186730_a));
        this.rqBlockColourHandlers.forEach(h -> h.sprexec(Minecraft.func_71410_x().func_184125_al()::func_186722_a));
    }
    
    @Override
    public <T extends TileEntity> void queueTESRReg(final Class<T> clazz, final TileEntitySpecialRenderer<T> renderer) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)clazz, (TileEntitySpecialRenderer)renderer);
    }
    
    @Override
    public <S extends Container, C> void queueGuiClientReg(final GuiIdentity<S, C> identity, final L9GuiHandler.IGuiFactory<S, C> factory) {
        this.getBound().getGuiHandler().registerClientGui(identity, factory);
    }
    
    @Override
    protected void hookEvents() {
        super.hookEvents();
        MinecraftForge.EVENT_BUS.register((Object)new ClientRegistrarHook());
    }
    
    private class ClientRegistrarHook
    {
        @SubscribeEvent
        public void onRegisterModels(final ModelRegistryEvent event) {
            ClientRegistrar.this.rqItemModels.forEach(m -> m.sprexec(ModelLoader::setCustomModelResourceLocation));
            ClientRegistrar.this.rqBlockStateMappers.forEach(m -> m.sprexec(ModelLoader::setCustomStateMapper));
        }
    }
    
    private static class StateMapperAdapter extends StateMapperBase
    {
        private final IBlockModelMapper mapper;
        private final Virtue virtue;
        
        StateMapperAdapter(final IBlockModelMapper mapper, final Virtue virtue) {
            this.mapper = mapper;
            this.virtue = virtue;
        }
        
        public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
            for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                this.field_178133_b.put(state, this.func_178132_a(state));
            }
            return this.field_178133_b;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState state) {
            final String model = this.mapper.getModel(state);
            final String variant = this.mapper.getVariant(state);
            return (variant == null) ? this.virtue.newModelResourceLocation(model) : this.virtue.newModelResourceLocation(model, variant);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.proxy;

import java.util.ArrayList;
import thelm.packageddraconic.client.renderer.RendererMarkedInjector;
import thelm.packageddraconic.tile.TileMarkedInjector;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import thelm.packageddraconic.client.renderer.RendererFusionCrafter;
import thelm.packageddraconic.tile.TileFusionCrafter;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import thelm.packagedauto.client.IModelRegister;
import java.util.List;

public class ClientProxy extends CommonProxy
{
    private static List<IModelRegister> modelRegisterList;
    
    @Override
    public void registerBlock(final Block block) {
        super.registerBlock(block);
        if (block instanceof IModelRegister) {
            ClientProxy.modelRegisterList.add((IModelRegister)block);
        }
    }
    
    @Override
    public void registerItem(final Item item) {
        super.registerItem(item);
        if (item instanceof IModelRegister) {
            ClientProxy.modelRegisterList.add((IModelRegister)item);
        }
    }
    
    @Override
    protected void registerModels() {
        for (final IModelRegister model : ClientProxy.modelRegisterList) {
            model.registerModels();
        }
    }
    
    @Override
    protected void registerTileEntities() {
        super.registerTileEntities();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFusionCrafter.class, (TileEntitySpecialRenderer)new RendererFusionCrafter());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileMarkedInjector.class, (TileEntitySpecialRenderer)new RendererMarkedInjector());
    }
    
    static {
        ClientProxy.modelRegisterList = new ArrayList<IModelRegister>();
    }
}

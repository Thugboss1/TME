// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.proxy;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.core.models.ModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends Proxy implements IGeneticsProxy
{
    public static final ModelManager modelManager;
    
    public static ModelManager getModelManager() {
        return ProxyClient.modelManager;
    }
    
    @Override
    public Item registerItem(final Item item) {
        getModelManager().registerItemClient(item);
        return super.registerItem(item);
    }
    
    @Override
    public Block registerBlock(final Block block) {
        getModelManager().registerBlockClient(block);
        return super.registerBlock(block);
    }
    
    @Override
    public void registerModels() {
        getModelManager().registerModels();
    }
    
    @Override
    public void registerItemAndBlockColors() {
        getModelManager().registerItemAndBlockColors();
    }
    
    static {
        modelManager = new ModelManager("genetics");
    }
}

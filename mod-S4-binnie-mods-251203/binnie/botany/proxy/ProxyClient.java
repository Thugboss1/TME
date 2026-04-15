// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.proxy;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.core.models.ModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends Proxy implements IBotanyProxy
{
    public static final ModelManager MODEL_MANAGER;
    
    @Override
    public Item registerItem(final Item item) {
        ProxyClient.MODEL_MANAGER.registerItemClient(item);
        return super.registerItem(item);
    }
    
    @Override
    public Block registerBlock(final Block block) {
        ProxyClient.MODEL_MANAGER.registerBlockClient(block);
        return super.registerBlock(block);
    }
    
    @Override
    public void registerModels() {
        ProxyClient.MODEL_MANAGER.registerModels();
    }
    
    @Override
    public void registerItemAndBlockColors() {
        ProxyClient.MODEL_MANAGER.registerItemAndBlockColors();
    }
    
    static {
        MODEL_MANAGER = new ModelManager("botany");
    }
}

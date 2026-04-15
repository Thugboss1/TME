// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.proxy;

import java.util.ArrayList;
import java.util.Iterator;
import thelm.packagedauto.client.ModelUtil;
import net.minecraftforge.common.MinecraftForge;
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
        MinecraftForge.EVENT_BUS.register((Object)new ModelUtil());
        for (final IModelRegister model : ClientProxy.modelRegisterList) {
            model.registerModels();
        }
    }
    
    static {
        ClientProxy.modelRegisterList = new ArrayList<IModelRegister>();
    }
}

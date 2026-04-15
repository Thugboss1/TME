// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item.part;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.api.AEApi;
import javax.annotation.Nullable;
import thaumicenergistics.part.PartEssentiaStorageBus;
import appeng.api.parts.IPart;
import net.minecraft.item.ItemStack;
import thaumicenergistics.item.ItemPartBase;

public class ItemEssentiaStorageBus extends ItemPartBase
{
    public ItemEssentiaStorageBus(final String id) {
        super(id);
    }
    
    @Nullable
    public IPart createPartFromItemStack(final ItemStack is) {
        return (IPart)new PartEssentiaStorageBus(this);
    }
    
    public void initModel() {
        AEApi.instance().registries().partModels().registerModels(PartEssentiaStorageBus.MODELS);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:part/essentia_storage_bus"));
    }
}

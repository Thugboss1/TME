// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item.part;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.api.AEApi;
import javax.annotation.Nullable;
import thaumicenergistics.part.PartEssentiaTerminal;
import appeng.api.parts.IPart;
import net.minecraft.item.ItemStack;
import thaumicenergistics.item.ItemPartBase;

public class ItemEssentiaTerminal extends ItemPartBase
{
    public ItemEssentiaTerminal(final String id) {
        super(id);
    }
    
    @Nullable
    public IPart createPartFromItemStack(final ItemStack stack) {
        return (IPart)new PartEssentiaTerminal(this);
    }
    
    public void initModel() {
        AEApi.instance().registries().partModels().registerModels(PartEssentiaTerminal.MODELS);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:part/essentia_terminal"));
    }
}

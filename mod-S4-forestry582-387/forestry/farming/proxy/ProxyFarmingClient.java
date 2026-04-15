// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.proxy;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.BlockModelEntry;
import forestry.farming.ModuleFarming;
import forestry.farming.models.ModelFarmBlock;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.core.models.ModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyFarmingClient extends ProxyFarming
{
    @Override
    public void initializeModels() {
        ModelManager.getInstance().registerCustomBlockModel(new BlockModelEntry(new ModelResourceLocation("forestry:ffarm"), new ModelResourceLocation("forestry:ffarm", "inventory"), (IBakedModel)new ModelFarmBlock(), ModuleFarming.getBlocks().farm));
    }
}

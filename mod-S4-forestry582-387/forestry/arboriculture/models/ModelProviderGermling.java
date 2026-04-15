// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.utils.StringUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IGermlingModelProvider;

public class ModelProviderGermling implements IGermlingModelProvider
{
    private final String name;
    private final ILeafSpriteProvider leafSpriteProvider;
    @SideOnly(Side.CLIENT)
    private ModelResourceLocation germlingModel;
    @SideOnly(Side.CLIENT)
    private ModelResourceLocation pollenModel;
    
    public ModelProviderGermling(final String uid, final ILeafSpriteProvider leafSpriteProvider) {
        final String modelName = uid.substring("forestry.".length());
        this.name = StringUtil.camelCaseToUnderscores(modelName);
        this.leafSpriteProvider = leafSpriteProvider;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager, final EnumGermlingType type) {
        if (type == EnumGermlingType.SAPLING) {
            this.germlingModel = manager.getModelLocation("germlings/sapling." + this.name);
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:germlings/sapling." + this.name) });
        }
        else if (type == EnumGermlingType.POLLEN) {
            this.pollenModel = manager.getModelLocation("pollen");
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:pollen") });
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelResourceLocation getModel(final EnumGermlingType type) {
        if (type == EnumGermlingType.POLLEN) {
            return this.pollenModel;
        }
        return this.germlingModel;
    }
    
    @Override
    public int getSpriteColor(final EnumGermlingType type, final int renderPass) {
        if (type == EnumGermlingType.POLLEN) {
            return this.leafSpriteProvider.getColor(false);
        }
        return 16777215;
    }
}

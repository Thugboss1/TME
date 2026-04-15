// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.arboriculture.IGermlingModelProvider;
import java.awt.Color;

public enum EnumSaplingType
{
    Default, 
    Jungle, 
    Conifer, 
    Fruit, 
    Poplar, 
    Palm, 
    Shrub;
    
    public IGermlingModelProvider getGermlingModelProvider(final Color leaf, final Color wood) {
        return (IGermlingModelProvider)new DefaultGermlingModelProvider(this, this, leaf, wood);
    }
    
    private static class DefaultGermlingModelProvider implements IGermlingModelProvider
    {
        private ModelResourceLocation germlingModel;
        private ModelResourceLocation pollenModel;
        private final EnumSaplingType saplingType;
        private final Color leaf;
        private final Color wood;
        private final EnumSaplingType enumSaplingType;
        
        public DefaultGermlingModelProvider(final EnumSaplingType enumSaplingType, final EnumSaplingType saplingType, final Color leaf, final Color wood) {
            this.saplingType = saplingType;
            this.wood = wood;
            this.leaf = leaf;
            this.enumSaplingType = enumSaplingType;
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels(final Item item, final IModelManager manager, final EnumGermlingType type) {
            if (type == EnumGermlingType.SAPLING) {
                this.germlingModel = manager.getModelLocation("extratrees", "saplings/tree_" + this.enumSaplingType.name());
                ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("extratrees", "saplings/tree_" + this.enumSaplingType.name()) });
            }
            if (type == EnumGermlingType.POLLEN) {
                this.pollenModel = manager.getModelLocation("pollen");
                ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:pollen") });
            }
        }
        
        public ModelResourceLocation getModel(final EnumGermlingType type) {
            if (type == EnumGermlingType.SAPLING) {
                return this.germlingModel;
            }
            if (type == EnumGermlingType.POLLEN) {
                return this.pollenModel;
            }
            return this.germlingModel;
        }
        
        public int getSpriteColor(final EnumGermlingType type, final int renderPass) {
            return (type == EnumGermlingType.SAPLING && renderPass == 0) ? this.wood.getRGB() : this.leaf.getRGB();
        }
    }
}

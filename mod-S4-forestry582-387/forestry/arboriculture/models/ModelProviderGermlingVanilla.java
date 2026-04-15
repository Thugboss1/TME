// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.IGermlingModelProvider;

public class ModelProviderGermlingVanilla implements IGermlingModelProvider
{
    private final EnumVanillaWoodType woodType;
    private final ILeafSpriteProvider leafSpriteProvider;
    private ModelResourceLocation germlingModel;
    private ModelResourceLocation pollenModel;
    
    public ModelProviderGermlingVanilla(final EnumVanillaWoodType woodType, final ILeafSpriteProvider leafSpriteProvider) {
        this.woodType = woodType;
        this.leafSpriteProvider = leafSpriteProvider;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager, final EnumGermlingType type) {
        if (type == EnumGermlingType.SAPLING) {
            switch (this.woodType) {
                case OAK: {
                    this.germlingModel = manager.getModelLocation("minecraft", "oak_sapling");
                    break;
                }
                case SPRUCE: {
                    this.germlingModel = manager.getModelLocation("minecraft", "spruce_sapling");
                    break;
                }
                case BIRCH: {
                    this.germlingModel = manager.getModelLocation("minecraft", "birch_sapling");
                    break;
                }
                case JUNGLE: {
                    this.germlingModel = manager.getModelLocation("minecraft", "jungle_sapling");
                    break;
                }
                case ACACIA: {
                    this.germlingModel = manager.getModelLocation("minecraft", "acacia_sapling");
                    break;
                }
                case DARK_OAK: {
                    this.germlingModel = manager.getModelLocation("minecraft", "dark_oak_sapling");
                    break;
                }
            }
        }
        else if (type == EnumGermlingType.POLLEN) {
            this.pollenModel = manager.getModelLocation("pollen");
        }
    }
    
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

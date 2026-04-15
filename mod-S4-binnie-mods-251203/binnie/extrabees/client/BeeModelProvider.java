// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.client;

import forestry.api.apiculture.EnumBeeType;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.BeeManager;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.apiculture.IBeeModelProvider;

public class BeeModelProvider implements IBeeModelProvider
{
    public static final BeeModelProvider instance;
    @SideOnly(Side.CLIENT)
    private static final ModelResourceLocation[] models;
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final Item item, final IModelManager manager) {
        final String beeIconDir = "bees/default/";
        final EnumBeeType beeType = BeeManager.beeRoot.getType(new ItemStack(item));
        if (beeType != null) {
            final String beeTypeNameBase = beeIconDir + beeType.toString().toLowerCase(Locale.ENGLISH);
            BeeModelProvider.models[beeType.ordinal()] = this.getModelLocation("forestry", beeTypeNameBase);
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + beeTypeNameBase) });
        }
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getModel(final EnumBeeType type) {
        return BeeModelProvider.models[type.ordinal()];
    }
    
    public ModelResourceLocation getModelLocation(final String modID, final String identifier) {
        return new ModelResourceLocation(modID + ':' + identifier, "inventory");
    }
    
    static {
        instance = new BeeModelProvider();
        models = new ModelResourceLocation[EnumBeeType.values().length];
    }
}

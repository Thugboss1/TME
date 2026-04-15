// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import forestry.apiculture.items.ItemBeeGE;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.apiculture.EnumBeeType;
import java.util.EnumMap;
import forestry.api.apiculture.IBeeModelProvider;

public class DefaultBeeModelProvider implements IBeeModelProvider
{
    public static final DefaultBeeModelProvider instance;
    @SideOnly(Side.CLIENT)
    @Nullable
    private static EnumMap<EnumBeeType, ModelResourceLocation> models;
    
    private DefaultBeeModelProvider() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final Item item, final IModelManager manager) {
        final String beeIconDir = "bees/default/";
        final EnumBeeType beeType = ((ItemBeeGE)item).getType();
        final String beeTypeNameBase = beeIconDir + beeType.toString().toLowerCase(Locale.ENGLISH);
        if (DefaultBeeModelProvider.models == null) {
            DefaultBeeModelProvider.models = new EnumMap<EnumBeeType, ModelResourceLocation>(EnumBeeType.class);
        }
        DefaultBeeModelProvider.models.put(beeType, manager.getModelLocation(beeTypeNameBase));
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + beeTypeNameBase) });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ModelResourceLocation getModel(final EnumBeeType type) {
        return DefaultBeeModelProvider.models.get(type);
    }
    
    static {
        instance = new DefaultBeeModelProvider();
    }
}

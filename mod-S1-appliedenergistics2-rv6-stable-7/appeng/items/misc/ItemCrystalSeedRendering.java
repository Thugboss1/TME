// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.misc;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import appeng.bootstrap.IItemRendering;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ItemCrystalSeedRendering extends ItemRenderingCustomizer
{
    private static final ModelResourceLocation[] MODELS_CERTUS;
    private static final ModelResourceLocation[] MODELS_FLUIX;
    private static final ModelResourceLocation[] MODELS_NETHER;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.variants((Collection<ResourceLocation>)ImmutableList.builder().add((Object[])ItemCrystalSeedRendering.MODELS_CERTUS).add((Object[])ItemCrystalSeedRendering.MODELS_FLUIX).add((Object[])ItemCrystalSeedRendering.MODELS_NETHER).build());
        rendering.meshDefinition(this.getItemMeshDefinition());
    }
    
    private ItemMeshDefinition getItemMeshDefinition() {
        return is -> {
            final int damage = ItemCrystalSeed.getProgress(is);
            final int type = damage / 600;
            int level = damage % 600 / 200;
            ModelResourceLocation[] models = null;
            switch (type) {
                case 0: {
                    models = ItemCrystalSeedRendering.MODELS_CERTUS;
                    break;
                }
                case 1: {
                    models = ItemCrystalSeedRendering.MODELS_NETHER;
                    break;
                }
                case 2: {
                    models = ItemCrystalSeedRendering.MODELS_FLUIX;
                    break;
                }
                default: {
                    models = ItemCrystalSeedRendering.MODELS_CERTUS;
                    break;
                }
            }
            if (level < 0) {
                level = 0;
            }
            else if (level >= models.length) {
                level = models.length - 1;
            }
            return models[level];
        };
    }
    
    static {
        MODELS_CERTUS = new ModelResourceLocation[] { new ModelResourceLocation("appliedenergistics2:crystal_seed_certus"), new ModelResourceLocation("appliedenergistics2:crystal_seed_certus2"), new ModelResourceLocation("appliedenergistics2:crystal_seed_certus3") };
        MODELS_FLUIX = new ModelResourceLocation[] { new ModelResourceLocation("appliedenergistics2:crystal_seed_fluix"), new ModelResourceLocation("appliedenergistics2:crystal_seed_fluix2"), new ModelResourceLocation("appliedenergistics2:crystal_seed_fluix3") };
        MODELS_NETHER = new ModelResourceLocation[] { new ModelResourceLocation("appliedenergistics2:crystal_seed_nether"), new ModelResourceLocation("appliedenergistics2:crystal_seed_nether2"), new ModelResourceLocation("appliedenergistics2:crystal_seed_nether3") };
    }
}

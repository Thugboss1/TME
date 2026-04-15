// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.registry.IRegistry;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelManager;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation", value = { Side.CLIENT })
public class MiscModels
{
    protected static final ResourceLocation SHIELD_MODEL;
    protected static final ModelResourceLocation SHIELD_MODEL_LOC;
    protected static final HashMap<ModelResourceLocation, ModelResourceLocation> ARMOR_REPLACEMENTS;
    protected static ModelManager manager;
    
    public static IBakedModel getImpetusGateShieldModel() {
        if (MiscModels.manager == null) {
            MiscModels.manager = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178126_b();
        }
        return MiscModels.manager.func_174953_a(MiscModels.SHIELD_MODEL_LOC);
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onModelBake(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        final IModel shield = ModelLoaderRegistry.getModelOrMissing(MiscModels.SHIELD_MODEL);
        final IBakedModel shieldModel = shield.bake(shield.getDefaultState(), DefaultVertexFormats.field_176600_a, ModelLoader.defaultTextureGetter());
        registry.func_82595_a((Object)MiscModels.SHIELD_MODEL_LOC, (Object)shieldModel);
        final ModelLoader loader = event.getModelLoader();
        for (final Item item : Item.field_150901_e) {
            if (item instanceof ItemArmor) {
                for (final String s : loader.func_177596_a(item)) {
                    final ModelResourceLocation model = ModelLoader.getInventoryVariant(s);
                    if (!MorphicArmorExclusions.isModelExcluded(model.toString())) {
                        final IBakedModel old = (IBakedModel)registry.func_82594_a((Object)model);
                        registry.func_82595_a((Object)model, (Object)new MorphicArmorBakedModel(old));
                        final ModelResourceLocation oldLoc = new ModelResourceLocation("thaumicaugmentation_" + model.func_110624_b() + ":" + model.func_110623_a(), model.func_177518_c());
                        registry.func_82595_a((Object)oldLoc, (Object)old);
                        MiscModels.ARMOR_REPLACEMENTS.put(model, oldLoc);
                    }
                }
            }
        }
    }
    
    public static ModelResourceLocation getOriginalArmorModel(final ModelResourceLocation loc) {
        return MiscModels.ARMOR_REPLACEMENTS.getOrDefault(loc, ModelBakery.field_177604_a);
    }
    
    static {
        SHIELD_MODEL = new ResourceLocation("thaumicaugmentation", "block/impetus_gate_shield");
        SHIELD_MODEL_LOC = new ModelResourceLocation(MiscModels.SHIELD_MODEL, "normal");
        ARMOR_REPLACEMENTS = new HashMap<ModelResourceLocation, ModelResourceLocation>();
    }
}

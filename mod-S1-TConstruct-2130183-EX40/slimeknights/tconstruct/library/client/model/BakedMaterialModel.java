// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.model;

import slimeknights.tconstruct.library.tinkering.IMaterialItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import slimeknights.tconstruct.library.materials.Material;
import gnu.trove.map.hash.THashMap;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import slimeknights.mantle.client.model.BakedWrapper;

public class BakedMaterialModel extends BakedWrapper.Perspective implements IBakedModel
{
    protected Map<String, IBakedModel> parts;
    
    public BakedMaterialModel(final IBakedModel base, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
        super(base, (ImmutableMap)transforms);
        this.parts = (Map<String, IBakedModel>)new THashMap(TinkerRegistry.getAllMaterials().size());
    }
    
    public void addMaterialModel(final Material material, final IBakedModel model) {
        this.parts.put(material.identifier, model);
    }
    
    public IBakedModel getModelByIdentifier(final String identifier) {
        final IBakedModel materialModel = this.parts.get(identifier);
        if (materialModel == null) {
            return (IBakedModel)this;
        }
        return materialModel;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return MaterialItemOverrideList.INSTANCE;
    }
    
    private static class MaterialItemOverrideList extends ItemOverrideList
    {
        static MaterialItemOverrideList INSTANCE;
        
        private MaterialItemOverrideList() {
            super((List)ImmutableList.of());
        }
        
        @Nonnull
        public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            final String id = ((IMaterialItem)stack.func_77973_b()).getMaterialID(stack);
            return ((BakedMaterialModel)originalModel).getModelByIdentifier(id);
        }
        
        static {
            MaterialItemOverrideList.INSTANCE = new MaterialItemOverrideList();
        }
    }
}

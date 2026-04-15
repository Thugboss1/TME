// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.proxy;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import forestry.core.models.BlankModel;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.registry.IRegistry;
import binnie.extrabees.modules.ModuleCore;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import binnie.extrabees.items.IItemModelProvider;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.Block;
import forestry.core.models.ModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ExtraBeesClientProxy extends ExtraBeesCommonProxy
{
    private static final ModelManager modelManager;
    
    public static ModelManager getModelManager() {
        return ExtraBeesClientProxy.modelManager;
    }
    
    private static IBakedModel bakeModelFor(final Block block) {
        return (IBakedModel)new BakedModelForBlock(block);
    }
    
    @Override
    public Item registerItem(final Item item) {
        getModelManager().registerItemClient(item);
        if (item instanceof IItemModelProvider) {
            ((IItemModelProvider)item).registerModel(item);
        }
        return super.registerItem(item);
    }
    
    @Override
    public Block registerBlock(final Block block) {
        getModelManager().registerBlockClient(block);
        return super.registerBlock(block);
    }
    
    @Override
    public void registerModel(@Nonnull final Item item, final int meta) {
        final ResourceLocation registryName = item.getRegistryName();
        Preconditions.checkNotNull((Object)registryName);
        final ModelResourceLocation inventory = new ModelResourceLocation(registryName, "inventory");
        ModelLoader.setCustomModelResourceLocation(item, meta, inventory);
    }
    
    @SubscribeEvent
    public void onModelsBaked(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        this.registerItemBlockLink(new ResourceLocation("extrabees", "ectoplasm"), ModuleCore.ectoplasm, registry);
        this.registerItemBlockLink(new ResourceLocation("extrabees", "hive"), ModuleCore.hive, registry);
    }
    
    private void registerItemBlockLink(final ResourceLocation item, final Block block, final IRegistry<ModelResourceLocation, IBakedModel> registry) {
        registry.func_82595_a((Object)new ModelResourceLocation(item, "inventory"), (Object)bakeModelFor(block));
    }
    
    static {
        modelManager = ModelManager.getInstance();
    }
    
    private static class BakedModelForBlock extends BlankModel
    {
        private final Block block;
        
        public BakedModelForBlock(final Block block) {
            this.block = block;
        }
        
        protected ItemOverrideList createOverrides() {
            return new BlockItemOverrideList(this.block);
        }
        
        private static class BlockItemOverrideList extends ItemOverrideList
        {
            private final Block block;
            
            public BlockItemOverrideList(final Block block) {
                super((List)ImmutableList.of());
                this.block = block;
            }
            
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                final Minecraft minecraft = Minecraft.func_71410_x();
                final BlockRendererDispatcher blockRendererDispatcher = minecraft.func_175602_ab();
                final BlockModelShapes blockModelShapes = blockRendererDispatcher.func_175023_a();
                final IBlockState stateFromMeta = this.block.func_176203_a(stack.func_77960_j());
                return blockModelShapes.func_178125_b(stateFromMeta);
            }
        }
    }
}

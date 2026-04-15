// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import binnie.core.util.I18N;
import binnie.core.gui.KeyBindings;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import java.io.File;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.world.World;
import java.io.IOException;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import binnie.core.liquid.FluidType;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.core.models.ModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class BinnieProxyClient extends BinnieProxy implements IBinnieProxy
{
    public static final ModelManager modelManager;
    
    public static ModelManager getModelManager() {
        return BinnieProxyClient.modelManager;
    }
    
    @Override
    public Item registerItem(final Item item) {
        getModelManager().registerItemClient(item);
        return super.registerItem(item);
    }
    
    @Override
    public Block registerBlock(final Block block) {
        getModelManager().registerBlockClient(block);
        return super.registerBlock(block);
    }
    
    @Override
    public void registerModels() {
        getModelManager().registerModels();
    }
    
    @Override
    public void reloadSprites() {
        ModelManager.reloadSprites();
    }
    
    @Override
    public void registerItemAndBlockColors() {
        getModelManager().registerItemAndBlockColors();
    }
    
    @Override
    public void registerFluidStateMapper(final Block block, final FluidType fluid) {
        final ModelResourceLocation fluidLocation = new ModelResourceLocation("binniecore:blockbinniefluid", fluid.getIdentifier());
        final StateMapperBase ignoreState = new FluidStateMapper(fluidLocation);
        ModelLoader.setCustomStateMapper(block, (IStateMapper)ignoreState);
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a(block), (ItemMeshDefinition)new FluidItemMeshDefinition(fluidLocation));
        ModelBakery.registerItemVariants(Item.func_150898_a(block), new ResourceLocation[] { (ResourceLocation)fluidLocation });
    }
    
    @Override
    public void registerSprite(final ResourceLocation location) {
        Minecraft.func_71410_x().func_147117_R().func_174942_a(location);
    }
    
    @Override
    public void registerModel(final Item item, final int meta, final ModelResourceLocation modelResourceLocation) {
        ModelLoader.setCustomModelResourceLocation(item, meta, modelResourceLocation);
    }
    
    @Override
    public void bindTexture(final ResourceLocation location) {
        this.getMinecraftInstance().func_110434_K().func_110577_a(location);
    }
    
    @Override
    public boolean checkTexture(final ResourceLocation location) {
        final SimpleTexture texture = new SimpleTexture(location);
        try {
            texture.func_110551_a(this.getMinecraftInstance().func_110442_L());
        }
        catch (final IOException e) {
            return false;
        }
        return true;
    }
    
    @Override
    public World getWorld() {
        return (World)this.getMinecraftInstance().field_71441_e;
    }
    
    @Override
    public Minecraft getMinecraftInstance() {
        return FMLClientHandler.instance().getClient();
    }
    
    @Override
    public boolean isClient() {
        return true;
    }
    
    @Override
    public boolean isServer() {
        return false;
    }
    
    @Override
    public File getDirectory() {
        return new File(".");
    }
    
    @Override
    public <T extends TileEntity> void registerTileEntity(final Class<? extends T> tile, final ResourceLocation location, final ClientSupplier<TileEntitySpecialRenderer<T>> rendererSupplier) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)tile, (TileEntitySpecialRenderer)rendererSupplier.get());
        super.registerTileEntity(tile, location, rendererSupplier);
    }
    
    @Override
    public TextureAtlasSprite getTextureAtlasSprite(final ResourceLocation location) {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString());
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public void preInit() {
        final IResourceManager manager = Minecraft.func_71410_x().func_110442_L();
        if (manager instanceof IReloadableResourceManager) {
            final IReloadableResourceManager resourceManager = (IReloadableResourceManager)manager;
            resourceManager.func_110542_a((IResourceManagerReloadListener)new StyleSheetManager());
            resourceManager.func_110542_a(resourceManager1 -> I18N.onResourceReload());
        }
    }
    
    @Override
    public void init() {
        super.init();
        KeyBindings.init();
    }
    
    static {
        modelManager = new ModelManager("binniecore");
    }
    
    private static class FluidStateMapper extends StateMapperBase
    {
        private final ModelResourceLocation fluidLocation;
        
        public FluidStateMapper(final ModelResourceLocation fluidLocation) {
            this.fluidLocation = fluidLocation;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState iBlockState) {
            return this.fluidLocation;
        }
    }
    
    private static class FluidItemMeshDefinition implements ItemMeshDefinition
    {
        private final ModelResourceLocation fluidLocation;
        
        public FluidItemMeshDefinition(final ModelResourceLocation fluidLocation) {
            this.fluidLocation = fluidLocation;
        }
        
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return this.fluidLocation;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.core;

import net.minecraft.client.renderer.entity.RenderManager;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import biomesoplenty.client.particle.EntityCurseFX;
import biomesoplenty.client.particle.EntityTrailFX;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumParticleTypes;
import biomesoplenty.api.item.BOPItems;
import biomesoplenty.api.particle.BOPParticleTypes;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.item.ItemStack;
import biomesoplenty.common.util.inventory.CreativeTabBOP;
import net.minecraft.util.NonNullList;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.init.Items;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import biomesoplenty.common.item.IColoredItem;
import net.minecraft.client.Minecraft;
import biomesoplenty.common.block.IBOPBlock;
import biomesoplenty.common.entities.item.RenderBOPBoat;
import biomesoplenty.common.entities.item.EntityBOPBoat;
import biomesoplenty.common.entities.projectiles.RenderMudball;
import biomesoplenty.common.entities.projectiles.EntityMudball;
import net.minecraft.client.renderer.entity.Render;
import biomesoplenty.common.entities.RenderWasp;
import biomesoplenty.common.entities.EntityWasp;
import net.minecraft.client.gui.GuiMainMenu;
import biomesoplenty.common.config.MiscConfigurationHandler;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class ClientProxy extends CommonProxy
{
    public static ResourceLocation[] bopTitlePanoramaPaths;
    public static ResourceLocation particleTexturesLocation;
    private static List<Block> blocksToColour;
    private static List<Item> itemsToColor;
    
    @Override
    public void registerRenderers() {
        if (MiscConfigurationHandler.overrideTitlePanorama) {
            GuiMainMenu.field_73978_o = ClientProxy.bopTitlePanoramaPaths;
        }
        registerEntityRenderer(EntityWasp.class, (Class<? extends net.minecraft.client.renderer.entity.Render<EntityWasp>>)RenderWasp.class);
        registerEntityRenderer(EntityMudball.class, RenderMudball.class);
        registerEntityRenderer(EntityBOPBoat.class, RenderBOPBoat.class);
    }
    
    @Override
    public void registerColouring() {
        for (final Block block : ClientProxy.blocksToColour) {
            final IBOPBlock bopBlock = (IBOPBlock)block;
            if (bopBlock.getBlockColor() != null) {
                Minecraft.func_71410_x().func_184125_al().func_186722_a(bopBlock.getBlockColor(), new Block[] { block });
            }
            if (bopBlock.getItemColor() != null) {
                Minecraft.func_71410_x().getItemColors().func_186731_a(bopBlock.getItemColor(), new Block[] { block });
            }
        }
        for (final Item item : ClientProxy.itemsToColor) {
            final IColoredItem coloredItem = (IColoredItem)item;
            Minecraft.func_71410_x().getItemColors().func_186730_a(coloredItem.getItemColor(), new Item[] { item });
        }
    }
    
    @Override
    public void registerItemVariantModel(final Item item, final String name, final int metadata) {
        Preconditions.checkNotNull((Object)item, (Object)("Cannot register models for null item " + name));
        Preconditions.checkArgument(item != Items.field_190931_a, (Object)("Cannot register models for air (" + name + ")"));
        ModelLoader.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("biomesoplenty:" + name) });
        ModelLoader.setCustomModelResourceLocation(item, metadata, new ModelResourceLocation("biomesoplenty:" + name, "inventory"));
    }
    
    @Override
    public void registerBlockSided(final Block block) {
        if (block instanceof IBOPBlock) {
            final IBOPBlock bopBlock = (IBOPBlock)block;
            final IProperty[] nonRenderingProperties = bopBlock.getNonRenderingProperties();
            if (nonRenderingProperties != null) {
                final IStateMapper custom_mapper = (IStateMapper)new StateMap.Builder().func_178442_a(nonRenderingProperties).func_178441_a();
                ModelLoader.setCustomStateMapper(block, custom_mapper);
            }
            if (bopBlock.getBlockColor() != null || bopBlock.getItemColor() != null) {
                ClientProxy.blocksToColour.add(block);
            }
        }
    }
    
    @Override
    public void registerItemSided(final Item item) {
        if (item.func_77614_k()) {
            final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            item.func_150895_a(CreativeTabBOP.instance, (NonNullList)subItems);
            for (final ItemStack subItem : subItems) {
                String subItemName = item.func_77667_c(subItem);
                subItemName = subItemName.substring(subItemName.indexOf(".") + 1);
                ModelLoader.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("biomesoplenty", subItemName) });
                ModelLoader.setCustomModelResourceLocation(item, subItem.func_77960_j(), new ModelResourceLocation("biomesoplenty:" + subItemName, "inventory"));
            }
        }
        else {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("biomesoplenty:" + item.delegate.name().func_110623_a(), "inventory"));
        }
        if (item instanceof IColoredItem && ((IColoredItem)item).getItemColor() != null) {
            ClientProxy.itemsToColor.add(item);
        }
    }
    
    @Override
    public void registerFluidBlockRendering(final Block block, final String name) {
        final ModelResourceLocation fluidLocation = new ModelResourceLocation("biomesoplenty:fluids", name);
        ModelLoader.setCustomStateMapper(block, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return fluidLocation;
            }
        });
    }
    
    @Override
    public void spawnParticle(final BOPParticleTypes type, final double x, final double y, final double z, final Object... info) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final World world = (World)minecraft.field_71441_e;
        if (world == null) {
            return;
        }
        Particle entityFx = null;
        switch (type) {
            case MUD: {
                final int itemId = Item.func_150891_b(BOPItems.mudball);
                minecraft.field_71441_e.func_175688_a(EnumParticleTypes.ITEM_CRACK, x, y, z, MathHelper.func_82716_a(world.field_73012_v, -0.08, 0.08), MathHelper.func_82716_a(world.field_73012_v, -0.08, 0.08), MathHelper.func_82716_a(world.field_73012_v, -0.08, 0.08), new int[] { itemId });
                return;
            }
            case PLAYER_TRAIL: {
                if (info.length < 1) {
                    throw new RuntimeException("Missing argument for trail name!");
                }
                entityFx = new EntityTrailFX(world, x, y, z, (String)info[0]);
                break;
            }
            case CURSE: {
                entityFx = new EntityCurseFX(world, x, y, z, MathHelper.func_82716_a(world.field_73012_v, -0.03, 0.03), 0.05, MathHelper.func_82716_a(world.field_73012_v, -0.03, 0.03));
                break;
            }
        }
        if (entityFx != null) {
            minecraft.field_71452_i.func_78873_a(entityFx);
        }
    }
    
    private static <E extends Entity> void registerEntityRenderer(final Class<E> entityClass, final Class<? extends Render<E>> renderClass) {
        RenderingRegistry.registerEntityRenderingHandler((Class)entityClass, (IRenderFactory)new EntityRenderFactory((Class)renderClass));
    }
    
    static {
        ClientProxy.bopTitlePanoramaPaths = new ResourceLocation[] { new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_0.png"), new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_1.png"), new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_2.png"), new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_3.png"), new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_4.png"), new ResourceLocation("biomesoplenty:textures/gui/title/background/panorama_5.png") };
        ClientProxy.particleTexturesLocation = new ResourceLocation("biomesoplenty:textures/particles/particles.png");
        ClientProxy.blocksToColour = Lists.newArrayList();
        ClientProxy.itemsToColor = Lists.newArrayList();
    }
    
    private static class EntityRenderFactory<E extends Entity> implements IRenderFactory<E>
    {
        private Class<? extends Render<E>> renderClass;
        
        private EntityRenderFactory(final Class<? extends Render<E>> renderClass) {
            this.renderClass = renderClass;
        }
        
        public Render<E> createRenderFor(final RenderManager manager) {
            Render<E> renderer = null;
            try {
                renderer = (Render<E>)this.renderClass.getConstructor(RenderManager.class).newInstance(manager);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return renderer;
        }
    }
}

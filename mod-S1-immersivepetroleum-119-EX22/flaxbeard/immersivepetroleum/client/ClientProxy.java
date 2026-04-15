// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client;

import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraftforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.minecraftforge.common.ForgeModContainer;
import java.text.DecimalFormat;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.world.biome.Biome;
import net.minecraft.client.resources.I18n;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraftforge.client.ForgeHooksClient;
import flaxbeard.immersivepetroleum.client.render.TileAutoLubricatorRenderer;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityAutoLubricator;
import flaxbeard.immersivepetroleum.client.render.MultiblockPumpjackRenderer;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityPumpjack;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import flaxbeard.immersivepetroleum.client.render.MultiblockDistillationTowerRenderer;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import flaxbeard.immersivepetroleum.common.blocks.stone.BlockTypes_IPStoneDecoration;
import flaxbeard.immersivepetroleum.client.page.ManualPageBigMultiblock;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockDistillationTower;
import java.util.ArrayList;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.api.ManualPageMultiblock;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockPumpjack;
import flaxbeard.immersivepetroleum.client.page.ManualPageSchematicCrafting;
import blusunrize.lib.manual.ManualPages;
import blusunrize.immersiveengineering.api.ManualHelper;
import blusunrize.lib.manual.IManualPage;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import flaxbeard.immersivepetroleum.client.model.ModelCoresampleExtended;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelBakery;
import flaxbeard.immersivepetroleum.common.items.ItemIPBase;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPFluid;
import java.util.Locale;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import blusunrize.immersiveengineering.client.IECustomStateMapper;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import flaxbeard.immersivepetroleum.client.render.RenderSpeedboat;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import blusunrize.lib.manual.ManualInstance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;
import flaxbeard.immersivepetroleum.common.CommonProxy;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "immersivepetroleum")
public class ClientProxy extends CommonProxy
{
    public static final String CAT_IP = "ip";
    static ManualInstance.ManualEntry resEntry;
    
    @Override
    public void preInit() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySpeedboat.class, RenderSpeedboat::new);
    }
    
    @Override
    public void preInitEnd() {
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent evt) {
        for (final Block block : IPContent.registeredIPBlocks) {
            final Item blockItem = Item.func_150898_a(block);
            final ResourceLocation loc = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
            if (loc != null) {
                if (block instanceof IEBlockInterfaces.IIEMetaBlock) {
                    final IEBlockInterfaces.IIEMetaBlock ieMetaBlock = (IEBlockInterfaces.IIEMetaBlock)block;
                    if (ieMetaBlock.useCustomStateMapper()) {
                        ModelLoader.setCustomStateMapper(block, (IStateMapper)IECustomStateMapper.getStateMapper(ieMetaBlock));
                    }
                    ModelLoader.setCustomMeshDefinition(blockItem, (ItemMeshDefinition)new ItemMeshDefinition() {
                        public ModelResourceLocation func_178113_a(final ItemStack stack) {
                            return new ModelResourceLocation(loc, "inventory");
                        }
                    });
                    int meta;
                    boolean isMD;
                    for (isMD = ((meta = ((block == IPContent.blockMetalDevice) ? 1 : 0)) != 0); meta < ieMetaBlock.getMetaEnums().length; ++meta) {
                        String location = loc.toString();
                        final String prop = ieMetaBlock.appendPropertiesToState() ? ("inventory," + ieMetaBlock.getMetaProperty().func_177701_a() + "=" + ieMetaBlock.getMetaEnums()[meta].toString().toLowerCase(Locale.US)) : null;
                        if (ieMetaBlock.useCustomStateMapper()) {
                            final String custom = ieMetaBlock.getCustomStateMapping(meta, true);
                            if (custom != null) {
                                location = location + "_" + custom;
                            }
                        }
                        try {
                            ModelLoader.setCustomModelResourceLocation(blockItem, meta, new ModelResourceLocation(location, prop));
                        }
                        catch (final NullPointerException npe) {
                            throw new RuntimeException("WELP! apparently " + ieMetaBlock + " lacks an item!", npe);
                        }
                    }
                    if (!isMD) {
                        continue;
                    }
                    ModelLoader.setCustomModelResourceLocation(blockItem, 0, new ModelResourceLocation(new ResourceLocation("immersivepetroleum", "auto_lube"), "inventory"));
                }
                else if (block instanceof BlockIPFluid) {
                    mapFluidState(block, ((BlockIPFluid)block).getFluid());
                }
                else {
                    ModelLoader.setCustomModelResourceLocation(blockItem, 0, new ModelResourceLocation(loc, "inventory"));
                }
            }
        }
        for (final Item item : IPContent.registeredIPItems) {
            if (item instanceof ItemIPBase) {
                final ItemIPBase ipMetaItem = (ItemIPBase)item;
                if (ipMetaItem.registerSubModels && ipMetaItem.getSubNames() != null && ipMetaItem.getSubNames().length > 0) {
                    for (int meta2 = 0; meta2 < ipMetaItem.getSubNames().length; ++meta2) {
                        final ResourceLocation loc2 = new ResourceLocation("immersivepetroleum", ipMetaItem.itemName + "/" + ipMetaItem.getSubNames()[meta2]);
                        ModelBakery.registerItemVariants((Item)ipMetaItem, new ResourceLocation[] { loc2 });
                        ModelLoader.setCustomModelResourceLocation((Item)ipMetaItem, meta2, new ModelResourceLocation(loc2, "inventory"));
                    }
                }
                else {
                    final ResourceLocation loc = new ResourceLocation("immersivepetroleum", ipMetaItem.itemName);
                    ModelBakery.registerItemVariants((Item)ipMetaItem, new ResourceLocation[] { loc });
                    ModelLoader.setCustomMeshDefinition((Item)ipMetaItem, (ItemMeshDefinition)new ItemMeshDefinition() {
                        public ModelResourceLocation func_178113_a(final ItemStack stack) {
                            return new ModelResourceLocation(loc, "inventory");
                        }
                    });
                }
            }
            else {
                final ResourceLocation loc3 = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)item);
                ModelBakery.registerItemVariants(item, new ResourceLocation[] { loc3 });
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMeshDefinition() {
                    public ModelResourceLocation func_178113_a(final ItemStack stack) {
                        return new ModelResourceLocation(loc3, "inventory");
                    }
                });
            }
        }
    }
    
    @Override
    public void init() {
        ShaderUtil.init();
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onModelBakeEvent(final ModelBakeEvent event) {
        final ModelResourceLocation mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", IEContent.itemCoresample.itemName), "inventory");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)new ModelCoresampleExtended());
    }
    
    @Override
    public void postInit() {
        ManualHelper.addEntry("schematics", "ip", new IManualPage[] { (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "schematics0", new Object[] { new ItemStack(IPContent.itemProjector, 1, 0) }), (IManualPage)new ManualPageSchematicCrafting(ManualHelper.getManual(), "schematics1", new ItemStack(IPContent.itemProjector, 1, 0)), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "schematics2") });
        handleReservoirManual();
        ManualHelper.addEntry("pumpjack", "ip", new IManualPage[] { (IManualPage)new ManualPageMultiblock(ManualHelper.getManual(), "pumpjack0", (MultiblockHandler.IMultiblock)MultiblockPumpjack.instance), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "pumpjack1") });
        final ArrayList<DistillationRecipe> recipeList = DistillationRecipe.recipeList;
        final List<String[]> l = new ArrayList<String[]>();
        for (final DistillationRecipe recipe : recipeList) {
            boolean first = true;
            for (final FluidStack output : recipe.fluidOutput) {
                final String inputName = recipe.input.getFluid().getLocalizedName(recipe.input);
                final String outputName = output.getFluid().getLocalizedName(output);
                final String[] test = { first ? (recipe.input.amount + " mB " + inputName) : "", output.amount + " mB " + outputName };
                l.add(test);
                first = false;
            }
        }
        final String[][] table = l.toArray(new String[0][]);
        ManualHelper.addEntry("distillationTower", "ip", new IManualPage[] { (IManualPage)new ManualPageBigMultiblock(ManualHelper.getManual(), (MultiblockHandler.IMultiblock)MultiblockDistillationTower.instance), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "distillationTower0"), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "distillationTower1"), (IManualPage)new ManualPages.Table(ManualHelper.getManual(), "distillationTower2", table, false) });
        ManualHelper.addEntry("portableGenerator", "ip", new IManualPage[] { (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "portableGenerator0", new Object[] { new ItemStack((Block)IPContent.blockMetalDevice, 1, 1) }), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "portableGenerator1") });
        ManualHelper.addEntry("speedboat", "ip", new IManualPage[] { (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat0", new Object[] { new ItemStack(IPContent.itemSpeedboat, 1, 0) }), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat1", new Object[] { new ItemStack(IPContent.itemUpgrades, 1, 2) }), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat2", new Object[] { new ItemStack(IPContent.itemUpgrades, 1, 3) }), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat3", new Object[] { new ItemStack(IPContent.itemUpgrades, 1, 1) }), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat4", new Object[] { new ItemStack(IPContent.itemUpgrades, 1, 0) }), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "speedboat5", new Object[] { new ItemStack(IPContent.itemUpgrades, 1, 4) }) });
        ManualHelper.addEntry("napalm", "ip", new IManualPage[] { (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "napalm0") });
        ManualHelper.addEntry("asphalt", "ip", new IManualPage[] { (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "asphalt0", new Object[] { new ItemStack((Block)IPContent.blockStoneDecoration, 1, BlockTypes_IPStoneDecoration.ASPHALT.getMeta()) }) });
        ManualHelper.addEntry("lubricant", "ip", new IManualPage[] { (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "lubricant0"), (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "lubricant1", new Object[] { new ItemStack(IPContent.itemOilCan) }), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "lubricant2") });
        ManualHelper.addEntry("automaticLubricator", "ip", new IManualPage[] { (IManualPage)new ManualPages.Crafting(ManualHelper.getManual(), "automaticLubricator0", new Object[] { new ItemStack((Block)IPContent.blockMetalDevice, 1, 0) }), (IManualPage)new ManualPages.Text(ManualHelper.getManual(), "automaticLubricator1") });
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityDistillationTower.TileEntityDistillationTowerParent.class, (TileEntitySpecialRenderer)new MultiblockDistillationTowerRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityPumpjack.TileEntityPumpjackParent.class, (TileEntitySpecialRenderer)new MultiblockPumpjackRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityAutoLubricator.class, (TileEntitySpecialRenderer)new TileAutoLubricatorRenderer());
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)IPContent.blockMetalDevice), 0, (Class)TileEntityAutoLubricator.class);
    }
    
    private static void mapFluidState(final Block block, final Fluid fluid) {
        final Item item = Item.func_150898_a(block);
        final FluidStateMapper mapper = new FluidStateMapper(fluid);
        if (item != null) {
            ModelLoader.registerItemVariants(item, new ResourceLocation[0]);
            ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)mapper);
        }
        ModelLoader.setCustomStateMapper(block, (IStateMapper)mapper);
    }
    
    public static void handleReservoirManual() {
        if (ManualHelper.getManual() != null) {
            final ArrayList<IManualPage> pages = new ArrayList<IManualPage>();
            pages.add((IManualPage)new ManualPages.Text(ManualHelper.getManual(), "oil0"));
            pages.add((IManualPage)new ManualPages.Text(ManualHelper.getManual(), "oil1"));
            final PumpjackHandler.ReservoirType[] array;
            final PumpjackHandler.ReservoirType[] minerals = array = PumpjackHandler.reservoirList.keySet().toArray(new PumpjackHandler.ReservoirType[0]);
            for (final PumpjackHandler.ReservoirType type : array) {
                final String name = "desc.immersivepetroleum.info.reservoir." + type.name;
                String localizedName = I18n.func_135052_a(name, new Object[0]);
                if (localizedName.equalsIgnoreCase(name)) {
                    localizedName = type.name;
                }
                final boolean isVowel = localizedName.toLowerCase().charAt(0) == 'a' || localizedName.toLowerCase().charAt(0) == 'e' || localizedName.toLowerCase().charAt(0) == 'i' || localizedName.toLowerCase().charAt(0) == 'o' || localizedName.toLowerCase().charAt(0) == 'u';
                final String aOrAn = I18n.func_135052_a(isVowel ? "ie.manual.entry.oilVowel" : "ie.manual.entry.oilConsonant", new Object[0]);
                String s0 = "";
                if (type.dimensionWhitelist != null && type.dimensionWhitelist.length > 0) {
                    String validDims = "";
                    for (final int dim : type.dimensionWhitelist) {
                        validDims = validDims + (validDims.isEmpty() ? "" : ", ") + "<dim;" + dim + ">";
                    }
                    s0 = I18n.func_135052_a("ie.manual.entry.oilDimValid", new Object[] { localizedName, validDims, aOrAn });
                }
                else if (type.dimensionBlacklist != null && type.dimensionBlacklist.length > 0) {
                    String invalidDims = "";
                    for (final int dim : type.dimensionBlacklist) {
                        invalidDims = invalidDims + (invalidDims.isEmpty() ? "" : ", ") + "<dim;" + dim + ">";
                    }
                    s0 = I18n.func_135052_a("ie.manual.entry.oilDimInvalid", new Object[] { localizedName, invalidDims, aOrAn });
                }
                else {
                    s0 = I18n.func_135052_a("ie.manual.entry.oilDimAny", new Object[] { localizedName, aOrAn });
                }
                String s2 = "";
                if (type.biomeWhitelist != null && type.biomeWhitelist.length > 0) {
                    String validBiomes = "";
                    for (final String biome : type.biomeWhitelist) {
                        for (final ResourceLocation test : Biome.field_185377_q.func_148742_b()) {
                            final Biome testBiome = (Biome)Biome.field_185377_q.func_82594_a((Object)test);
                            final String testName = PumpjackHandler.getBiomeName(testBiome);
                            if (testName != null && testName.equals(biome)) {
                                validBiomes = validBiomes + (validBiomes.isEmpty() ? "" : ", ") + PumpjackHandler.getBiomeDisplayName(testBiome.func_185359_l());
                            }
                        }
                    }
                    s2 = I18n.func_135052_a("ie.manual.entry.oilBiomeValid", new Object[] { validBiomes });
                }
                else if (type.biomeBlacklist != null && type.biomeBlacklist.length > 0) {
                    String invalidBiomes = "";
                    for (final String biome : type.biomeBlacklist) {
                        for (final ResourceLocation test : Biome.field_185377_q.func_148742_b()) {
                            final Biome testBiome = (Biome)Biome.field_185377_q.func_82594_a((Object)test);
                            final String testName = PumpjackHandler.getBiomeName(testBiome);
                            if (testName != null && testName.equals(biome)) {
                                invalidBiomes = invalidBiomes + (invalidBiomes.isEmpty() ? "" : ", ") + PumpjackHandler.getBiomeDisplayName(testBiome.func_185359_l());
                            }
                        }
                    }
                    s2 = I18n.func_135052_a("ie.manual.entry.oilBiomeInvalid", new Object[] { invalidBiomes });
                }
                else {
                    s2 = I18n.func_135052_a("ie.manual.entry.oilBiomeAny", new Object[0]);
                }
                String s3 = "";
                final Fluid fluid = FluidRegistry.getFluid(type.fluid);
                if (fluid != null) {
                    s3 = fluid.getLocalizedName(new FluidStack(fluid, 1));
                }
                final DecimalFormat f = new DecimalFormat("#,###.##");
                String s4 = "";
                if (type.replenishRate > 0) {
                    s4 = I18n.func_135052_a("ie.manual.entry.oilReplenish", new Object[] { type.replenishRate, s3 });
                }
                final String s5 = I18n.func_135052_a("ie.manual.entry.oil2", new Object[] { s0, s3, f.format(type.minSize), f.format(type.maxSize), s4, s2 });
                final UniversalBucket bucket = ForgeModContainer.getInstance().universalBucket;
                final ItemStack stack = new ItemStack((Item)bucket);
                final FluidStack fs = new FluidStack(fluid, bucket.getCapacity());
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                fluidHandler.fill(fs, true);
                final ItemStack[] displayStacks = { fluidHandler.getContainer() };
                pages.add((IManualPage)new ManualPages.ItemDisplay(ManualHelper.getManual(), s5, displayStacks));
            }
            if (ClientProxy.resEntry != null) {
                ClientProxy.resEntry.setPages((IManualPage[])pages.toArray(new IManualPage[pages.size()]));
            }
            else {
                ManualHelper.addEntry("oil", "ip", (IManualPage[])pages.toArray(new IManualPage[pages.size()]));
                ClientProxy.resEntry = ManualHelper.getManual().getEntry("oil");
            }
        }
    }
    
    @Override
    public void renderTile(final TileEntity te) {
        if (te instanceof TileEntityPumpjack.TileEntityPumpjackParent) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(1.0f, 1.0f, -2.0f);
            float pt = 0.0f;
            if (Minecraft.func_71410_x().field_71439_g != null) {
                ((TileEntityPumpjack.TileEntityPumpjackParent)te).activeTicks = (float)Minecraft.func_71410_x().field_71439_g.field_70173_aa;
                pt = Minecraft.func_71410_x().func_184121_ak();
            }
            final TileEntitySpecialRenderer<TileEntity> tesr = (TileEntitySpecialRenderer<TileEntity>)TileEntityRendererDispatcher.field_147556_a.func_147547_b(te);
            tesr.func_192841_a(te, 0.0, 0.0, 0.0, pt, 0, 0.0f);
            GlStateManager.func_179121_F();
        }
        else {
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, 1.0f, -4.0f);
            final TileEntitySpecialRenderer<TileEntity> tesr2 = (TileEntitySpecialRenderer<TileEntity>)TileEntityRendererDispatcher.field_147556_a.func_147547_b(te);
            tesr2.func_192841_a(te, 0.0, 0.0, 0.0, 0.0f, 0, 0.0f);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public void drawUpperHalfSlab(final ItemStack stack) {
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final IBlockState state = IEContent.blockMetalDecorationSlabs1.func_176203_a(stack.func_77960_j());
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.5f, 1.0f);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        blockRenderer.func_175019_b().func_178266_a(model, state, 0.75f, false);
        GlStateManager.func_179121_F();
    }
    
    static class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
    {
        public final ModelResourceLocation location;
        
        public FluidStateMapper(final Fluid fluid) {
            this.location = new ModelResourceLocation("immersivepetroleum:fluid_block", fluid.getName());
        }
        
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            return this.location;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            return this.location;
        }
    }
}

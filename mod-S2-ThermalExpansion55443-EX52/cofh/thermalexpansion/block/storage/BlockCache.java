// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.thermalfoundation.item.ItemUpgrade;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.block.BlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.StateMapper;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.thermalexpansion.render.BakeryCache;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.init.TEProps;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockCache extends BlockTEBase implements IModelRegister, IBakeryProvider, IWorldBlockTextureProvider
{
    public static boolean enable;
    public static boolean enableCreative;
    public static boolean enableSecurity;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static ItemStack[] cache;
    public static ItemStack cacheCreative;
    public static ItemBlockCache itemBlock;
    
    public BlockCache() {
        super(Material.field_151573_f);
        this.func_149663_c("cache");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b());
        this.standardGui = false;
        this.configGui = true;
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_CACHE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.BAKERY_WORLD });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (BlockCache.enable) {
            if (TEProps.creativeTabShowAllBlockLevels) {
                for (int j = 0; j <= 4; ++j) {
                    items.add((Object)BlockCache.itemBlock.setDefaultTag(new ItemStack((Block)this), j));
                }
            }
            else {
                items.add((Object)BlockCache.itemBlock.setDefaultTag(new ItemStack((Block)this), TEProps.creativeTabLevel));
            }
            if (TEProps.creativeTabShowCreative) {
                items.add((Object)BlockCache.itemBlock.setCreativeTag(new ItemStack((Block)this)));
            }
        }
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileCache();
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        if (ServerHelper.isClientWorld(world)) {
            return;
        }
        final TileCache tile = (TileCache)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player) || tile.getStoredInstance().func_190926_b()) {
            return;
        }
        int extractAmount = (!player.func_70093_af() && !player.field_71075_bZ.field_75098_d) ? 1 : tile.getStoredInstance().func_77976_d();
        final ItemStack extract = tile.extractItem(extractAmount, true);
        if (extract.func_190926_b()) {
            return;
        }
        if (!player.field_71075_bZ.field_75098_d) {
            if (!player.field_71071_by.func_70441_a(extract)) {
                if (extract.func_190916_E() == extractAmount) {
                    return;
                }
                extractAmount -= extract.func_190916_E();
            }
            tile.extractItem(extractAmount, false);
        }
        else {
            player.field_71071_by.func_70441_a(extract);
            tile.extractItem(extractAmount, false);
        }
        world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187638_cR, SoundCategory.BLOCKS, 0.4f, 0.8f);
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileCache tile = (TileCache)world.func_175625_s(pos);
            tile.isCreative = stack.func_77978_p().func_74767_n("Creative");
            tile.enchantHolding = (short)MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack), 0, 32767);
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            if (stack.func_77978_p().func_74764_b("Item")) {
                final ItemStack item = ItemHelper.readItemStackFromNBT(stack.func_77978_p().func_74775_l("Item"));
                tile.getHandler().setItem(item);
                tile.setLocked(stack.func_77978_p().func_74767_n("Lock"));
            }
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean onBlockActivatedDelegate(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileCache tile = (TileCache)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player)) {
            return false;
        }
        if (ItemHelper.isPlayerHoldingNothing(player) && player.func_70093_af()) {
            tile.setLocked(!tile.isLocked());
            if (tile.isLocked()) {
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.2f, 0.8f);
            }
            else {
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.3f, 0.5f);
            }
            return true;
        }
        boolean playSound = false;
        final ItemStack heldItem = player.func_184586_b(hand);
        final ItemStack ret = tile.insertItem(heldItem, false);
        final long time = player.getEntityData().func_74763_f("thermalexpansion:CacheClick");
        final long currentTime = world.func_82737_E();
        player.getEntityData().func_74772_a("thermalexpansion:CacheClick", currentTime);
        if (!player.field_71075_bZ.field_75098_d) {
            if (ret != heldItem) {
                player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ret);
                playSound = true;
            }
            if (!tile.getStoredInstance().func_190926_b() && currentTime - time < 15L) {
                playSound &= !insertAllItemsFromPlayer(tile, player);
            }
        }
        if (playSound) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187604_bf, SoundCategory.BLOCKS, 0.1f, 0.7f);
        }
        return true;
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (player.field_71075_bZ.field_75098_d && !player.func_70093_af()) {
            this.func_180649_a(world, pos, player);
            return false;
        }
        this.func_176208_a(world, pos, world.func_180495_p(pos), player);
        return world.func_175698_g(pos);
    }
    
    private static boolean insertAllItemsFromPlayer(final TileCache tile, final EntityPlayer player) {
        boolean playSound = false;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            if (tile.insertItem(player.field_71071_by.func_70301_a(i), true) != player.field_71071_by.func_70301_a(i)) {
                player.field_71071_by.func_70299_a(i, tile.insertItem(player.field_71071_by.func_70301_a(i), false));
                playSound = true;
            }
        }
        if (playSound) {
            tile.func_145831_w().func_184133_a((EntityPlayer)null, tile.func_174877_v(), SoundEvents.field_187604_bf, SoundCategory.BLOCKS, 0.1f, 0.7f);
        }
        return playSound;
    }
    
    public float func_180647_a(final IBlockState state, final EntityPlayer player, final World world, final BlockPos pos) {
        final ItemStack stack = player.func_184614_ca();
        if (stack.func_190926_b() || !ForgeHooks.isToolEffective((IBlockAccess)world, pos, stack)) {
            return -1.0f;
        }
        return super.func_180647_a(state, player, world, pos);
    }
    
    public NBTTagCompound getItemStackTag(final IBlockAccess world, final BlockPos pos) {
        final NBTTagCompound retTag = super.getItemStackTag(world, pos);
        final TileCache tile = (TileCache)world.func_175625_s(pos);
        if (tile != null) {
            if (tile.enchantHolding > 0) {
                CoreEnchantments.addEnchantment(retTag, CoreEnchantments.holding, (int)tile.enchantHolding);
            }
            if (!tile.getStoredInstance().func_190926_b()) {
                retTag.func_74782_a("Item", (NBTBase)ItemHelper.writeItemStackToNBT(tile.getStoredInstance(), tile.getStoredCount(), new NBTTagCompound()));
                retTag.func_74757_a("Lock", tile.lock);
            }
        }
        return retTag;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    public IBakery getBakery() {
        return (IBakery)BakeryCache.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final ItemStack stack) {
        final boolean isCreative = BlockCache.itemBlock.isCreative(stack);
        final int level = BlockCache.itemBlock.getLevel(stack);
        if (side == EnumFacing.DOWN) {
            return isCreative ? TETextures.CACHE_BOTTOM_C : TETextures.CACHE_BOTTOM[level];
        }
        if (side == EnumFacing.UP) {
            return isCreative ? TETextures.CACHE_TOP_C : TETextures.CACHE_TOP[level];
        }
        return (side != EnumFacing.NORTH) ? (isCreative ? TETextures.CACHE_SIDE_C : TETextures.CACHE_SIDE[level]) : (isCreative ? TETextures.CACHE_FACE_C : TETextures.CACHE_FACE[level]);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final IBlockState state, final BlockRenderLayer layer, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileCache) {
            final TileCache tile = (TileCache)tileEntity;
            return tile.getTexture(side.ordinal(), (layer != BlockRenderLayer.SOLID) ? 1 : 0);
        }
        return TextureUtils.getMissingSprite();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper("thermalexpansion", "cache", "cache");
        ModelLoader.setCustomModelResourceLocation((Item)BlockCache.itemBlock, 0, mapper.location);
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)mapper);
        ModelLoader.setCustomMeshDefinition((Item)BlockCache.itemBlock, (ItemMeshDefinition)mapper);
        ModelRegistryHelper.register(mapper.location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileCache tile = (TileCache)state.getValue((IUnlistedProperty)TEProps.TILE_CACHE);
            final StringBuilder builder = new StringBuilder(state.func_177230_c().getRegistryName().toString() + "|" + state.func_177230_c().func_176201_c((IBlockState)state));
            builder.append(",creative=").append(tile.isCreative);
            builder.append(",level=").append(tile.getLevel());
            builder.append(",holding=").append(tile.enchantHolding);
            builder.append(",facing=").append(tile.getFacing());
            builder.append(",scale=").append(MathHelper.clamp((tile.getStoredCount() > 0) ? (1 + tile.getScaledItemsStored(8)) : 0, 0, 8));
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockCache.itemBlock, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack) + ",creative=" + BlockCache.itemBlock.isCreative(stack) + ",level=" + BlockCache.itemBlock.getLevel(stack));
    }
    
    public boolean preInit() {
        this.setRegistryName("cache");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockCache.itemBlock = new ItemBlockCache((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockCache.itemBlock);
        TileCache.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockCache.cache = new ItemStack[5];
        for (int i = 0; i < 5; ++i) {
            BlockCache.cache[i] = BlockCache.itemBlock.setDefaultTag(new ItemStack((Block)this), i);
        }
        BlockCache.cacheCreative = BlockCache.itemBlock.setCreativeTag(new ItemStack((Block)this));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        if (BlockCache.enable) {
            RecipeHelper.addShapedRecipe(BlockCache.cache[0], new Object[] { " I ", "ICI", " P ", 'C', "chestWood", 'I', "ingotTin", 'P', ItemMaterial.redstoneServo });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!BlockCache.enableUpgradeKitCrafting || !BlockCache.enable) {
            return;
        }
        if (!BlockCache.enableClassicRecipes) {
            for (int j = 0; j < 4; ++j) {
                RecipeHelper.addShapelessUpgradeKitRecipe(BlockCache.cache[j + 1], new Object[] { BlockCache.cache[j], ItemUpgrade.upgradeIncremental[j] });
            }
            for (int j = 1; j < 4; ++j) {
                for (int k = 0; k <= j; ++k) {
                    RecipeHelper.addShapelessUpgradeKitRecipe(BlockCache.cache[j + 1], new Object[] { BlockCache.cache[k], ItemUpgrade.upgradeFull[j] });
                }
            }
        }
        for (int j = 0; j < 5; ++j) {
            RecipeHelper.addShapelessUpgradeKitRecipe(BlockCache.cacheCreative, new Object[] { BlockCache.cache[j], ItemUpgrade.upgradeCreative });
        }
    }
    
    private void addClassicRecipes() {
        if (!BlockCache.enableClassicRecipes || !BlockCache.enable) {
            return;
        }
        RecipeHelper.addShapedRecipe(BlockCache.cache[1], new Object[] { "YIY", "ICI", "YPY", 'C', "chestWood", 'I', "ingotTin", 'P', ItemMaterial.redstoneServo, 'Y', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCache.cache[1], new Object[] { " I ", "ICI", " I ", 'C', BlockCache.cache[0], 'I', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCache.cache[2], new Object[] { "YIY", "ICI", "YIY", 'C', BlockCache.cache[1], 'I', "ingotElectrum", 'Y', "blockGlassHardened" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCache.cache[3], new Object[] { " I ", "ICI", " I ", 'C', BlockCache.cache[2], 'I', "ingotSignalum" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCache.cache[4], new Object[] { " I ", "ICI", " I ", 'C', BlockCache.cache[3], 'I', "ingotEnderium" });
    }
    
    static {
        BlockCache.enable = true;
        BlockCache.enableCreative = true;
        BlockCache.enableSecurity = true;
        BlockCache.enableClassicRecipes = false;
        BlockCache.enableUpgradeKitCrafting = false;
    }
}

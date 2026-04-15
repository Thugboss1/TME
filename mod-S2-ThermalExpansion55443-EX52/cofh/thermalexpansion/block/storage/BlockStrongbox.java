// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.thermalfoundation.item.ItemUpgrade;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.block.BlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import cofh.thermalexpansion.render.RenderStrongbox;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockStrongbox extends BlockTEBase implements IModelRegister
{
    public static boolean enable;
    public static boolean enableCreative;
    public static boolean enableSecurity;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static ItemStack[] strongbox;
    public static ItemStack strongboxCreative;
    public static ItemBlockStrongbox itemBlock;
    
    public BlockStrongbox() {
        super(Material.field_151573_f);
        this.func_149663_c("strongbox");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b());
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (BlockStrongbox.enable) {
            if (TEProps.creativeTabShowAllBlockLevels) {
                for (int j = 0; j <= 4; ++j) {
                    items.add((Object)BlockStrongbox.itemBlock.setDefaultTag(new ItemStack((Block)this), j));
                }
            }
            else {
                items.add((Object)BlockStrongbox.itemBlock.setDefaultTag(new ItemStack((Block)this), TEProps.creativeTabLevel));
            }
            if (TEProps.creativeTabShowCreative) {
                items.add((Object)BlockStrongbox.itemBlock.setCreativeTag(new ItemStack((Block)this)));
            }
        }
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileStrongbox();
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileStrongbox tile = (TileStrongbox)world.func_175625_s(pos);
            tile.isCreative = stack.func_77978_p().func_74767_n("Creative");
            tile.enchantHolding = (byte)MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack), 0, CoreEnchantments.holding.func_77325_b());
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            if (stack.func_77978_p().func_74764_b("Inventory")) {
                tile.readInventoryFromNBT(stack.func_77978_p());
            }
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public NBTTagCompound getItemStackTag(final IBlockAccess world, final BlockPos pos) {
        final NBTTagCompound retTag = super.getItemStackTag(world, pos);
        final TileStrongbox tile = (TileStrongbox)world.func_175625_s(pos);
        if (tile != null) {
            if (tile.enchantHolding > 0) {
                CoreEnchantments.addEnchantment(retTag, CoreEnchantments.holding, (int)tile.enchantHolding);
            }
            tile.writeInventoryToNBT(retTag);
        }
        return retTag;
    }
    
    public ArrayList<ItemStack> dismantleBlock(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final boolean returnDrops) {
        final NBTTagCompound retTag = this.getItemStackTag((IBlockAccess)world, pos);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileStrongbox) {
            final TileStrongbox strongbox = (TileStrongbox)tile;
            Arrays.fill(strongbox.inventory = new ItemStack[strongbox.inventory.length], ItemStack.field_190927_a);
        }
        return this.dismantleDelegate(retTag, world, pos, player, returnDrops, false);
    }
    
    @SideOnly(Side.CLIENT)
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        ModelLoader.setCustomModelResourceLocation((Item)BlockStrongbox.itemBlock, 0, location);
        ModelLoader.setCustomMeshDefinition((Item)BlockStrongbox.itemBlock, stack -> location);
        ModelRegistryHelper.register(location, (IBakedModel)RenderStrongbox.INSTANCE);
    }
    
    public boolean preInit() {
        this.setRegistryName("strongbox");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockStrongbox.itemBlock = new ItemBlockStrongbox((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockStrongbox.itemBlock);
        TileStrongbox.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockStrongbox.strongbox = new ItemStack[5];
        for (int i = 0; i < 5; ++i) {
            BlockStrongbox.strongbox[i] = BlockStrongbox.itemBlock.setDefaultTag(new ItemStack((Block)this), i);
        }
        BlockStrongbox.strongboxCreative = BlockStrongbox.itemBlock.setCreativeTag(new ItemStack((Block)this));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        if (BlockStrongbox.enable) {
            RecipeHelper.addShapedRecipe(BlockStrongbox.strongbox[0], new Object[] { " I ", "ICI", " I ", 'C', "chestWood", 'I', "ingotTin" });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!BlockStrongbox.enableUpgradeKitCrafting || !BlockStrongbox.enable) {
            return;
        }
        if (!BlockStrongbox.enableClassicRecipes) {
            for (int j = 0; j < 4; ++j) {
                RecipeHelper.addShapelessUpgradeKitRecipe(BlockStrongbox.strongbox[j + 1], new Object[] { BlockStrongbox.strongbox[j], ItemUpgrade.upgradeIncremental[j] });
            }
            for (int j = 1; j < 4; ++j) {
                for (int k = 0; k <= j; ++k) {
                    RecipeHelper.addShapelessUpgradeKitRecipe(BlockStrongbox.strongbox[j + 1], new Object[] { BlockStrongbox.strongbox[k], ItemUpgrade.upgradeFull[j] });
                }
            }
        }
        for (int j = 0; j < 5; ++j) {
            RecipeHelper.addShapelessUpgradeKitRecipe(BlockStrongbox.strongboxCreative, new Object[] { BlockStrongbox.strongbox[j], ItemUpgrade.upgradeCreative });
        }
    }
    
    private void addClassicRecipes() {
        if (!BlockStrongbox.enableClassicRecipes || !BlockStrongbox.enable) {
            return;
        }
        RecipeHelper.addShapedRecipe(BlockStrongbox.strongbox[1], new Object[] { "YIY", "ICI", "YIY", 'C', "chestWood", 'I', "ingotTin", 'Y', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockStrongbox.strongbox[1], new Object[] { " I ", "ICI", " I ", 'C', BlockStrongbox.strongbox[0], 'I', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockStrongbox.strongbox[2], new Object[] { "YIY", "ICI", "YIY", 'C', BlockStrongbox.strongbox[1], 'I', "ingotElectrum", 'Y', "blockGlassHardened" });
        RecipeHelper.addShapedUpgradeRecipe(BlockStrongbox.strongbox[3], new Object[] { " I ", "ICI", " I ", 'C', BlockStrongbox.strongbox[2], 'I', "ingotSignalum" });
        RecipeHelper.addShapedUpgradeRecipe(BlockStrongbox.strongbox[4], new Object[] { " I ", "ICI", " I ", 'C', BlockStrongbox.strongbox[3], 'I', "ingotEnderium" });
    }
    
    static {
        BlockStrongbox.enable = true;
        BlockStrongbox.enableCreative = true;
        BlockStrongbox.enableSecurity = true;
        BlockStrongbox.enableClassicRecipes = false;
        BlockStrongbox.enableUpgradeKitCrafting = false;
    }
}

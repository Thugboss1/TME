// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.TilePylon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.PylonVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.Optional;
import thaumcraft.api.crafting.IInfusionStabiliser;
import vazkii.botania.api.lexicon.ILexiconable;

@Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.crafting.IInfusionStabiliser", striprefs = true)
public class BlockPylon extends BlockMod implements ILexiconable, IInfusionStabiliser
{
    private static final AxisAlignedBB AABB;
    
    public BlockPylon() {
        super(Material.field_151573_f, "pylon");
        this.func_149711_c(5.5f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149715_a(0.5f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.PYLON_VARIANT, (Comparable)PylonVariant.MANA));
        BotaniaAPI.blacklistBlockFromGaiaGuardian(this);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockPylon.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.PYLON_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((PylonVariant)state.func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > PylonVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PYLON_VARIANT, (Comparable)PylonVariant.values()[meta]);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs par2, final NonNullList<ItemStack> par3) {
        for (int i = 0; i < PylonVariant.values().length; ++i) {
            par3.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this || state.func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT) == PylonVariant.MANA) {
            return 8.0f;
        }
        return 15.0f;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePylon();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final PylonVariant variant = (PylonVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT);
        return (variant == PylonVariant.MANA) ? LexiconData.pylon : ((variant == PylonVariant.NATURA) ? LexiconData.alfhomancyIntro : LexiconData.gaiaRitual);
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return ConfigHandler.enableThaumcraftStablizers;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        final String[] names = { "mana", "natura", "gaia" };
        ModelHandler.registerCustomItemblock(this, names.length, i -> "pylon_" + names[i]);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.3125, 0.875);
    }
}

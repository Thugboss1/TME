// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.item.IFloatingFlowerVariant;
import net.minecraft.init.Items;
import vazkii.botania.api.item.IFloatingFlower;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.Botania;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.TileFloatingSpecialFlower;
import net.minecraftforge.common.property.IExtendedBlockState;
import vazkii.botania.common.block.tile.TileFloatingFlower;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.util.EnumBlockRenderType;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.Optional;
import thaumcraft.api.crafting.IInfusionStabiliser;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

@Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.crafting.IInfusionStabiliser", striprefs = true)
public class BlockFloatingFlower extends BlockMod implements ILexiconable, IInfusionStabiliser
{
    private static final AxisAlignedBB AABB;
    
    public BlockFloatingFlower() {
        this("miniIsland");
    }
    
    public BlockFloatingFlower(final String name) {
        super(Material.field_151578_c, name);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149715_a(1.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockFloatingFlower.AABB;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return ConfigHandler.staticFloaters ? EnumBlockRenderType.MODEL : EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.COLOR }, new IUnlistedProperty[] { (IUnlistedProperty)BotaniaStateProps.ISLAND_TYPE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_176765_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumDyeColor.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.func_176764_b(meta));
    }
    
    @Nonnull
    public IBlockState getExtendedState(@Nonnull IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = this.func_176221_a(state, world, pos);
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileFloatingFlower) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.ISLAND_TYPE, (Object)((TileFloatingFlower)te).getIslandType());
        }
        else if (te instanceof TileFloatingSpecialFlower) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.ISLAND_TYPE, (Object)((TileFloatingSpecialFlower)te).getIslandType());
        }
        return state;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final int hex = ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_193350_e();
        final int r = (hex & 0xFF0000) >> 16;
        final int g = (hex & 0xFF00) >> 8;
        final int b = hex & 0xFF;
        if (rand.nextDouble() < ConfigHandler.flowerParticleFrequency) {
            Botania.proxy.sparkleFX(pos.func_177958_n() + 0.3 + rand.nextFloat() * 0.5, pos.func_177956_o() + 0.5 + rand.nextFloat() * 0.5, pos.func_177952_p() + 0.3 + rand.nextFloat() * 0.5, r / 255.0f, g / 255.0f, b / 255.0f, rand.nextFloat(), 5);
        }
    }
    
    public void func_149666_a(final CreativeTabs par2, final NonNullList<ItemStack> par3) {
        for (int i = 0; i < 16; ++i) {
            par3.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b()) {
            final IFloatingFlower flower = (IFloatingFlower)world.func_175625_s(pos);
            IFloatingFlower.IslandType type = null;
            if (stack.func_77973_b() == Items.field_151126_ay) {
                type = IFloatingFlower.IslandType.SNOW;
            }
            else if (stack.func_77973_b() instanceof IFloatingFlowerVariant) {
                final IFloatingFlower.IslandType newType = ((IFloatingFlowerVariant)stack.func_77973_b()).getIslandType(stack);
                if (newType != null) {
                    type = newType;
                }
            }
            if (type != null && type != flower.getIslandType()) {
                if (!world.field_72995_K) {
                    flower.setIslandType(type);
                    VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileFloatingFlower();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.shinyFlowers;
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return ConfigHandler.enableThaumcraftStablizers;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.COLOR }).func_178441_a());
        ModelHandler.registerItemAllMeta(Item.func_150898_a((Block)this), EnumDyeColor.values().length);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.1, 0.1, 0.1, 0.9, 0.9, 0.9);
    }
}

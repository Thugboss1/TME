// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import forestry.api.core.ITextureManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.models.ModelManager;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.BlockModelEntry;
import binnie.core.models.ModelMutlipass;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import binnie.core.models.DefaultStateMapper;
import net.minecraft.util.ResourceLocation;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.creativetab.CreativeTabs;
import binnie.botany.tile.TileCeramicBrick;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import binnie.core.util.TileUtil;
import binnie.botany.tile.TileCeramic;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import binnie.botany.CreativeTabBotany;
import net.minecraft.block.material.Material;
import binnie.botany.ceramic.brick.CeramicBrickType;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.ISpriteRegister;
import forestry.core.blocks.IColoredBlock;
import binnie.botany.ceramic.brick.CeramicBrickPair;
import binnie.core.block.IMultipassBlock;
import net.minecraft.block.Block;

public class BlockCeramicBrick extends Block implements IMultipassBlock<CeramicBrickPair>, IColoredBlock, ISpriteRegister, IStateMapperRegister, IItemModelRegister
{
    private static final PropertyEnum<CeramicBrickType> TYPE;
    
    public BlockCeramicBrick() {
        super(Material.field_151576_e);
        this.func_149711_c(1.0f);
        this.func_149752_b(5.0f);
        this.setRegistryName("ceramicBrick");
        this.func_149647_a(CreativeTabBotany.INSTANCE);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, @Nullable final EntityPlayer player, final boolean willHarvest) {
        List<ItemStack> drops = new ArrayList<ItemStack>();
        final TileCeramic ceramic = TileUtil.getTile((IBlockAccess)world, pos, TileCeramic.class);
        if (ceramic != null) {
            drops = Collections.singletonList(ceramic.getStack());
        }
        final boolean hasBeenBroken = world.func_175698_g(pos);
        if (hasBeenBroken && !world.field_72995_K && drops.size() > 0 && (player == null || !player.field_71075_bZ.field_75098_d)) {
            for (final ItemStack drop : drops) {
                func_180635_a(world, pos, drop);
            }
        }
        return hasBeenBroken;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileCeramicBrick();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final EnumFlowerColor color : EnumFlowerColor.values()) {
            itemList.add((Object)new CeramicBrickPair(color, color, CeramicBrickType.TILE).getStack(1));
        }
        for (final CeramicBrickType type : CeramicBrickType.VALUES) {
            if (type.canDouble()) {
                itemList.add((Object)new CeramicBrickPair(EnumFlowerColor.Brown, EnumFlowerColor.Gold, type).getStack(1));
            }
        }
        itemList.add((Object)new CeramicBrickPair(EnumFlowerColor.Gold, EnumFlowerColor.Gold, CeramicBrickType.SPLIT).getStack(1));
        itemList.add((Object)new CeramicBrickPair(EnumFlowerColor.Brown, EnumFlowerColor.Brown, CeramicBrickType.CHEQUERED).getStack(1));
        itemList.add((Object)new CeramicBrickPair(EnumFlowerColor.Gold, EnumFlowerColor.Brown, CeramicBrickType.LARGE_BRICK).getStack(1));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        final ResourceLocation resourceLocation = new ResourceLocation("botany", "ceramicBrick");
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new DefaultStateMapper(resourceLocation));
        ModelManager.registerCustomBlockModel(new BlockModelEntry(new ModelResourceLocation(resourceLocation, "normal"), new ModelResourceLocation(resourceLocation, "inventory"), (IBakedModel)new ModelMutlipass((Class<Block>)BlockCeramicBrick.class), (Block)this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new CeramicBrickMeshDefinition());
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockCeramicBrick.TYPE }, new IUnlistedProperty[] { (IUnlistedProperty)UnlistedBlockPos.POS, (IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCeramicBrick.TYPE, (Comparable)CeramicBrickType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((CeramicBrickType)state.func_177229_b((IProperty)BlockCeramicBrick.TYPE)).ordinal();
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((IExtendedBlockState)super.getExtendedState(state, world, pos)).withProperty((IUnlistedProperty)UnlistedBlockPos.POS, (Object)pos).withProperty((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS, (Object)world);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final ItemStack stack = placer.func_184586_b(hand);
        final CeramicBrickPair pair = new CeramicBrickPair(stack);
        return this.func_176223_P().func_177226_a((IProperty)BlockCeramicBrick.TYPE, (Comparable)pair.getType());
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileCeramicBrick ceramic = TileUtil.getTile((IBlockAccess)worldIn, pos, TileCeramicBrick.class);
        if (ceramic != null) {
            final CeramicBrickPair pair = new CeramicBrickPair(stack);
            ceramic.setColors(pair.getColorFirst(), pair.getColorSecond());
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileCeramicBrick ceramic = TileUtil.getTile((IBlockAccess)world, pos, TileCeramicBrick.class);
        if (ceramic != null) {
            return ceramic.pair().getStack(1);
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
        if (world != null && pos != null) {
            final TileCeramicBrick ceramic = TileUtil.getTile(world, pos, TileCeramicBrick.class);
            if (ceramic != null) {
                if (tintIndex == 1) {
                    return ceramic.getColorFirst().getFlowerColorAllele().getColor(false);
                }
                if (tintIndex == 2) {
                    return ceramic.getColorSecond().getFlowerColorAllele().getColor(false);
                }
            }
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public int getRenderPasses() {
        return 3;
    }
    
    @SideOnly(Side.CLIENT)
    public CeramicBrickPair getInventoryKey(final ItemStack stack) {
        return new CeramicBrickPair(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public CeramicBrickPair getWorldKey(final IBlockState state) {
        final IExtendedBlockState extendedState = (IExtendedBlockState)state;
        final IBlockAccess world = (IBlockAccess)extendedState.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
        final BlockPos pos = (BlockPos)extendedState.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        final TileCeramicBrick ceramic = TileUtil.getTile(world, pos, TileCeramicBrick.class);
        if (ceramic != null) {
            return ceramic.pair();
        }
        return CeramicBrickPair.EMPTY;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite(final CeramicBrickPair type, @Nullable final EnumFacing facing, final int pass) {
        return type.getSprite(pass);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites(final ITextureManager manager) {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        for (final CeramicBrickType type : CeramicBrickType.VALUES) {
            final TextureAtlasSprite[] sprites = new TextureAtlasSprite[3];
            for (int i = 0; i < 3; ++i) {
                final ResourceLocation location = new ResourceLocation("botany:blocks/ceramic." + type.getId() + '.' + i);
                sprites[i] = textureMap.func_174942_a(location);
            }
            type.setSprites(sprites);
        }
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)CeramicBrickType.class);
    }
    
    private static class CeramicBrickMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return new ModelResourceLocation("botany:ceramicBrick", "inventory");
        }
    }
}

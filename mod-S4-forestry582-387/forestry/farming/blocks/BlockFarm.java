// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.blocks;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import forestry.farming.tiles.TileFarmPlain;
import forestry.farming.tiles.TileFarmControl;
import forestry.farming.tiles.TileFarmValve;
import forestry.farming.tiles.TileFarmHatch;
import forestry.farming.tiles.TileFarmGearbox;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import forestry.core.tiles.TileUtil;
import forestry.farming.tiles.TileFarm;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.nbt.NBTTagCompound;
import forestry.farming.models.EnumFarmBlockTexture;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.Tabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import forestry.core.blocks.BlockStructure;

public class BlockFarm extends BlockStructure
{
    public static final PropertyEnum<EnumFarmBlockType> META;
    
    public BlockFarm() {
        super(Material.field_151576_e);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockFarm.META, (Comparable)EnumFarmBlockType.PLAIN));
        this.func_149647_a(Tabs.tabAgriculture);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockFarm.META, (Comparable)EnumFarmBlockType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFarmBlockType)state.func_177229_b((IProperty)BlockFarm.META)).ordinal();
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((IExtendedBlockState)super.getExtendedState(state, world, pos)).withProperty((IUnlistedProperty)UnlistedBlockPos.POS, (Object)pos).withProperty((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS, (Object)world);
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockFarm.META }, new IUnlistedProperty[] { (IUnlistedProperty)UnlistedBlockPos.POS, (IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 6; ++i) {
            if (i != 1) {
                for (final EnumFarmBlockTexture block : EnumFarmBlockTexture.values()) {
                    final ItemStack stack = new ItemStack((Block)this, 1, i);
                    final NBTTagCompound compound = new NBTTagCompound();
                    block.saveToCompound(compound);
                    stack.func_77982_d(compound);
                    list.add((Object)stack);
                }
            }
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final List<ItemStack> drops = this.getDrops((IBlockAccess)world, pos, world.func_180495_p(pos), 0);
        if (drops.isEmpty()) {
            return super.getPickBlock(state, target, world, pos, player);
        }
        return drops.get(0);
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        if (stack.func_77978_p() == null) {
            return;
        }
        final TileFarm tile = TileUtil.getTile((IBlockAccess)world, pos, TileFarm.class);
        if (tile != null) {
            tile.setFarmBlockTexture(EnumFarmBlockTexture.getFromCompound(stack.func_77978_p()));
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K && this.canHarvestBlock((IBlockAccess)world, pos, player)) {
            final List<ItemStack> drops = this.getDrops((IBlockAccess)world, pos, world.func_180495_p(pos), 0);
            for (final ItemStack drop : drops) {
                ItemStackUtil.dropItemStackAsEntity(drop, world, pos);
            }
        }
        return world.func_175698_g(pos);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final int meta = this.func_176201_c(state);
        TileUtil.actOnTile(world, pos, TileFarm.class, farm -> {
            new ItemStack((Block)this, 1, (meta != 1) ? meta : 0);
            final ItemStack itemStack;
            final ItemStack stack = itemStack;
            final NBTTagCompound compound = new NBTTagCompound();
            farm.getFarmBlockTexture().saveToCompound(compound);
            stack.func_77982_d(compound);
            drops.add((Object)stack);
        });
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        switch (meta) {
            case 2: {
                return new TileFarmGearbox();
            }
            case 3: {
                return new TileFarmHatch();
            }
            case 4: {
                return new TileFarmValve();
            }
            case 5: {
                return new TileFarmControl();
            }
            default: {
                return new TileFarmPlain();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < 6; ++i) {
            if (i != 1) {
                ModelLoader.setCustomModelResourceLocation(item, i, new ModelResourceLocation("forestry:ffarm", "inventory"));
            }
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        return state.func_177229_b((IProperty)BlockFarm.META) == EnumFarmBlockType.CONTROL;
    }
    
    public ItemStack get(final EnumFarmBlockType type, final int amount) {
        return new ItemStack((Block)this, amount, type.ordinal());
    }
    
    static {
        META = PropertyEnum.func_177709_a("meta", (Class)EnumFarmBlockType.class);
    }
}

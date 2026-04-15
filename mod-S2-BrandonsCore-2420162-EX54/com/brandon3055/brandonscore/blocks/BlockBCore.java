// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import net.minecraft.util.EnumHand;
import com.brandon3055.brandonscore.lib.IChangeListener;
import com.brandon3055.brandonscore.lib.IRedstoneEmitter;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.brandonscore.api.IDataRetainingTile;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.HashMap;
import net.minecraft.block.material.Material;
import java.util.Map;
import com.brandon3055.brandonscore.lib.IBCoreBlock;
import net.minecraft.block.Block;

public class BlockBCore extends Block implements IBCoreBlock
{
    public static final String TILE_DATA_TAG = "BCTileData";
    protected boolean isFullCube;
    private boolean ifcSet;
    protected boolean canProvidePower;
    protected boolean hasSubItemTypes;
    public Map<Integer, String> nameOverrides;
    
    public BlockBCore() {
        this(Material.field_151576_e);
    }
    
    public BlockBCore(final Material material) {
        super(material);
        this.isFullCube = true;
        this.ifcSet = false;
        this.canProvidePower = false;
        this.hasSubItemTypes = false;
        this.nameOverrides = new HashMap<Integer, String>();
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        super.func_149666_a(tab, (NonNullList)list);
    }
    
    public BlockBCore setHarvestTool(final String toolClass, final int level) {
        this.setHarvestLevel(toolClass, level);
        return this;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = super.getPickBlock(state, target, world, pos, player);
        if (stack.func_77973_b() == Item.func_150898_a((Block)this) && stack.func_77973_b().func_77614_k()) {
            stack.func_77964_b(this.func_176201_c(state));
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IDataRetainingTile && !BrandonsCore.proxy.isCTRLKeyDown()) {
            final NBTTagCompound tileData = new NBTTagCompound();
            ((IDataRetainingTile)tile).writeToItemStack(tileData, false);
            if (!tileData.func_82582_d()) {
                ItemNBTHelper.getCompound(stack).func_74782_a("BCTileData", (NBTBase)tileData);
            }
        }
        return stack;
    }
    
    @Deprecated
    public BlockBCore setIsFullCube(final boolean value) {
        this.isFullCube = value;
        this.ifcSet = true;
        return this;
    }
    
    public boolean uberIsBlockFullCube() {
        return !this.ifcSet || this.isFullCube;
    }
    
    public BlockBCore addName(final int meta, final String name) {
        this.nameOverrides.put(meta, name);
        this.setHasSubItemTypes(true);
        return this;
    }
    
    public BlockBCore setHasSubItemTypes(final boolean hasSubItemTypes) {
        this.hasSubItemTypes = hasSubItemTypes;
        return this;
    }
    
    public boolean hasSubItemTypes() {
        return this.hasSubItemTypes;
    }
    
    public Map<Integer, String> getNameOverrides() {
        return this.nameOverrides;
    }
    
    public boolean isBlockEnabled() {
        return ModFeatureParser.isEnabled(this);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (this.hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            return tile instanceof IRedstoneEmitter || this.canProvidePower;
        }
        return super.canConnectRedstone(state, world, pos, side);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return this.canProvidePower;
    }
    
    public boolean shouldCheckWeakPower(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (this.hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            return tile instanceof IChangeListener;
        }
        return super.shouldCheckWeakPower(state, world, pos, side);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (this.hasTileEntity(blockState)) {
            final TileEntity tile = blockAccess.func_175625_s(pos);
            if (tile instanceof IRedstoneEmitter) {
                return ((IRedstoneEmitter)tile).getWeakPower(blockState, side);
            }
        }
        return super.func_180656_a(blockState, blockAccess, pos, side);
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (this.hasTileEntity(blockState)) {
            final TileEntity tile = blockAccess.func_175625_s(pos);
            if (tile instanceof IRedstoneEmitter) {
                return ((IRedstoneEmitter)tile).getStrongPower(blockState, side);
            }
        }
        return super.func_176211_b(blockState, blockAccess, pos, side);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (this.hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof IChangeListener) {
                ((IChangeListener)tile).onNeighborChange(fromPos);
            }
        }
        super.func_189540_a(state, world, pos, blockIn, fromPos);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (this.hasTileEntity(state)) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof IActivatableTile) {
                return ((IActivatableTile)tile).onBlockActivated(state, playerIn, hand, facing, hitX, hitY, hitZ);
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IDataRetainingTile && stack.func_77942_o() && stack.func_77978_p().func_74764_b("BCTileData")) {
            ((IDataRetainingTile)tile).readFromItemStack(stack.func_179543_a("BCTileData"));
        }
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack heldStack) {
        if (te instanceof IDataRetainingTile && ((IDataRetainingTile)te).saveToItem()) {
            final ItemStack stack = new ItemStack((Block)this, 1, this.func_180651_a(state));
            final NBTTagCompound tileData = new NBTTagCompound();
            ((IDataRetainingTile)te).writeToItemStack(tileData, true);
            if (!tileData.func_82582_d()) {
                ItemNBTHelper.getCompound(stack).func_74782_a("BCTileData", (NBTBase)tileData);
            }
            func_180635_a(world, pos, stack);
            world.func_175713_t(pos);
        }
        else {
            super.func_180657_a(world, player, pos, state, te, heldStack);
        }
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return this.uberIsBlockFullCube();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return this.uberIsBlockFullCube();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, world, (List)tooltip, advanced);
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("BCTileData")) {
            tooltip.add(I18n.func_135052_a("info.de.hasSavedData.txt", new Object[0]));
        }
    }
    
    public boolean overrideShareTag() {
        return false;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        return stack.func_77978_p();
    }
}

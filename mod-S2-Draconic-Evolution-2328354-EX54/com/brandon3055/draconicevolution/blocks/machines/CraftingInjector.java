// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.block.BlockDirectional;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileCraftingInjector;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCraftingInjector;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import com.brandon3055.draconicevolution.lib.PropertyStringTemp;
import com.brandon3055.draconicevolution.api.IHudDisplay;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class CraftingInjector extends BlockBCore implements ITileEntityProvider, IRenderOverride, IHudDisplay
{
    public static final PropertyStringTemp TIER;
    public static final PropertyDirection FACING;
    
    public CraftingInjector() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)CraftingInjector.TIER, (Comparable)"basic").func_177226_a((IProperty)CraftingInjector.FACING, (Comparable)EnumFacing.UP));
        this.addName(0, "crafting_injector_basic");
        this.addName(1, "crafting_injector_wyvern");
        this.addName(2, "crafting_injector_draconic");
        this.addName(3, "crafting_injector_chaotic");
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)CraftingInjector.TIER, (IProperty)CraftingInjector.FACING });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileCraftingInjector) {
            return state.func_177226_a((IProperty)CraftingInjector.FACING, (Comparable)EnumFacing.func_82600_a((int)((TileCraftingInjector)tile).facing.value));
        }
        return state;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)CraftingInjector.TIER, (Comparable)CraftingInjector.TIER.fromMeta(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return CraftingInjector.TIER.toMeta((String)state.func_177229_b((IProperty)CraftingInjector.TIER));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
        list.add((Object)new ItemStack((Block)this, 1, 1));
        list.add((Object)new ItemStack((Block)this, 1, 2));
        list.add((Object)new ItemStack((Block)this, 1, 3));
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)CraftingInjector.TIER, (Comparable)CraftingInjector.TIER.fromMeta(stack.func_77952_i())));
        super.func_180633_a(world, pos, state, placer, stack);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCraftingInjector) {
            ((TileCraftingInjector)tile).facing.value = (byte)EnumFacing.func_190914_a(pos, placer).func_176745_a();
        }
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileCraftingInjector();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileCraftingInjector)) {
            return false;
        }
        final TileCraftingInjector craftingPedestal = (TileCraftingInjector)tile;
        if (player.func_70093_af()) {
            craftingPedestal.singleItem.value = !craftingPedestal.singleItem.value;
            ChatHelper.indexedTrans((ICommandSender)player, "msg.craftingInjector.singleItem" + (craftingPedestal.singleItem.value ? "On" : "Off") + ".txt", -30553055, new Object[0]);
            craftingPedestal.getDataManager().detectAndSendChanges();
            return true;
        }
        if (!craftingPedestal.func_70301_a(0).func_190926_b()) {
            if (player.func_184614_ca().func_190926_b()) {
                player.func_184611_a(EnumHand.MAIN_HAND, craftingPedestal.func_70301_a(0));
                craftingPedestal.func_70299_a(0, ItemStack.field_190927_a);
            }
            else {
                world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, craftingPedestal.func_70301_a(0)));
                craftingPedestal.func_70299_a(0, ItemStack.field_190927_a);
            }
        }
        else {
            final ItemStack stack = player.func_184614_ca();
            final int remainder = InventoryUtils.insertItem((IInventory)craftingPedestal, stack, false);
            stack.func_190920_e(remainder);
            player.func_184611_a(EnumHand.MAIN_HAND, stack);
        }
        return true;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final EnumFacing facing = (EnumFacing)this.func_176221_a(state, source, pos).func_177229_b((IProperty)CraftingInjector.FACING);
        switch (facing) {
            case DOWN: {
                return new AxisAlignedBB(0.0625, 0.375, 0.0625, 0.9375, 1.0, 0.9375);
            }
            case UP: {
                return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.625, 0.9375);
            }
            case NORTH: {
                return new AxisAlignedBB(0.0625, 0.0625, 0.375, 0.9375, 0.9375, 1.0);
            }
            case SOUTH: {
                return new AxisAlignedBB(0.0625, 0.0625, 0.0, 0.9375, 0.9375, 0.625);
            }
            case WEST: {
                return new AxisAlignedBB(0.375, 0.0625, 0.0625, 1.0, 0.9375, 0.9375);
            }
            case EAST: {
                return new AxisAlignedBB(0.0, 0.0625, 0.0625, 0.625, 0.9375, 0.9375);
            }
            default: {
                return super.func_185496_a(state, source, pos);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCraftingInjector.class, (TileEntitySpecialRenderer)new RenderTileCraftingInjector());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayList) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileCraftingInjector)) {
            return;
        }
        displayList.add(InfoHelper.HITC() + I18n.func_135052_a("msg.craftingInjector.singleItem" + (((TileCraftingInjector)te).singleItem.value ? "On" : "Off") + ".txt", new Object[0]));
    }
    
    static {
        TIER = new PropertyStringTemp("tier", new String[] { "basic", "wyvern", "draconic", "chaotic" });
        FACING = BlockDirectional.field_176387_N;
    }
}

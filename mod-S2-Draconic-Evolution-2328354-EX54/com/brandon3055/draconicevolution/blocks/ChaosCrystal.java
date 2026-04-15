// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileChaosCrystal;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.DamageSource;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ChaosCrystal extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    private static String[] naughtyList;
    private static DamageSource punishment;
    
    public ChaosCrystal() {
        this.func_149711_c(100.0f);
        this.func_149752_b(6000000.0f);
        this.func_149722_s();
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public float func_176195_g(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileChaosCrystal tile = (world.func_175625_s(pos) instanceof TileChaosCrystal) ? world.func_175625_s(pos) : null;
        if (tile != null) {
            return tile.guardianDefeated.value ? 100.0f : -1.0f;
        }
        return super.func_176195_g(blockState, world, pos);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileChaosCrystal();
    }
    
    @Nullable
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return (Item)DEFeatures.chaosShard;
    }
    
    public int func_149745_a(final Random random) {
        return 5;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public void func_180652_a(final World worldIn, final BlockPos pos, final Explosion explosionIn) {
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!world.field_72995_K && tile instanceof TileChaosCrystal) {
            ((TileChaosCrystal)tile).detonate();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (placer instanceof EntityPlayer && ((EntityPlayer)placer).field_71075_bZ.field_75098_d) {
            final TileEntity tile = world.func_175625_s(pos);
            if (!world.field_72995_K && tile instanceof TileChaosCrystal) {
                ((TileChaosCrystal)tile).setLockPos();
                ((TileChaosCrystal)tile).guardianDefeated.value = true;
            }
        }
        else {
            placer.func_70097_a(ChaosCrystal.punishment, Float.MAX_VALUE);
        }
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        final List<EntityPlayer> players = world.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(pos, pos.func_177982_a(1, 1, 1)).func_72314_b(15.0, 15.0, 15.0));
        for (final EntityPlayer player : players) {
            if (player.field_71075_bZ.field_75098_d) {
                return;
            }
            if (!player.func_184614_ca().func_190926_b()) {
                for (final String s : ChaosCrystal.naughtyList) {
                    if (player.func_184614_ca().func_77977_a().equals(s)) {
                        player.func_70097_a(ChaosCrystal.punishment, Float.MAX_VALUE);
                    }
                }
            }
            if (player.func_184592_cb().func_190926_b()) {
                continue;
            }
            for (final String s : ChaosCrystal.naughtyList) {
                if (player.func_184592_cb().func_77977_a().equals(s)) {
                    player.func_70097_a(ChaosCrystal.punishment, Float.MAX_VALUE);
                }
            }
        }
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileChaosCrystal.class, (TileEntitySpecialRenderer)new RenderTileChaosCrystal());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    static {
        ChaosCrystal.naughtyList = new String[] { "item.blockMover", "tile.CardboardBox", "item.WandCasting" };
        ChaosCrystal.punishment = new DamageSource("chrystalMoved").func_76359_i().func_76348_h().func_151518_m();
    }
}

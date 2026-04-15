// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.utils.SoundUtil;
import com.zeitheron.hammercore.utils.NBTUtils;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.Entity;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;
import com.zeitheron.hammercore.utils.WorldUtil;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.items.ItemsTC;
import com.zeitheron.thaumicadditions.api.seals.SealManager;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import net.minecraft.util.SoundCategory;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.RayTraceResult;
import java.util.Arrays;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.utils.EnumRotation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import com.zeitheron.hammercore.utils.color.ColorNamePicker;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.ITileEntityProvider;
import com.zeitheron.thaumicadditions.blocks.def.BlockRendered;

public class BlockSeal extends BlockRendered implements ITileEntityProvider, ITileBlock<TileSeal>
{
    public static final AxisAlignedBB[] SEAL_BOUNDS;
    private static final int[] RGBs;
    
    public BlockSeal() {
        super(Material.field_151576_e);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_149663_c("seal");
        this.setHarvestLevel("pickaxe", -1);
        this.func_149711_c(1.0f);
        this.func_149752_b(1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        int[] rgb = BlockSeal.RGBs;
        String col = "#FFFFFF";
        if (stack.func_77942_o()) {
            rgb = stack.func_77978_p().func_74759_k("RGB");
        }
        if (rgb == null || rgb.length < 3) {
            rgb = BlockSeal.RGBs;
        }
        if (rgb.length >= 3) {
            col = "#" + Integer.toHexString(rgb[0] << 16 | rgb[1] << 8 | rgb[2]);
        }
        final String name = ColorNamePicker.getColorNameFromRgb(rgb[0], rgb[1], rgb[2]);
        tooltip.add(I18n.func_135052_a(this.func_149739_a() + ".desc", new Object[0]).replace("@COLOR", advanced.func_194127_a() ? (name + " (" + col.toUpperCase() + ")") : name));
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return this.canStay(worldIn, pos, side);
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return false;
    }
    
    public boolean canStay(final World world, final BlockPos pos, final EnumFacing face) {
        return world == null || face == null || pos == null || !world.func_175667_e(pos.func_177972_a(face.func_176734_d())) || world.func_180495_p(pos.func_177972_a(face.func_176734_d())).isSideSolid((IBlockAccess)world, pos, face);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnumRotation.EFACING });
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileSeal();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockSeal.SEAL_BOUNDS[((EnumFacing)state.func_177229_b((IProperty)EnumRotation.EFACING)).func_176734_d().ordinal()];
    }
    
    public ItemStack getDrop(final WorldLocation loc) {
        final TileSeal seal = (TileSeal)loc.getTileOfType((Class)TileSeal.class);
        if (seal != null) {
            return seal.stack.get().func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return Arrays.asList(new ItemStack[0]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)EnumRotation.EFACING)).ordinal();
    }
    
    @Override
    public String getParticleSprite(final World world, final BlockPos pos) {
        return "thaumadditions:blocks/seal_base";
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return this.getDrop(new WorldLocation(world, pos));
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)EnumRotation.EFACING, (Comparable)facing);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EnumRotation.EFACING, (Comparable)EnumFacing.field_82609_l[meta % 6]);
    }
    
    public Class<TileSeal> getTileClass() {
        return TileSeal.class;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileSeal ts = (TileSeal)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSeal.class);
        if (ts != null && ts.orientation != null && !this.canStay(worldIn, pos, ts.orientation)) {
            func_180635_a(worldIn, pos, this.getDrop(new WorldLocation(worldIn, pos)));
            worldIn.func_175698_g(pos);
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileSeal seal = (TileSeal)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSeal.class);
        if (seal != null && !playerIn.func_184586_b(hand).func_190926_b() && playerIn.func_184586_b(hand).func_77973_b() == ItemsTAR.SEAL_GLOBE) {
            TAReconstructed.proxy.viewSeal(seal);
            if (!worldIn.field_72995_K) {
                HammerCore.audioProxy.playSoundAt(worldIn, "thaumadditions:rune_set", pos, 0.5f, 1.0f, SoundCategory.PLAYERS);
            }
            return true;
        }
        if (seal != null && !worldIn.field_72995_K) {
            final ItemStack stack = playerIn.func_184586_b(hand);
            final Aspect a = (stack.func_190926_b() || stack.func_77973_b() != ItemsTAR.SEAL_SYMBOL) ? null : ItemSealSymbol.getAspect(stack);
            if (a != null && seal.getSymbol(2) == null) {
                if (seal.getSymbol(0) == null) {
                    seal.setSymbol(0, a);
                }
                else if (seal.getSymbol(1) == null) {
                    seal.setSymbol(1, a);
                }
                else {
                    seal.setSymbol(2, a);
                }
                playerIn.func_184586_b(hand).func_190918_g(1);
                HammerCore.audioProxy.playSoundAt(worldIn, "thaumadditions:rune_set", pos, 0.5f, 1.0f, SoundCategory.BLOCKS);
                HCNet.swingArm(playerIn, hand);
                final SealInstance old = seal.instance;
                seal.instance = SealManager.makeInstance(seal, seal.combination, seal.optInstNBT);
                if (old != null) {
                    old.onSealBreak();
                }
                return false;
            }
            if (!playerIn.func_184586_b(hand).func_190926_b() && playerIn.func_184586_b(hand).func_77973_b() == ItemsTC.casterBasic && seal.getSymbol(0) != null) {
                for (int i = 2; i >= 0; --i) {
                    if (seal.getSymbol(i) != null && seal.getSymbol(i) != null) {
                        final Aspect as = seal.getSymbol(i);
                        seal.setSymbol(i, null);
                        if (worldIn.field_73012_v.nextInt(100) > 10) {
                            WorldUtil.spawnItemStack(worldIn, pos, ItemSealSymbol.createItem(as, 1));
                        }
                        else {
                            HammerCore.audioProxy.playSoundAt(worldIn, "thaumadditions:fizz", pos, 0.5f, 1.0f, SoundCategory.BLOCKS);
                        }
                        HammerCore.audioProxy.playSoundAt(worldIn, "thaumcraft:zap", pos, 0.5f, 1.0f, SoundCategory.BLOCKS);
                        HCNet.swingArm(playerIn, hand);
                        return false;
                    }
                }
            }
            final SealInstance j = seal.instance;
            if (j != null && j.onSealActivated(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ)) {
                HCNet.swingArm(playerIn, hand);
            }
        }
        return false;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        TileSeal seal = (TileSeal)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSeal.class);
        if (seal == null) {
            worldIn.func_175690_a(pos, (TileEntity)(seal = new TileSeal()));
        }
        if (seal != null) {
            final ItemStack stack2 = stack.func_77946_l();
            stack2.func_190920_e(1);
            seal.stack.set(stack2);
            seal.placer.set((Object)placer.func_70005_c_());
        }
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        final TileSeal tile = (TileSeal)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSeal.class);
        if (tile != null && tile.instance != null) {
            tile.instance.onEntityCollisionWithSeal(worldIn, pos, state, entityIn);
        }
        super.func_180634_a(worldIn, pos, state, entityIn);
    }
    
    @SubscribeEvent
    public void interact(final PlayerInteractEvent e) {
        final EntityPlayer player = e.getEntityPlayer();
        final EnumHand hand = e.getHand();
        final ItemStack held = player.func_184586_b(hand);
        final BlockPos pos = e.getPos();
        if (!held.func_190926_b() && held.func_77973_b() == Item.func_150898_a((Block)this)) {
            final ItemStack copy = held.func_77946_l();
            copy.func_190920_e(1);
            final IBlockState state = player.field_70170_p.func_180495_p(pos);
            if (state.func_177230_c() == Blocks.field_150383_bp) {
                final int fill = (int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a);
                if (fill > 0 && copy.func_77942_o() && copy.func_77978_p().func_150297_b("RGB", 11)) {
                    held.func_190918_g(1);
                    player.field_70170_p.func_180501_a(pos, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)(fill - 1)), 3);
                    NBTUtils.removeTagFromItemStack(copy, "RGB");
                    SoundUtil.playSoundEffect(player.field_70170_p, "item.bucket.fill", pos, 0.5f, 1.0f, SoundCategory.PLAYERS);
                    if (!player.field_71071_by.func_70441_a(copy) && !player.field_70170_p.field_72995_K) {
                        WorldUtil.spawnItemStack(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, copy);
                    }
                    e.setCancellationResult(EnumActionResult.SUCCESS);
                    e.setCanceled(true);
                }
            }
        }
    }
    
    static {
        SEAL_BOUNDS = new AxisAlignedBB[] { new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.0625, 0.6875), new AxisAlignedBB(0.3125, 0.875, 0.3125, 0.6875, 1.0, 0.6875), new AxisAlignedBB(0.3125, 0.3125, 0.0, 0.6875, 0.6875, 0.0625), new AxisAlignedBB(0.3125, 0.3125, 0.875, 0.6875, 0.6875, 1.0), new AxisAlignedBB(0.0, 0.3125, 0.3125, 0.0625, 0.6875, 0.6875), new AxisAlignedBB(0.875, 0.3125, 0.3125, 1.0, 0.6875, 0.6875) };
        RGBs = new int[] { 255, 0, 0 };
    }
}

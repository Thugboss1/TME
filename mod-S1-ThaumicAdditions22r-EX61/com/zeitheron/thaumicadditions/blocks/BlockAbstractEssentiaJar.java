// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thaumcraft.common.tiles.essentia.TileAlembic;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.item.ItemBlock;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import thaumcraft.common.items.consumables.ItemPhial;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.SoundType;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.IItemBlock;
import thaumcraft.api.blocks.ILabelable;
import com.zeitheron.hammercore.internal.blocks.base.BlockTileHC;
import com.zeitheron.thaumicadditions.tiles.TileAbstractJarFillable;

public class BlockAbstractEssentiaJar<T extends TileAbstractJarFillable> extends BlockTileHC<T> implements ILabelable, IItemBlock
{
    public static boolean spillEssentia;
    public final int capacity;
    public final BlockAbstractJarItem itemBlock;
    
    public BlockAbstractEssentiaJar(final Class<T> t, final int capacity, final String name) {
        super(Material.field_151592_s, (Class)t, name);
        this.itemBlock = new BlockAbstractJarItem(this);
        this.capacity = capacity;
        this.func_149711_c(0.3f);
        this.func_149672_a(SoundsTC.JAR);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess p_193383_1_, final IBlockState p_193383_2_, final BlockPos p_193383_3_, final EnumFacing p_193383_4_) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileAbstractJarFillable te = (TileAbstractJarFillable)Cast.cast((Object)world.func_175625_s(pos), (Class)TileAbstractJarFillable.class);
        if (te != null) {
            final ItemStack drop = new ItemStack((Block)this, 1);
            if (te.amount > 0) {
                ((BlockAbstractJarItem)drop.func_77973_b()).setAspects(drop, new AspectList().add(te.aspect, te.amount));
            }
            if (te.aspectFilter != null) {
                if (!drop.func_77942_o()) {
                    drop.func_77982_d(new NBTTagCompound());
                }
                drop.func_77978_p().func_74778_a("AspectFilter", te.aspectFilter.getTag());
            }
            return drop;
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    public SoundType func_185467_w() {
        return SoundsTC.JAR;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.75, 0.8125);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176203_a(meta);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        BlockAbstractEssentiaJar.spillEssentia = false;
        super.func_180663_b(worldIn, pos, state);
        BlockAbstractEssentiaJar.spillEssentia = true;
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TileAbstractJarFillable) {
            this.spawnFilledJar(worldIn, pos, state, (TileAbstractJarFillable)te);
        }
        else {
            super.func_180653_a(worldIn, pos, state, chance, fortune);
        }
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        if (te instanceof TileAbstractJarFillable) {
            this.spawnFilledJar(worldIn, pos, state, (TileAbstractJarFillable)te);
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, (TileEntity)null, stack);
        }
    }
    
    private void spawnFilledJar(final World world, final BlockPos pos, final IBlockState state, final TileAbstractJarFillable te) {
        final ItemStack drop = new ItemStack((Block)this, 1, this.func_176201_c(state));
        if (te.amount > 0) {
            ((BlockAbstractJarItem)drop.func_77973_b()).setAspects(drop, new AspectList().add(te.aspect, te.amount));
        }
        if (te.aspectFilter != null) {
            if (!drop.func_77942_o()) {
                drop.func_77982_d(new NBTTagCompound());
            }
            drop.func_77978_p().func_74778_a("AspectFilter", te.aspectFilter.getTag());
        }
        if (te.blocked) {
            Block.func_180635_a(world, pos, new ItemStack(ItemsTC.jarBrace));
        }
        Block.func_180635_a(world, pos, drop);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase ent, final ItemStack stack) {
        final int l = MathHelper.func_76128_c(ent.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAbstractJarFillable) {
            if (l == 0) {
                ((TileAbstractJarFillable)tile).facing = 2;
            }
            if (l == 1) {
                ((TileAbstractJarFillable)tile).facing = 5;
            }
            if (l == 2) {
                ((TileAbstractJarFillable)tile).facing = 3;
            }
            if (l == 3) {
                ((TileAbstractJarFillable)tile).facing = 4;
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = world.func_175625_s(pos);
        if (te != null && te instanceof TileAbstractJarFillable && !player.func_184586_b(hand).func_190926_b() && player.func_184586_b(hand).func_77973_b() == ItemsTC.phial) {
            final TileAbstractJarFillable tile = (TileAbstractJarFillable)te;
            final ItemPhial ip = (ItemPhial)ItemsTC.phial;
            if (player.func_184586_b(hand).func_77952_i() == 0 && tile.amount >= 10) {
                if (world.field_72995_K) {
                    return true;
                }
                final Aspect asp = tile.aspect;
                if (asp != null && tile.takeFromContainer(asp, 10)) {
                    player.func_184586_b(hand).func_190918_g(1);
                    final ItemStack phial = new ItemStack((Item)ip, 1, 1);
                    ip.setAspects(phial, new AspectList().add(asp, 10));
                    if (!player.field_71071_by.func_70441_a(phial)) {
                        world.func_72838_d((Entity)new EntityItem(world, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), phial));
                    }
                    SoundUtil.playSoundEffect(world, SoundEvents.field_187615_H.getRegistryName().toString(), pos, 0.5f, 1.0f, SoundCategory.PLAYERS);
                    player.field_71069_bz.func_75142_b();
                    return true;
                }
            }
            else {
                final AspectList al;
                if ((al = ip.getAspects(player.func_184586_b(hand))) != null && al.size() == 1) {
                    final Aspect aspect = al.getAspects()[0];
                    if (player.func_184586_b(hand).func_77952_i() != 0 && tile.amount <= tile.getCapacity() - 10 && tile.doesContainerAccept(aspect)) {
                        if (world.field_72995_K) {
                            return true;
                        }
                        if (tile.addToContainer(aspect, 10) == 0) {
                            world.markAndNotifyBlock(pos, world.func_175726_f(pos), state, state, 3);
                            tile.syncTile(true);
                            player.func_184586_b(hand).func_190918_g(1);
                            if (!player.field_71071_by.func_70441_a(new ItemStack((Item)ip, 1, 0))) {
                                world.func_72838_d((Entity)new EntityItem(world, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), new ItemStack((Item)ip, 1, 0)));
                            }
                            SoundUtil.playSoundEffect(world, SoundEvents.field_191241_J.getRegistryName().toString(), pos, 0.5f, 1.0f, SoundCategory.PLAYERS);
                            player.field_71069_bz.func_75142_b();
                            return true;
                        }
                    }
                }
            }
        }
        else if (te != null && te instanceof TileAbstractJarFillable && !((TileAbstractJarFillable)te).blocked && player.func_184586_b(hand).func_77973_b() == ItemsTC.jarBrace) {
            ((TileAbstractJarFillable)te).blocked = true;
            player.func_184586_b(hand).func_190918_g(1);
            if (world.field_72995_K) {
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundsTC.key, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
            }
            else {
                te.func_70296_d();
            }
        }
        else if (te != null && te instanceof TileAbstractJarFillable && player.func_70093_af() && ((TileAbstractJarFillable)te).aspectFilter != null && side.ordinal() == ((TileAbstractJarFillable)te).facing) {
            ((TileAbstractJarFillable)te).aspectFilter = null;
            if (world.field_72995_K) {
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundsTC.page, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
            }
            else {
                world.func_72838_d((Entity)new EntityItem(world, (double)(pos.func_177958_n() + 0.5f + side.func_82601_c() / 3.0f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f + side.func_82599_e() / 3.0f), new ItemStack(ItemsTC.label)));
            }
        }
        else if (te != null && te instanceof TileAbstractJarFillable && player.func_70093_af() && player.func_184586_b(hand).func_190926_b()) {
            if (((TileAbstractJarFillable)te).aspectFilter == null) {
                ((TileAbstractJarFillable)te).aspect = null;
            }
            if (world.field_72995_K) {
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundsTC.jar, SoundCategory.BLOCKS, 0.4f, 1.0f, false);
                world.func_184134_a(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187615_H, SoundCategory.BLOCKS, 0.5f, 1.0f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.3f, false);
            }
            else {
                AuraHelper.polluteAura(world, pos, (float)((TileAbstractJarFillable)te).amount, true);
            }
            ((TileAbstractJarFillable)te).amount = 0;
            te.func_70296_d();
        }
        return true;
    }
    
    public boolean applyLabel(final EntityPlayer player, final BlockPos pos, final EnumFacing side, final ItemStack labelstack) {
        final TileEntity te = player.field_70170_p.func_175625_s(pos);
        if (te == null || !(te instanceof TileAbstractJarFillable) || ((TileAbstractJarFillable)te).aspectFilter != null) {
            return false;
        }
        if (((TileAbstractJarFillable)te).amount == 0 && ((IEssentiaContainerItem)labelstack.func_77973_b()).getAspects(labelstack) == null) {
            return false;
        }
        if (((TileAbstractJarFillable)te).amount == 0 && ((IEssentiaContainerItem)labelstack.func_77973_b()).getAspects(labelstack) != null) {
            ((TileAbstractJarFillable)te).aspect = ((IEssentiaContainerItem)labelstack.func_77973_b()).getAspects(labelstack).getAspects()[0];
        }
        this.func_180633_a(player.field_70170_p, pos, player.field_70170_p.func_180495_p(pos), (EntityLivingBase)player, null);
        ((TileAbstractJarFillable)te).aspectFilter = ((TileAbstractJarFillable)te).aspect;
        player.field_70170_p.markAndNotifyBlock(pos, player.field_70170_p.func_175726_f(pos), player.field_70170_p.func_180495_p(pos), player.field_70170_p.func_180495_p(pos), 3);
        te.func_70296_d();
        player.field_70170_p.func_184148_a((EntityPlayer)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundsTC.jar, SoundCategory.BLOCKS, 0.4f, 1.0f);
        return true;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileAbstractJarFillable) {
            final float r = ((TileAbstractJarFillable)tile).amount / 250.0f;
            return MathHelper.func_76141_d(r * 14.0f) + ((((TileAbstractJarFillable)tile).amount > 0) ? 1 : 0);
        }
        return super.func_180641_l(state, world, pos);
    }
    
    public ItemBlock getItemBlock() {
        return this.itemBlock;
    }
    
    public static class BlockAbstractJarItem extends ItemBlock implements IEssentiaContainerItem
    {
        public final BlockAbstractEssentiaJar field_150939_a;
        
        protected BlockAbstractJarItem(final BlockAbstractEssentiaJar bl) {
            super((Block)bl);
            this.field_150939_a = bl;
        }
        
        public boolean showDurabilityBar(final ItemStack stack) {
            return this.getAspects(stack) != null;
        }
        
        public double getDurabilityForDisplay(final ItemStack stack) {
            final AspectList al = this.getAspects(stack);
            return (al == null) ? 0.0 : (1.0 - al.visSize() / (double)this.field_150939_a.capacity);
        }
        
        public int getRGBDurabilityForDisplay(final ItemStack stack) {
            final AspectList al = this.getAspects(stack);
            if (al != null) {
                final float percent = (float)this.getDurabilityForDisplay(stack);
                final int rgb = AspectUtil.getColor(al, true);
                final float r = ColorHelper.getRed(rgb);
                final float g = ColorHelper.getGreen(rgb);
                final float b = ColorHelper.getBlue(rgb);
                return ColorHelper.packRGB(r, g, b);
            }
            return super.getRGBDurabilityForDisplay(stack);
        }
        
        public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
            final Block bi = world.func_180495_p(pos).func_177230_c();
            final ItemStack itemstack = player.func_184586_b(hand);
            if (bi == BlocksTC.alembic && !world.field_72995_K) {
                final TileAlembic tile = (TileAlembic)world.func_175625_s(pos);
                if (tile.amount > 0) {
                    if (this.getFilter(itemstack) != null && this.getFilter(itemstack) != tile.aspect) {
                        return EnumActionResult.FAIL;
                    }
                    if (this.getAspects(itemstack) != null && this.getAspects(itemstack).getAspects()[0] != tile.aspect) {
                        return EnumActionResult.FAIL;
                    }
                    int amt = tile.amount;
                    if (this.getAspects(itemstack) != null && this.getAspects(itemstack).visSize() + amt > 250) {
                        amt = Math.abs(this.getAspects(itemstack).visSize() - 250);
                    }
                    if (amt <= 0) {
                        return EnumActionResult.FAIL;
                    }
                    final Aspect a = tile.aspect;
                    if (tile.takeFromContainer(tile.aspect, amt)) {
                        final int n;
                        final int base = n = ((this.getAspects(itemstack) == null) ? 0 : this.getAspects(itemstack).visSize());
                        if (itemstack.func_190916_E() > 1) {
                            final ItemStack stack = itemstack.func_77946_l();
                            this.setAspects(stack, new AspectList().add(a, base + amt));
                            itemstack.func_190918_g(1);
                            stack.func_190920_e(1);
                            if (!player.field_71071_by.func_70441_a(stack)) {
                                world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, stack));
                            }
                        }
                        else {
                            this.setAspects(itemstack, new AspectList().add(a, base + amt));
                        }
                        player.func_184185_a(SoundEvents.field_187615_H, 0.25f, 1.0f);
                        player.field_71069_bz.func_75142_b();
                        return EnumActionResult.SUCCESS;
                    }
                }
            }
            return EnumActionResult.PASS;
        }
        
        public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
            final boolean b = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
            final TileEntity te;
            if (b && !world.field_72995_K && (te = world.func_175625_s(pos)) != null && te instanceof TileAbstractJarFillable) {
                final TileAbstractJarFillable jar = (TileAbstractJarFillable)te;
                jar.setAspects(this.getAspects(stack));
                if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("AspectFilter")) {
                    jar.aspectFilter = Aspect.getAspect(stack.func_77978_p().func_74779_i("AspectFilter"));
                }
                te.func_70296_d();
                world.markAndNotifyBlock(pos, world.func_175726_f(pos), newState, newState, 3);
            }
            return b;
        }
        
        @SideOnly(Side.CLIENT)
        public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("AspectFilter")) {
                final String tf = stack.func_77978_p().func_74779_i("AspectFilter");
                final Aspect tag = Aspect.getAspect(tf);
                tooltip.add("§5" + tag.getName());
            }
            super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        }
        
        public AspectList getAspects(final ItemStack itemstack) {
            if (itemstack.func_77942_o()) {
                final AspectList aspects = new AspectList();
                aspects.readFromNBT(itemstack.func_77978_p());
                return (aspects.size() > 0) ? aspects : null;
            }
            return null;
        }
        
        public Aspect getFilter(final ItemStack itemstack) {
            if (itemstack.func_77942_o()) {
                return Aspect.getAspect(itemstack.func_77978_p().func_74779_i("AspectFilter"));
            }
            return null;
        }
        
        public void setAspects(final ItemStack itemstack, final AspectList aspects) {
            if (!itemstack.func_77942_o()) {
                itemstack.func_77982_d(new NBTTagCompound());
            }
            aspects.writeToNBT(itemstack.func_77978_p());
        }
        
        public boolean ignoreContainedAspects() {
            return false;
        }
    }
}

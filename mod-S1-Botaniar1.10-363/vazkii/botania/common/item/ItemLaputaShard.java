// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.init.Blocks;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.common.core.helper.MathHelper;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import vazkii.botania.api.mana.ILaputaImmobile;
import net.minecraft.block.BlockFalling;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.mana.ITinyPlanetExcempt;
import vazkii.botania.api.mana.ILensEffect;

public class ItemLaputaShard extends ItemMod implements ILensEffect, ITinyPlanetExcempt
{
    private static final String TAG_BLOCK = "_block";
    private static final String TAG_BLOCK_NAME = "_blockname";
    private static final String TAG_META = "_meta";
    private static final String TAG_TILE = "_tile";
    private static final String TAG_X = "_x";
    private static final String TAG_Y = "_y";
    private static final String TAG_Y_START = "_yStart";
    private static final String TAG_Z = "_z";
    private static final String TAG_POINTY = "_pointy";
    private static final String TAG_HEIGHTSCALE = "_heightscale";
    private static final String TAG_ITERATION_I = "iterationI";
    private static final String TAG_ITERATION_J = "iterationJ";
    private static final String TAG_ITERATION_K = "iterationK";
    private static final int BASE_RANGE = 14;
    private static final int BASE_OFFSET = 42;
    
    public ItemLaputaShard() {
        super("laputaShard");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        super.func_150895_a(tab, (NonNullList)list);
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 4; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, (i + 1) * 5 - 1));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        list.add(I18n.func_135052_a("botaniamisc.shardLevel", new Object[] { I18n.func_135052_a("botania.roman" + (stack.func_77952_i() + 1), new Object[0]) }));
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        if (!world.field_72995_K && pos.func_177956_o() < 160 && !world.field_73011_w.func_177500_n()) {
            world.func_184133_a((EntityPlayer)null, pos, ModSounds.laputaStart, SoundCategory.BLOCKS, 1.0f + world.field_73012_v.nextFloat(), world.field_73012_v.nextFloat() * 0.7f + 1.3f);
            final ItemStack stack = player.func_184586_b(hand);
            this.spawnBurstFirst(world, pos, stack);
            UseItemSuccessTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack, (WorldServer)world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }
    
    public void spawnBurstFirst(final World world, final BlockPos pos, final ItemStack lens) {
        final int range = 14 + lens.func_77952_i();
        final boolean pointy = world.field_73012_v.nextDouble() < 0.25;
        final double heightscale = (world.field_73012_v.nextDouble() + 0.5) * (14.0 / range);
        this.spawnBurst(world, pos, lens, pointy, heightscale);
    }
    
    public void spawnBurst(final World world, final BlockPos pos, final ItemStack lens) {
        final boolean pointy = ItemNBTHelper.getBoolean(lens, "_pointy", false);
        final double heightscale = ItemNBTHelper.getDouble(lens, "_heightscale", 1.0);
        this.spawnBurst(world, pos, lens, pointy, heightscale);
    }
    
    public void spawnBurst(final World world, final BlockPos pos, final ItemStack lens, final boolean pointy, final double heightscale) {
        final int range = 14 + lens.func_77952_i();
        int i = ItemNBTHelper.getInt(lens, "iterationI", 0);
        int j = ItemNBTHelper.getInt(lens, "iterationJ", 35);
        int k = ItemNBTHelper.getInt(lens, "iterationK", 0);
        if (j <= -28) {
            j = 35;
        }
        if (k >= range * 2 + 1) {
            k = 0;
        }
        if (!world.field_72995_K) {
            while (i < range * 2 + 1) {
                while (j > -28) {
                    while (k < range * 2 + 1) {
                        final BlockPos pos_ = pos.func_177982_a(-range + i, -14 + j, -range + k);
                        if (this.inRange(pos_, pos, range, heightscale, pointy)) {
                            final IBlockState state = world.func_180495_p(pos_);
                            final Block block = state.func_177230_c();
                            if (!block.isAir(state, (IBlockAccess)world, pos_) && !block.func_176200_f((IBlockAccess)world, pos_) && !(block instanceof BlockFalling) && (!(block instanceof ILaputaImmobile) || ((ILaputaImmobile)block).canMove(world, pos_)) && state.func_185887_b(world, pos_) != -1.0f) {
                                final TileEntity tile = world.func_175625_s(pos_);
                                if (tile != null) {
                                    final TileEntity newTile = block.createTileEntity(world, state);
                                    world.func_175690_a(pos_, newTile);
                                }
                                world.func_175698_g(pos_);
                                world.func_175718_b(2001, pos_, Block.func_176210_f(state));
                                final ItemStack copyLens = new ItemStack((Item)this, 1, lens.func_77952_i());
                                ItemNBTHelper.setString(copyLens, "_blockname", ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString());
                                ItemNBTHelper.setInt(copyLens, "_meta", block.func_176201_c(state));
                                final NBTTagCompound cmp = new NBTTagCompound();
                                if (tile != null) {
                                    tile.func_189515_b(cmp);
                                }
                                ItemNBTHelper.setCompound(copyLens, "_tile", cmp);
                                ItemNBTHelper.setInt(copyLens, "_x", pos.func_177958_n());
                                ItemNBTHelper.setInt(copyLens, "_y", pos.func_177956_o());
                                ItemNBTHelper.setInt(copyLens, "_yStart", pos_.func_177956_o());
                                ItemNBTHelper.setInt(copyLens, "_z", pos.func_177952_p());
                                ItemNBTHelper.setBoolean(copyLens, "_pointy", pointy);
                                ItemNBTHelper.setDouble(copyLens, "_heightscale", heightscale);
                                ItemNBTHelper.setInt(copyLens, "iterationI", i);
                                ItemNBTHelper.setInt(copyLens, "iterationJ", j);
                                ItemNBTHelper.setInt(copyLens, "iterationK", k);
                                final EntityManaBurst burst = this.getBurst(world, pos_, copyLens);
                                world.func_72838_d((Entity)burst);
                                return;
                            }
                        }
                        ++k;
                    }
                    k = 0;
                    --j;
                }
                j = 35;
                ++i;
            }
        }
    }
    
    private boolean inRange(final BlockPos pos, final BlockPos srcPos, final int range, final double heightscale, final boolean pointy) {
        if (pos.func_177956_o() >= srcPos.func_177956_o()) {
            return MathHelper.pointDistanceSpace(pos.func_177958_n(), 0.0, pos.func_177952_p(), srcPos.func_177958_n(), 0.0, srcPos.func_177952_p()) < range;
        }
        if (!pointy) {
            return MathHelper.pointDistanceSpace(pos.func_177958_n(), pos.func_177956_o() / heightscale, pos.func_177952_p(), srcPos.func_177958_n(), srcPos.func_177956_o() / heightscale, srcPos.func_177952_p()) < range;
        }
        return MathHelper.pointDistanceSpace(pos.func_177958_n(), 0.0, pos.func_177952_p(), srcPos.func_177958_n(), 0.0, srcPos.func_177952_p()) < range - (srcPos.func_177956_o() - pos.func_177956_o()) / heightscale;
    }
    
    public EntityManaBurst getBurst(final World world, final BlockPos pos, final ItemStack stack) {
        final EntityManaBurst burst = new EntityManaBurst(world);
        burst.field_70165_t = pos.func_177958_n() + 0.5;
        burst.field_70163_u = pos.func_177956_o() + 0.5;
        burst.field_70161_v = pos.func_177952_p() + 0.5;
        burst.setColor(60159);
        burst.setMana(1);
        burst.setStartingMana(1);
        burst.setMinManaLoss(0);
        burst.setManaLossPerTick(0.0f);
        burst.setGravity(0.0f);
        burst.setMotion(0.0, 0.5, 0.0);
        burst.setSourceLens(stack);
        return burst;
    }
    
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    @Override
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        return false;
    }
    
    @Override
    public void updateBurst(final IManaBurst burst, final ItemStack stack) {
        final double speed = 0.35;
        final int targetDistance = 42;
        final EntityThrowable entity = (EntityThrowable)burst;
        if (!entity.field_70170_p.field_72995_K) {
            entity.field_70159_w = 0.0;
            entity.field_70181_x = speed;
            entity.field_70179_y = 0.0;
            final int spawnTicks = 2;
            final int placeTicks = net.minecraft.util.math.MathHelper.func_76128_c(targetDistance / speed);
            final ItemStack lens = burst.getSourceLens();
            if (burst.getTicksExisted() == 2) {
                final int x = ItemNBTHelper.getInt(lens, "_x", 0);
                final int y = ItemNBTHelper.getInt(lens, "_y", -1);
                final int z = ItemNBTHelper.getInt(lens, "_z", 0);
                if (y != -1) {
                    this.spawnBurst(entity.field_70170_p, new BlockPos(x, y, z), lens);
                }
            }
            else if (burst.getTicksExisted() == placeTicks) {
                final int x = net.minecraft.util.math.MathHelper.func_76128_c(entity.field_70165_t);
                final int y = ItemNBTHelper.getInt(lens, "_yStart", -1) + targetDistance;
                final int z = net.minecraft.util.math.MathHelper.func_76128_c(entity.field_70161_v);
                final BlockPos pos = new BlockPos(x, y, z);
                if (entity.field_70170_p.func_175623_d(pos)) {
                    Block block = Blocks.field_150350_a;
                    if (lens.func_77942_o()) {
                        if (lens.func_77978_p().func_74764_b("_blockname")) {
                            block = Block.func_149684_b(ItemNBTHelper.getString(lens, "_blockname", ""));
                        }
                        else if (lens.func_77978_p().func_74764_b("_block")) {
                            block = Block.func_149729_e(ItemNBTHelper.getInt(lens, "_block", 0));
                        }
                    }
                    final int meta = ItemNBTHelper.getInt(lens, "_meta", 0);
                    TileEntity tile = null;
                    final NBTTagCompound tilecmp = ItemNBTHelper.getCompound(lens, "_tile", false);
                    if (tilecmp.func_74764_b("id")) {
                        tile = TileEntity.func_190200_a(entity.field_70170_p, tilecmp);
                    }
                    entity.field_70170_p.func_180501_a(pos, block.func_176203_a(meta), 3);
                    entity.field_70170_p.func_175718_b(2001, pos, Block.func_176210_f(block.func_176203_a(meta)));
                    if (tile != null) {
                        tile.func_174878_a(pos);
                        entity.field_70170_p.func_175690_a(pos, tile);
                    }
                }
                entity.func_70106_y();
            }
        }
    }
    
    @Override
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        final ItemStack lens = burst.getSourceLens();
        final String id = ItemNBTHelper.getString(lens, "_blockname", "minecraft:air");
        final Block b = Block.func_149684_b(id);
        final int meta = ItemNBTHelper.getInt(lens, "_meta", 0);
        entity.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70159_w, entity.field_70181_x, entity.field_70179_y, new int[] { Block.func_176210_f(b.func_176203_a(meta)) });
        return true;
    }
    
    @Override
    public boolean shouldPull(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAllMeta(this, 20);
    }
}

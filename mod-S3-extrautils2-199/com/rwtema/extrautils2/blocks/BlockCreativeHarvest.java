// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import java.util.ArrayList;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.ForgeHooks;
import java.util.Objects;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.List;
import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.rwtema.extrautils2.backend.model.PassthruModelItemBlock;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.XUItemBlock;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import com.rwtema.extrautils2.backend.model.MutableModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.BoxMimic;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessMimic;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.tile.TileCreativeHarvest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockCreativeHarvest extends XUBlock
{
    BoxModel base;
    
    public BlockCreativeHarvest() {
        this.base = new BoxModel(new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f));
    }
    
    @Override
    public void registerTextures() {
        Textures.register("creative_harvestable");
        this.base = new BoxModel(new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f).setTexture("creative_harvestable"));
    }
    
    public IBlockState getMimicState(final IBlockAccess world, final BlockPos pos, final boolean returnNull) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCreativeHarvest) {
            final IBlockState value = ((TileCreativeHarvest)tile).mimicState.value;
            if (value != null && value.func_177230_c() != this) {
                return value;
            }
        }
        if (returnNull) {
            return null;
        }
        return this.func_176223_P();
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final IBlockState mimicState = this.getMimicState(world, pos, true);
        if (mimicState != null) {
            if (mimicState.func_177230_c() == this) {
                return this.base;
            }
            final BlockAccessMimic blockAccessMimic = new BlockAccessMimic(world, pos, mimicState);
            final AxisAlignedBB bb = mimicState.func_185900_c((IBlockAccess)blockAccessMimic, pos);
            if (bb != BlockCreativeHarvest.field_185505_j) {
                return new BoxModel(new Box((float)bb.field_72340_a, (float)bb.field_72338_b, (float)bb.field_72339_c, (float)bb.field_72336_d, (float)bb.field_72337_e, (float)bb.field_72334_f));
            }
        }
        return this.base;
    }
    
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCreativeHarvest) {
            final IBlockState value = ((TileCreativeHarvest)tile).mimicState.value;
            if (value != null && value.func_177230_c() != this) {
                final BoxModel model = new BoxModel();
                ((ArrayList<BoxMimic>)model).add(new BoxMimic(world, pos, value));
                return model;
            }
        }
        return super.getRenderModel(world, pos, state);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        return this.base;
    }
    
    @Override
    public MutableModel createInventoryMutableModel() {
        return super.createInventoryMutableModel();
    }
    
    @Override
    public EnumActionResult hasEffect(final ItemStack stack) {
        final NBTTagCompound tag;
        if (stack.func_77942_o() && (tag = stack.func_77978_p()) != null && tag.func_150297_b("creative_block", 10)) {
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBakedModel createItemBlockPassThruModel(final XUItemBlock item) {
        return (IBakedModel)new PassthruModelItemBlock() {
            ItemOverrideList list = new ItemOverrideList((List)ImmutableList.of()) {
                ThreadLocalBoolean avoidRecursion = new ThreadLocalBoolean(false);
                
                @Nonnull
                public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    final NBTTagCompound tag;
                    if (!stack.func_77942_o() || (tag = stack.func_77978_p()) == null || !tag.func_150297_b("display_stack", 10)) {
                        return PassthruModelItemBlock.this.overrideList.handleItemState(originalModel, stack, world, entity);
                    }
                    final NBTTagCompound display_stack = tag.func_74775_l("display_stack");
                    final ItemStack duplicate = StackHelper.deserializeSafe(display_stack);
                    if (StackHelper.isNull(duplicate) || this.avoidRecursion.get()) {
                        return PassthruModelItemBlock.this.overrideList.handleItemState(originalModel, stack, world, entity);
                    }
                    this.avoidRecursion.set(true);
                    final IBakedModel duplicateModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(duplicate);
                    final IBakedModel finalModel = duplicateModel.func_188617_f().handleItemState(duplicateModel, duplicate, world, entity);
                    this.avoidRecursion.set(false);
                    return finalModel;
                }
            };
            
            @Nonnull
            @Override
            public ItemOverrideList func_188617_f() {
                return this.list;
            }
        };
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCreativeHarvest();
    }
    
    @Override
    public void func_180657_a(@Nonnull final World worldIn, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, final ItemStack stack) {
        final IBlockState mimicState = this.getMimicState((IBlockAccess)worldIn, pos, false);
        mimicState.func_177230_c().func_180657_a(worldIn, player, pos, mimicState, (TileEntity)null, stack);
    }
    
    public float func_149638_a(final Entity exploder) {
        return 1.0E8f;
    }
    
    public boolean func_149659_a(final Explosion explosionIn) {
        return false;
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
    }
    
    public void func_176206_d(final World worldIn, final BlockPos pos, final IBlockState state) {
    }
    
    public void func_180652_a(final World worldIn, final BlockPos pos, final Explosion explosionIn) {
    }
    
    public boolean removedByPlayer(@Nonnull final IBlockState state, final World world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player, final boolean willHarvest) {
        return !player.field_71075_bZ.field_75098_d || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final IBlockState mimicState = this.getMimicState((IBlockAccess)worldIn, pos, true);
        if (mimicState != null) {
            return mimicState.func_185887_b(worldIn, pos);
        }
        return super.func_176195_g(blockState, worldIn, pos);
    }
    
    public float func_180647_a(final IBlockState state, @Nonnull final EntityPlayer player, @Nonnull final World worldIn, @Nonnull final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileCreativeHarvest) {
            final IBlockState mimicState = ((TileCreativeHarvest)tile).mimicState.value;
            final boolean pickupable = ((TileCreativeHarvest)tile).pickupable.value;
            if (mimicState != null) {
                float v;
                try {
                    worldIn.func_180501_a(pos, mimicState, 0);
                    v = mimicState.func_185903_a(player, worldIn, pos);
                    worldIn.func_180501_a(pos, this.func_176223_P(), 0);
                    Objects.requireNonNull(worldIn.func_175625_s(pos)).mimicState.value = mimicState;
                    Objects.requireNonNull(worldIn.func_175625_s(pos)).pickupable.value = pickupable;
                }
                catch (final RuntimeException err) {
                    worldIn.func_180501_a(pos, this.func_176223_P(), 0);
                    final TileEntity tileEntity = worldIn.func_175625_s(pos);
                    if (tileEntity instanceof TileCreativeHarvest) {
                        ((TileCreativeHarvest)tileEntity).mimicState.value = mimicState;
                        ((TileCreativeHarvest)tileEntity).pickupable.value = pickupable;
                    }
                    throw err;
                }
                return v;
            }
        }
        return super.func_180647_a(state, player, worldIn, pos);
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player) {
        final IBlockState mimicState = this.getMimicState(world, pos, true);
        if (mimicState == null) {
            return super.canHarvestBlock(world, pos, player);
        }
        final BlockAccessMimic blockAccessMimic = new BlockAccessMimic();
        blockAccessMimic.setBase(world);
        blockAccessMimic.myPos = pos;
        blockAccessMimic.state = mimicState;
        return ForgeHooks.canHarvestBlock(mimicState.func_177230_c(), player, (IBlockAccess)blockAccessMimic, pos);
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer worldObj, final BlockPos blockPosition, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        final IBlockState mimicState = this.getMimicState((IBlockAccess)worldObj, blockPosition, true);
        if (mimicState != null) {
            worldObj.func_175739_a(EnumParticleTypes.BLOCK_DUST, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, numberOfParticles, 0.0, 0.0, 0.0, 0.15000000596046448, new int[] { Block.func_176210_f(mimicState) });
            return true;
        }
        return super.addLandingEffects(state, worldObj, blockPosition, iblockstate, entity, numberOfParticles);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World worldObj, final RayTraceResult target, final ParticleManager manager) {
        final BlockPos pos = target.func_178782_a();
        final IBlockState mimicState = this.getMimicState((IBlockAccess)worldObj, pos, true);
        if (mimicState != null) {
            this.addBlockHitEffects(pos, target.field_178784_b, mimicState, worldObj);
            return true;
        }
        return super.addHitEffects(state, worldObj, target, manager);
    }
    
    @SideOnly(Side.CLIENT)
    public void addBlockHitEffects(final BlockPos pos, final EnumFacing side, final IBlockState iblockstate, final World world) {
        if (iblockstate.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
            final int i = pos.func_177958_n();
            final int j = pos.func_177956_o();
            final int k = pos.func_177952_p();
            final float f = 0.1f;
            final AxisAlignedBB axisalignedbb = iblockstate.func_185900_c((IBlockAccess)world, pos);
            double d0 = i + world.field_73012_v.nextDouble() * (axisalignedbb.field_72336_d - axisalignedbb.field_72340_a - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72340_a;
            double d2 = j + world.field_73012_v.nextDouble() * (axisalignedbb.field_72337_e - axisalignedbb.field_72338_b - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72338_b;
            double d3 = k + world.field_73012_v.nextDouble() * (axisalignedbb.field_72334_f - axisalignedbb.field_72339_c - 0.20000000298023224) + 0.10000000149011612 + axisalignedbb.field_72339_c;
            if (side == EnumFacing.DOWN) {
                d2 = j + axisalignedbb.field_72338_b - 0.10000000149011612;
            }
            if (side == EnumFacing.UP) {
                d2 = j + axisalignedbb.field_72337_e + 0.10000000149011612;
            }
            if (side == EnumFacing.NORTH) {
                d3 = k + axisalignedbb.field_72339_c - 0.10000000149011612;
            }
            if (side == EnumFacing.SOUTH) {
                d3 = k + axisalignedbb.field_72334_f + 0.10000000149011612;
            }
            if (side == EnumFacing.WEST) {
                d0 = i + axisalignedbb.field_72340_a - 0.10000000149011612;
            }
            if (side == EnumFacing.EAST) {
                d0 = i + axisalignedbb.field_72336_d + 0.10000000149011612;
            }
            Minecraft.func_71410_x().field_71452_i.func_78873_a(this.createDiggingParticle(pos, iblockstate, world, d0, d2, d3, 0.0, 0.0, 0.0).func_70543_e(0.2f).func_70541_f(0.6f));
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public ParticleDigging createDiggingParticle(final BlockPos pos, final IBlockState iblockstate, final World world, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn) {
        return ((ParticleDigging)new ParticleDigging.Factory().func_178902_a(0, world, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, new int[] { Block.func_176210_f(iblockstate) })).func_174846_a(pos);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final IBlockState mimicState = this.getMimicState((IBlockAccess)world, pos, true);
        if (mimicState != null) {
            this.addBlockDestroyEffects(pos, mimicState, world);
            return true;
        }
        return super.addDestroyEffects(world, pos, manager);
    }
    
    @SideOnly(Side.CLIENT)
    public void addBlockDestroyEffects(final BlockPos pos, IBlockState state, final World world) {
        final BlockAccessMimic mimicWorld = new BlockAccessMimic();
        mimicWorld.setBase((IBlockAccess)world);
        mimicWorld.myPos = pos;
        mimicWorld.state = state;
        state = state.func_185899_b((IBlockAccess)mimicWorld, pos);
        for (int j = 0; j < 4; ++j) {
            for (int k = 0; k < 4; ++k) {
                for (int l = 0; l < 4; ++l) {
                    final double d0 = pos.func_177958_n() + (j + 0.5) / 4.0;
                    final double d2 = pos.func_177956_o() + (k + 0.5) / 4.0;
                    final double d3 = pos.func_177952_p() + (l + 0.5) / 4.0;
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)this.createDiggingParticle(pos, state, world, d0, d2, d3, d0 - pos.func_177958_n() - 0.5, d2 - pos.func_177956_o() - 0.5, d3 - pos.func_177952_p() - 0.5));
                }
            }
        }
    }
    
    @Nonnull
    @Override
    public String getOverrideStackDisplayName(final ItemStack stack, final String name) {
        final NBTTagCompound tag;
        if (!stack.func_77942_o() || (tag = stack.func_77978_p()) == null || !tag.func_150297_b("display_stack", 10)) {
            return name;
        }
        final NBTTagCompound display_stack = tag.func_74775_l("display_stack");
        final ItemStack duplicate = StackHelper.deserializeSafe(display_stack);
        if (StackHelper.isNull(duplicate)) {
            return name;
        }
        return Lang.translateArgs("%s (Infinite)", duplicate.func_82833_r());
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final NBTTagCompound tag;
        if (!stack.func_77942_o() || (tag = stack.func_77978_p()) == null || !tag.func_150297_b("display_stack", 10)) {
            return;
        }
        final NBTTagCompound display_stack = tag.func_74775_l("display_stack");
        final ItemStack duplicate = StackHelper.deserializeSafe(display_stack);
        if (StackHelper.isNull(duplicate)) {
            return;
        }
        tooltip.add(Lang.translate("Can be mined infinitely without being destroyed."));
        tooltip.add(Lang.translate("Shift-right-click with an empty hand to pick up."));
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return true;
    }
}

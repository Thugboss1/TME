// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.BlockLiquid;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.particles.PacketParticleSplosion;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.EntityDamageSource;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLiving;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import java.util.Locale;
import com.rwtema.extrautils2.backend.entries.BlockEntry;
import net.minecraft.item.Item;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Rotation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.BoxSingleQuad;
import com.rwtema.extrautils2.backend.model.UV;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.DamageSource;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockSpike extends XUBlockStatic
{
    public static final DamageSource spike_creative;
    static final float bounds = 0.03125f;
    private static final String spikeDamageName = "spike";
    public static final DamageSource spike;
    final SpikeType type;
    
    public BlockSpike(final SpikeType type) {
        super(type.material);
        this.type = type;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addWorldProperties((IProperty)XUBlockStateCreator.ROTATION_ALL).build();
    }
    
    public void onBlockExploded(final World world, @Nonnull final BlockPos pos, @Nonnull final Explosion explosion) {
        if (this.field_149782_v >= 0.0f) {
            super.onBlockExploded(world, pos, explosion);
        }
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final float base_height = 0.0625f;
        BoxModel model = new BoxModel();
        model.renderAsNormalBlock = false;
        model.overrideBounds = new Box(0.03125f, 0.03125f, 0.03125f, 0.96875f, 0.96875f, 0.96875f);
        model.addBox(0.0f, 0.0f, 0.0f, 1.0f, 0.0625f, 1.0f).setTexture("spikes/spike_" + this.type.name() + "_base");
        for (int i = 0; i < 4; ++i) {
            model.add(new BoxSingleQuad(new UV[] { new UV(1.0f, 0.0625f, 0.0f, 0.0f, 0.0625f), new UV(0.0f, 0.0625f, 0.0f, 1.0f, 0.0625f), new UV(0.5f, 1.0f, 0.5f, 0.5f, 1.0f), new UV(0.5f, 1.0f, 0.5f, 0.5f, 1.0f) }).setDoubleSided(false).setTexture("spikes/spike_" + this.type.name() + "_side").rotateY(i));
        }
        model = model.rotateToSide((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL));
        return model;
    }
    
    @Override
    public AxisAlignedBB getCollisionBoundingBoxBase(final IBlockState state, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos) {
        return new AxisAlignedBB(0.03125, 0.03125, 0.03125, 0.96875, 0.96875, 0.96875);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return this.field_149782_v >= 0.0f && super.canEntityDestroy(state, world, pos, entity);
    }
    
    @Override
    public void addCollisionBoxToListBase(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, final Entity entityIn) {
        AxisAlignedBB collisionBoundingBox = null;
        if (this.isIgnored(entityIn)) {
            collisionBoundingBox = Block.field_185505_j;
        }
        else {
            switch ((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL)) {
                case DOWN: {
                    collisionBoundingBox = new AxisAlignedBB(0.03125, 0.0, 0.03125, 0.96875, 0.96875, 0.96875);
                    break;
                }
                case UP: {
                    collisionBoundingBox = new AxisAlignedBB(0.03125, 0.03125, 0.03125, 0.96875, 1.0, 0.96875);
                    break;
                }
                case NORTH: {
                    collisionBoundingBox = new AxisAlignedBB(0.03125, 0.03125, 0.0, 0.96875, 0.96875, 0.96875);
                    break;
                }
                case SOUTH: {
                    collisionBoundingBox = new AxisAlignedBB(0.03125, 0.03125, 0.03125, 0.96875, 0.96875, 1.0);
                    break;
                }
                case WEST: {
                    collisionBoundingBox = new AxisAlignedBB(0.0, 0.03125, 0.03125, 0.96875, 0.96875, 0.96875);
                    break;
                }
                case EAST: {
                    collisionBoundingBox = new AxisAlignedBB(0.03125, 0.03125, 0.03125, 1.0, 0.96875, 0.96875);
                    break;
                }
                default: {
                    throw new IllegalStateException("Invalid side");
                }
            }
        }
        func_185492_a(pos, entityBox, (List)collidingBoxes, collisionBoundingBox);
    }
    
    private boolean isIgnored(final Entity entityIn) {
        return this.type.isIgnored(entityIn);
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)facing.func_176734_d());
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (worldIn.field_72995_K) {
            return;
        }
        if (this.isIgnored(entityIn)) {
            return;
        }
        if (entityIn instanceof EntityLivingBase) {
            this.type.hurtEntity(worldIn, pos, state, (EntityLivingBase)entityIn);
        }
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        this.type.addInformation(stack, playerIn, tooltip, advanced);
    }
    
    public boolean rotateBlock(final World world, @Nonnull final BlockPos pos, final EnumFacing axis) {
        return this.field_149782_v >= 0.0f && super.rotateBlock(world, pos, axis);
    }
    
    @Override
    public IBlockState func_185499_a(@Nonnull final IBlockState state, final Rotation rot) {
        if (this.field_149782_v < 0.0f) {
            return state;
        }
        return super.func_185499_a(state, rot);
    }
    
    @Nonnull
    public EnumFacing[] getValidRotations(final World world, @Nonnull final BlockPos pos) {
        if (this.field_149782_v < 0.0f) {
            return null;
        }
        return super.getValidRotations(world, pos);
    }
    
    static {
        spike_creative = new DamageSource("spike_creative").func_76348_h();
        spike = new DamageSource("spike");
        Lang.translate("death.attack.spike", "%1$s walked on a pointy spike (ouchies)");
        Lang.translate("death.attack.spike.item", "%1$s walked on a pointy spike (ouchies)");
        Lang.translate("death.attack.spike_creative", "%1$s failed to become the guy");
        Lang.translate("death.attack.spike_creative.item", "%1$s failed to become the guy");
    }
    
    public enum SpikeType
    {
        wood(Material.field_151575_d, 1.0f, Items.field_151041_m, (Object)new ItemStack(Blocks.field_150344_f), (Object)new ItemStack(Blocks.field_150364_r)) {
            @Override
            public void hurtEntity(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase entityIn) {
                if (entityIn.func_110143_aJ() <= this.amount) {
                    return;
                }
                super.hurtEntity(worldIn, pos, state, entityIn);
            }
            
            @Override
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Reduces health to half a heart, but doesn't kill"));
            }
        }, 
        stone(Material.field_151576_e, 2.0f, Items.field_151052_q, (Object)"cobblestone", (Object)"compressed1xCobblestone"), 
        iron(Material.field_151573_f, 4.0f, Items.field_151040_l, (Object)"ingotIron", (Object)"blockIron"), 
        gold(Material.field_151573_f, 2.0f, Items.field_151010_B, (Object)"ingotGold", (Object)"blockGold") {
            @Override
            public void hurtEntity(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase entityIn) {
                entityIn.func_70097_a(BlockSpike.spike, this.amount);
                entityIn.field_70718_bc = 100;
            }
            
            @Override
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Mobs drop experience"));
            }
        }, 
        diamond(Material.field_151573_f, 8.0f, Items.field_151048_u, (Object)"gemDiamond", (Object)"blockDiamond") {
            @Override
            public void hurtEntity(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase entityIn) {
                final float min = Math.min(this.amount, entityIn.func_110143_aJ() - 1.0E-4f);
                entityIn.func_70097_a(BlockSpike.spike, min);
                if (entityIn.func_110143_aJ() <= 0.001f) {
                    if (worldIn instanceof WorldServer) {
                        final FakePlayer fakePlayer = FakePlayerFactory.getMinecraft((WorldServer)worldIn);
                        entityIn.func_70097_a((DamageSource)new EntityDamageSource("spike", (Entity)fakePlayer), this.amount * 1000.0f);
                        if (entityIn instanceof EntityLiving) {
                            ((EntityLiving)entityIn).field_70728_aV = 0;
                        }
                    }
                    else {
                        super.hurtEntity(worldIn, pos, state, entityIn);
                    }
                }
            }
            
            @Override
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                tooltip.add(Lang.translate("Mobs drop 'Player-kill only' items"));
            }
        }, 
        creative(Material.field_151576_e, 8000.0f, (Item)null, (Object)null, (Object)null) {
            {
                MinecraftForge.EVENT_BUS.register((Object)EventHandler.class);
            }
            
            @Override
            public void hurtEntity(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase entityIn) {
                EventHandler.entitiesToKillDrops.add(entityIn);
                for (int i = 0; i < 100 && entityIn.func_70097_a(BlockSpike.spike_creative, this.amount); ++i) {}
                EventHandler.entitiesToKillDrops.remove(entityIn);
                if (entityIn.func_110143_aJ() <= 0.0f && entityIn instanceof EntityLiving) {
                    final EntityLiving entityLiving = (EntityLiving)entityIn;
                    NetworkHandler.sendToAllAround(new PacketParticleSplosion(entityIn.func_145782_y()), entityLiving.field_70170_p.field_73011_w.getDimension(), entityLiving.field_70165_t, entityLiving.field_70163_u, entityLiving.field_70161_v, 64.0);
                    entityLiving.field_70728_aV = 0;
                }
            }
            
            @Override
            public boolean isIgnored(final Entity entityIn) {
                return false;
            }
        };
        
        public final Material material;
        public final float amount;
        public final Item sword;
        public final Object itemIngot;
        public final Object itemBlock;
        
        private SpikeType(final Material material, final float amount, final Item sword, final Object itemIngot, final Object itemBlock) {
            this.material = material;
            this.amount = amount;
            this.sword = sword;
            this.itemIngot = itemIngot;
            this.itemBlock = itemBlock;
        }
        
        public static void addRecipes(final BlockEntry<BlockSpike> entry) {
            final SpikeType type = entry.value.type;
            CraftingHelper.addShaped("spike_" + type.name().toLowerCase(Locale.ENGLISH), entry.newStack(4), " S ", "SIS", "IBI", 'S', type.sword, 'I', type.itemIngot, 'B', type.itemBlock);
        }
        
        public void hurtEntity(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase entityIn) {
            entityIn.func_70097_a(BlockSpike.spike, this.amount);
            if (entityIn.func_110143_aJ() <= 0.0f && entityIn instanceof EntityLiving) {
                ((EntityLiving)entityIn).field_70728_aV = 0;
            }
        }
        
        public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        }
        
        public boolean isIgnored(final Entity entityIn) {
            return entityIn instanceof EntityItem || entityIn instanceof EntityXPOrb;
        }
    }
    
    public static class Creative extends BlockSpike
    {
        public Creative() {
            super(SpikeType.creative);
            if (!ExtraUtils2.allowNonCreativeHarvest) {
                this.func_149722_s();
            }
            this.func_149752_b(6000000.0f);
        }
        
        @Override
        public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
            if (pos.func_177956_o() != 1) {
                return;
            }
            if (state.func_177230_c() != this) {
                return;
            }
            final EnumFacing value = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
            if (value != EnumFacing.DOWN) {
                return;
            }
            if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150357_h) {
                final BlockPos up = pos.func_177984_a();
                final IBlockState blockState = worldIn.func_180495_p(up);
                final Block block = blockState.func_177230_c();
                if (block.isAir(state, (IBlockAccess)worldIn, up)) {
                    return;
                }
                if (block instanceof BlockLiquid || block instanceof IFluidBlock) {
                    worldIn.func_180501_a(up, Blocks.field_150350_a.func_176223_P(), 2);
                }
                else {
                    worldIn.func_175655_b(up, true);
                }
            }
        }
    }
    
    public static final class EventHandler
    {
        static final WeakLinkedSet<EntityLivingBase> entitiesToKillDrops;
        
        @SubscribeEvent
        public static void killDrops(final LivingDropsEvent event) {
            final EntityLivingBase base = event.getEntityLiving();
            if (EventHandler.entitiesToKillDrops.contains(base)) {
                event.setCanceled(true);
            }
        }
        
        static {
            entitiesToKillDrops = new WeakLinkedSet<EntityLivingBase>();
        }
    }
}

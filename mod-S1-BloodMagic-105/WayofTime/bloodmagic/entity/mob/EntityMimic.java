// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.block.Block;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.pathfinding.PathNavigateClimber;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.util.DamageSource;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.tile.TileMimic;
import net.minecraft.util.math.BlockPos;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.StateUtil;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import WayofTime.bloodmagic.entity.ai.EntityAIMimicReform;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;

public class EntityMimic extends EntityDemonBase
{
    private static final DataParameter<Byte> CLIMBING;
    public boolean dropItemsOnBreak;
    public NBTTagCompound tileTag;
    public int metaOfReplacedBlock;
    public IBlockState stateOfReplacedBlock;
    public int playerCheckRadius;
    
    public EntityMimic(final World worldIn) {
        super(worldIn);
        this.dropItemsOnBreak = true;
        this.tileTag = new NBTTagCompound();
        this.metaOfReplacedBlock = 0;
        this.stateOfReplacedBlock = Blocks.field_150350_a.func_176223_P();
        this.playerCheckRadius = 5;
        this.func_70105_a(0.9f, 0.9f);
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAILeapAtTarget((EntityLiving)this, 0.4f));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new AISpiderAttack(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIMimicReform(this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new AISpiderTarget(this, (Class<EntityLivingBase>)EntityPlayer.class));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new AISpiderTarget(this, (Class<EntityLivingBase>)EntityIronGolem.class));
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74757_a("dropItemsOnBreak", this.dropItemsOnBreak);
        tag.func_74782_a("tileTag", (NBTBase)this.tileTag);
        tag.func_74768_a("metaOfReplacedBlock", this.metaOfReplacedBlock);
        tag.func_74768_a("playerCheckRadius", this.playerCheckRadius);
        tag.func_74778_a("stateOfReplacedBlock", this.stateOfReplacedBlock.toString());
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound tag) {
        super.func_70037_a(tag);
        this.dropItemsOnBreak = tag.func_74767_n("dropItemsOnBreak");
        this.tileTag = tag.func_74775_l("tileTag");
        this.metaOfReplacedBlock = tag.func_74762_e("metaOfReplacedBlock");
        this.playerCheckRadius = tag.func_74762_e("playerCheckRadius");
        this.stateOfReplacedBlock = StateUtil.parseState(tag.func_74779_i("stateOfReplacedBlock"));
    }
    
    public ItemStack getMimicItemStack() {
        return this.func_184582_a(EntityEquipmentSlot.CHEST);
    }
    
    public void setMimicItemStack(final ItemStack stack) {
        this.func_184201_a(EntityEquipmentSlot.CHEST, stack);
    }
    
    public boolean spawnHeldBlockOnDeath(final World world, final BlockPos pos) {
        return world.func_175623_d(pos) && TileMimic.replaceMimicWithBlockActual(world, pos, this.getMimicItemStack(), this.tileTag, this.stateOfReplacedBlock);
    }
    
    public boolean spawnMimicBlockAtPosition(final World world, final BlockPos pos) {
        if (world.func_175623_d(pos)) {
            final IBlockState mimicState = RegistrarBloodMagicBlocks.MIMIC.func_176203_a(4);
            world.func_180501_a(pos, mimicState, 3);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileMimic) {
                final TileMimic mimic = (TileMimic)tile;
                mimic.setReplacedState(this.stateOfReplacedBlock);
                mimic.tileTag = this.tileTag;
                mimic.func_70299_a(0, this.getMimicItemStack());
                mimic.dropItemsOnBreak = this.dropItemsOnBreak;
                mimic.refreshTileEntity();
            }
            return true;
        }
        return false;
    }
    
    public void initializeMimic(final ItemStack heldStack, final NBTTagCompound tileTag, final boolean dropItemsOnBreak, final IBlockState stateOfReplacedBlock, final int playerCheckRadius, final BlockPos homePosition) {
        this.setMimicItemStack(heldStack);
        this.tileTag = tileTag;
        this.dropItemsOnBreak = dropItemsOnBreak;
        this.stateOfReplacedBlock = stateOfReplacedBlock;
        this.playerCheckRadius = playerCheckRadius;
        this.func_175449_a(homePosition, 2);
    }
    
    public boolean reformIntoMimicBlock(final BlockPos centerPos) {
        final int horizontalRadius = 1;
        final int verticalRadius = 1;
        for (int hR = 0; hR <= horizontalRadius; ++hR) {
            for (int vR = 0; vR <= verticalRadius; ++vR) {
                for (int i = -hR; i <= hR; ++i) {
                    for (int k = -hR; k <= hR; ++k) {
                        for (int j = -vR; j <= vR; j += 2 * vR + ((vR <= 0) ? 1 : 0)) {
                            if (Math.abs(i) == hR || Math.abs(k) == hR) {
                                final BlockPos newPos = centerPos.func_177982_a(i, j, k);
                                if (this.spawnMimicBlockAtPosition(this.func_130014_f_(), newPos)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public void func_70645_a(final DamageSource cause) {
        super.func_70645_a(cause);
        if (!this.func_130014_f_().field_72995_K) {
            final BlockPos centerPos = this.func_180425_c();
            final int horizontalRadius = 1;
            final int verticalRadius = 1;
            for (int hR = 0; hR <= horizontalRadius; ++hR) {
                for (int vR = 0; vR <= verticalRadius; ++vR) {
                    for (int i = -hR; i <= hR; ++i) {
                        for (int k = -hR; k <= hR; ++k) {
                            for (int j = -vR; j <= vR; j += 2 * vR + ((vR <= 0) ? 1 : 0)) {
                                if (Math.abs(i) == hR || Math.abs(k) == hR) {
                                    final BlockPos newPos = centerPos.func_177982_a(i, j, k);
                                    if (this.spawnHeldBlockOnDeath(this.func_130014_f_(), newPos)) {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public double func_70042_X() {
        return this.field_70131_O * 0.5f;
    }
    
    protected PathNavigate func_175447_b(final World worldIn) {
        return (PathNavigate)new PathNavigateClimber((EntityLiving)this, worldIn);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityMimic.CLIMBING, (Object)0);
    }
    
    public void func_70071_h_() {
        if (!this.func_130014_f_().field_72995_K && this.func_130014_f_().func_175659_aa() == EnumDifficulty.PEACEFUL && this.reformIntoMimicBlock(this.func_180425_c())) {
            this.func_70106_y();
        }
        super.func_70071_h_();
        if (!this.func_130014_f_().field_72995_K) {
            this.setBesideClimbableBlock(this.field_70123_F);
        }
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(16.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
    }
    
    @Override
    protected SoundEvent func_184639_G() {
        return SoundEvents.field_187817_fK;
    }
    
    @Override
    protected SoundEvent getHurtSound() {
        return SoundEvents.field_187821_fM;
    }
    
    @Override
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187819_fL;
    }
    
    @Override
    protected void func_180429_a(final BlockPos pos, final Block blockIn) {
        this.func_184185_a(SoundEvents.field_187823_fN, 0.15f, 1.0f);
    }
    
    public boolean func_70617_f_() {
        return this.isBesideClimbableBlock();
    }
    
    public void func_70110_aj() {
    }
    
    public EnumCreatureAttribute func_70668_bt() {
        return EnumCreatureAttribute.ARTHROPOD;
    }
    
    @Override
    public boolean func_70687_e(final PotionEffect potioneffectIn) {
        return potioneffectIn.func_188419_a() != MobEffects.field_76436_u && super.func_70687_e(potioneffectIn);
    }
    
    public boolean isBesideClimbableBlock() {
        return ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityMimic.CLIMBING) & 0x1) != 0x0;
    }
    
    public void setBesideClimbableBlock(final boolean climbing) {
        byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityMimic.CLIMBING);
        if (climbing) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.field_70180_af.func_187227_b((DataParameter)EntityMimic.CLIMBING, (Object)b0);
    }
    
    public float func_70047_e() {
        return 0.65f;
    }
    
    static {
        CLIMBING = EntityDataManager.func_187226_a((Class)EntityMimic.class, DataSerializers.field_187191_a);
    }
    
    static class AISpiderAttack extends EntityAIAttackMelee
    {
        public AISpiderAttack(final EntityMimic spider) {
            super((EntityCreature)spider, 1.0, true);
        }
        
        protected double func_179512_a(final EntityLivingBase attackTarget) {
            return 4.0f + attackTarget.field_70130_N;
        }
    }
    
    static class AISpiderTarget<T extends EntityLivingBase> extends EntityAINearestAttackableTarget<T>
    {
        public AISpiderTarget(final EntityMimic spider, final Class<T> classTarget) {
            super((EntityCreature)spider, (Class)classTarget, true);
        }
    }
}

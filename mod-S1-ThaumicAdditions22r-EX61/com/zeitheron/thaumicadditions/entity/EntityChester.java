// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.server.MinecraftServer;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumParticleTypes;
import com.zeitheron.thaumicadditions.inventory.container.ContainerChester;
import com.zeitheron.thaumicadditions.net.PacketSyncTrunk;
import net.minecraft.entity.player.EntityPlayerMP;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.Entity;
import com.zeitheron.thaumicadditions.net.PacketSyncEntity;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.thaumicadditions.items.tools.ItemBoneEye;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumHand;
import java.util.Iterator;
import java.util.List;
import com.zeitheron.hammercore.utils.InterItemStack;
import net.minecraft.inventory.IInventory;
import com.zeitheron.hammercore.utils.ItemInsertionUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.SoundCategory;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.item.ItemFood;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.UUID;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.passive.EntityAnimal;

public class EntityChester extends EntityAnimal
{
    public static final DataParameter<Float> LID_ROTATION;
    public final InventoryDummy inventory;
    public boolean open;
    private int jumpDelay;
    private int eatDelay;
    public int angerLevel;
    public int attackTime;
    public boolean staying;
    public float prevLidRotation;
    public UUID owner;
    public float field_768_a;
    public float field_767_b;
    
    public EntityChester(final World worldIn) {
        super(worldIn);
        this.inventory = new InventoryDummy(36);
        this.func_70105_a(0.8f, 0.8f);
    }
    
    public EntityChester(final World world, final EntityPlayer player, final double x, final double y, final double z) {
        this(world);
        this.owner = player.func_146103_bH().getId();
        this.func_70634_a(x, y, z);
    }
    
    public float getLidRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityChester.LID_ROTATION);
    }
    
    public float getCurrentLidRotation(final float partialTime) {
        final float c = this.getLidRotation();
        return this.prevLidRotation + (c - this.prevLidRotation) * partialTime;
    }
    
    public void setLidRotation(final float lidRotation) {
        this.field_70180_af.func_187227_b((DataParameter)EntityChester.LID_ROTATION, (Object)lidRotation);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityChester.LID_ROTATION, (Object)0.0f);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111267_a).func_111128_a(50.0);
    }
    
    public void func_70020_e(final NBTTagCompound nbt) {
        super.func_70020_e(nbt);
        this.staying = nbt.func_74767_n("Stay");
        this.inventory.readFromNBT(nbt.func_74775_l("Items"));
        this.owner = nbt.func_186857_a("Owner");
    }
    
    public NBTTagCompound func_189511_e(final NBTTagCompound nbt) {
        nbt.func_74757_a("Stay", this.staying);
        nbt.func_74782_a("Items", (NBTBase)this.inventory.writeToNBT(new NBTTagCompound()));
        nbt.func_186854_a("Owner", this.owner);
        return super.func_189511_e(nbt);
    }
    
    public void resizeInventory(final int slots) {
        final NonNullList<ItemStack> nev = (NonNullList<ItemStack>)NonNullList.func_191197_a(slots, (Object)ItemStack.field_190927_a);
        for (int min = Math.min(this.inventory.func_70302_i_(), slots), i = 0; i < min; ++i) {
            nev.set(i, this.inventory.inventory.get(i));
        }
        this.inventory.inventory = nev;
    }
    
    public boolean func_70631_g_() {
        return false;
    }
    
    public void func_70690_d(final PotionEffect potioneffectIn) {
    }
    
    protected float func_70672_c(final DamageSource source, final float damage) {
        return 0.0f;
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    public boolean func_70878_b(final EntityAnimal otherAnimal) {
        return false;
    }
    
    public EntityAgeable func_90011_a(final EntityAgeable ageable) {
        return null;
    }
    
    protected void func_70628_a(final boolean wasRecentlyHit, final int lootingModifier) {
        this.inventory.drop(this.field_70170_p, this.func_180425_c());
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        if (source == DamageSource.field_76380_i && !this.field_70128_L) {
            this.func_70106_y();
        }
        return false;
    }
    
    protected void func_70623_bb() {
    }
    
    public void func_70106_y() {
        this.inventory.drop(this.field_70170_p, this.func_180425_c());
        WorldUtil.spawnItemStack(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack((Item)ItemsTAR.CHESTER));
        super.func_70106_y();
    }
    
    public void eatItems() {
        if (this.func_110143_aJ() <= 25.0f && this.eatDelay == 0) {
            for (int a = 0; a < this.inventory.func_70302_i_(); ++a) {
                if (!this.inventory.func_70301_a(a).func_190926_b() && this.inventory.func_70301_a(a).func_77973_b() instanceof ItemFood) {
                    final ItemFood itemfood = (ItemFood)this.inventory.func_70301_a(a).func_77973_b();
                    this.inventory.func_70301_a(a).func_190918_g(1);
                    this.eatDelay = 10 + this.field_70146_Z.nextInt(15);
                    if (this.func_110143_aJ() == 50.0f) {
                        HammerCore.audioProxy.playSoundAt(this.field_70170_p, "random.burp", this.func_180425_c(), 0.5f, this.field_70146_Z.nextFloat() * 0.5f + 0.5f, SoundCategory.AMBIENT);
                    }
                    else {
                        HammerCore.audioProxy.playSoundAt(this.field_70170_p, "random.eat", this.func_180425_c(), 0.5f, this.field_70146_Z.nextFloat() * 0.5f + 0.5f, SoundCategory.AMBIENT);
                    }
                    this.showHeartsOrSmokeFX(true);
                    this.setLidRotation(0.15f);
                    break;
                }
            }
        }
    }
    
    private void pullItems() {
        if (this.eatDelay > 0) {
            return;
        }
        final List<EntityItem> items = this.field_70170_p.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_70165_t - 0.5, this.field_70163_u - 0.5, this.field_70161_v - 0.5, this.field_70165_t + 0.5, this.field_70163_u + 0.5, this.field_70161_v + 0.5));
        for (final EntityItem ei : items) {
            final ItemStack leftover = ItemInsertionUtil.putStackInInventoryAllSlots((IInventory)this.inventory, ei.func_92059_d().func_77946_l(), EnumFacing.UP);
            final boolean changed = InterItemStack.isStackNull(leftover) || !leftover.func_77969_a(ei.func_92059_d());
            if (InterItemStack.isStackNull(leftover)) {
                ei.func_70106_y();
            }
            else {
                ei.func_92058_a(leftover);
            }
            if (changed) {
                this.eatDelay += 2 + this.field_70146_Z.nextInt(4);
            }
        }
    }
    
    public void func_70071_h_() {
        this.field_767_b = this.field_768_a;
        final boolean flag = this.field_70122_E;
        super.func_70071_h_();
        this.updateEntity();
        this.eatItems();
        if (this.field_70122_E && !flag) {
            this.field_768_a = -0.5f;
        }
        this.field_768_a *= 0.6f;
        this.prevLidRotation = this.getLidRotation();
    }
    
    public boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        if (!player.func_146103_bH().getId().equals(this.owner) && !this.field_70170_p.field_72995_K) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("chat.thaumadditions:chester.not_master", new Object[0]));
            return true;
        }
        final ItemStack held = player.func_184586_b(hand);
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemFood && this.func_110143_aJ() < 50.0f) {
            held.func_190918_g(1);
            if (this.func_110143_aJ() == 50.0f) {
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "random.burp", this.func_180425_c(), 0.5f, this.field_70146_Z.nextFloat() * 0.5f + 0.5f, SoundCategory.AMBIENT);
            }
            else {
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "random.eat", this.func_180425_c(), 0.5f, this.field_70146_Z.nextFloat() * 0.5f + 0.5f, SoundCategory.AMBIENT);
            }
            this.showHeartsOrSmokeFX(true);
            this.setLidRotation(0.15f);
            return true;
        }
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemBoneEye && !this.field_70170_p.field_72995_K) {
            if (player.func_70093_af()) {
                this.func_70106_y();
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "thaumcraft:zap", this.func_180425_c(), 0.5f, 1.0f, SoundCategory.PLAYERS);
            }
            else {
                this.staying = !this.staying;
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "thaumcraft:key", this.func_180425_c(), 0.5f, 1.0f, SoundCategory.PLAYERS);
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.thaumadditions:chester." + (this.staying ? "stay" : "follow"), new Object[0]), true);
                HCNet.INSTANCE.sendToAllAround((IPacket)new PacketSyncEntity((Entity)this), new NetworkRegistry.TargetPoint(this.field_70170_p.field_73011_w.getDimension(), this.field_70165_t, this.field_70163_u, this.field_70161_v, 32.0));
            }
            player.func_184609_a(hand);
            return true;
        }
        this.open = true;
        if (player instanceof EntityPlayerMP && !this.field_70170_p.field_72995_K) {
            HCNet.INSTANCE.sendTo((IPacket)new PacketSyncTrunk((Entity)this), (EntityPlayerMP)player);
            HammerCore.audioProxy.playSoundAt(this.field_70170_p, "block.chest.open", this.func_180425_c(), 0.1f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f, SoundCategory.AMBIENT);
        }
        player.field_71070_bA = new ContainerChester(this, player);
        player.func_184609_a(hand);
        return true;
    }
    
    void showHeartsOrSmokeFX(final boolean flag) {
        EnumParticleTypes s = EnumParticleTypes.HEART;
        int amount = 1;
        if (!flag) {
            s = EnumParticleTypes.EXPLOSION_NORMAL;
            amount = 7;
        }
        for (int i = 0; i < amount; ++i) {
            final double d = this.field_70146_Z.nextGaussian() * 0.02;
            final double d2 = this.field_70146_Z.nextGaussian() * 0.02;
            final double d3 = this.field_70146_Z.nextGaussian() * 0.02;
            this.field_70170_p.func_175688_a(s, this.field_70165_t + this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f - this.field_70130_N, this.field_70161_v + 0.5 + this.field_70146_Z.nextFloat() * this.field_70131_O, this.field_70161_v + this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f - this.field_70130_N, d, d2, d3, new int[0]);
        }
    }
    
    protected void updateEntity() {
        boolean sync = false;
        if (this.angerLevel > 0) {
            --this.angerLevel;
        }
        if (this.eatDelay > 0) {
            --this.eatDelay;
        }
        if (this.attackTime > 0) {
            --this.attackTime;
        }
        final MinecraftServer mc = this.func_184102_h();
        this.field_70143_R = 0.0f;
        final EntityPlayer entityplayer = (EntityPlayer)((mc != null) ? mc.func_184103_al().func_177451_a(this.owner) : null);
        if (entityplayer != null) {
            if (!(entityplayer.field_71070_bA instanceof ContainerChester) && this.open) {
                this.open = false;
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "block.chest.close", this.func_180425_c(), 0.1f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f, SoundCategory.AMBIENT);
            }
            Label_0481: {
                if (!this.staying && entityplayer != null && (this.func_70032_d((Entity)entityplayer) > 20.0f || (this.field_70171_ac && this.func_70032_d((Entity)entityplayer) > 8.0f && !entityplayer.func_70090_H()))) {
                    final int i = MathHelper.func_76128_c(entityplayer.field_70165_t) - 2;
                    final int j = MathHelper.func_76128_c(entityplayer.field_70161_v) - 2;
                    final int k = MathHelper.func_76128_c(entityplayer.field_70163_u);
                    for (int l = 0; l <= 4; ++l) {
                        for (int i2 = 0; i2 <= 4; ++i2) {
                            if ((l < 1 || i2 < 1 || l > 3 || i2 > 3) && this.field_70170_p.func_175677_d(new BlockPos(i + l, k - 1, j + i2), true) && !this.field_70170_p.func_175677_d(new BlockPos(i + l, k, j + i2), true) && !this.field_70170_p.func_175677_d(new BlockPos(i + l, k + 1, j + i2), true)) {
                                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "entity.endermen.teleport", i + l + 0.5, (double)k, j + i2 + 0.5, 0.5f, 1.0f, SoundCategory.AMBIENT);
                                this.func_70634_a(i + l + 0.5, (double)k, j + i2 + 0.5);
                                this.showHeartsOrSmokeFX(false);
                                this.func_70624_b((EntityLivingBase)null);
                                this.angerLevel = 0;
                                AuraHelper.polluteAura(this.field_70170_p, this.func_180425_c(), 0.1f, true);
                                break Label_0481;
                            }
                        }
                    }
                }
            }
            boolean move = false;
            if (this.angerLevel > 0 && this.func_70638_az() != null && this.func_70638_az() != entityplayer) {
                this.func_70625_a((Entity)this.func_70638_az(), 10.0f, 20.0f);
                move = true;
                if (this.attackTime <= 0 && this.func_70068_e((Entity)this.func_70638_az()) < 1.5 && this.func_70638_az().func_174813_aQ().field_72337_e > this.func_174813_aQ().field_72338_b && this.func_70638_az().func_174813_aQ().field_72338_b < this.func_174813_aQ().field_72337_e) {
                    final float damage = 0.0f;
                    this.attackTime = 10 + this.field_70146_Z.nextInt(5);
                    if (damage > 0.0f) {
                        this.func_70638_az().func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), damage);
                    }
                    this.setLidRotation(this.getLidRotation() + 0.015f);
                    HammerCore.audioProxy.playSoundAt(this.field_70170_p, "entity.blaze.hit", this.func_180425_c(), 0.5f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f, SoundCategory.HOSTILE);
                }
                if (this.func_70638_az().field_70128_L) {
                    this.func_70624_b((EntityLivingBase)null);
                    this.angerLevel = 5;
                }
            }
            if (entityplayer != null && this.func_70032_d((Entity)entityplayer) > 4.0f && this.angerLevel == 0 && !this.staying) {
                this.func_70625_a((Entity)entityplayer, 10.0f, 20.0f);
                move = true;
            }
            if (this.field_70122_E && this.jumpDelay-- <= 0 && move) {
                this.jumpDelay = this.field_70146_Z.nextInt(10) + 5;
                this.jumpDelay /= 3;
                this.field_70703_bu = true;
                this.field_768_a = 1.0f;
                this.field_70702_br = 0.0f;
                this.field_191988_bg = 0.0f;
                this.field_70747_aH = 0.03f;
                final double div = 0.2;
                this.field_70159_w = com.zeitheron.hammercore.utils.math.MathHelper.clip((entityplayer.field_70165_t - this.field_70165_t) / 16.0, -div, div);
                this.field_70179_y = com.zeitheron.hammercore.utils.math.MathHelper.clip((entityplayer.field_70161_v - this.field_70161_v) / 16.0, -div, div);
                this.func_70664_aZ();
                HammerCore.audioProxy.playSoundAt(this.field_70170_p, "block.chest.close", this.func_180425_c(), 0.1f, this.field_70146_Z.nextFloat() * 0.1f + 0.9f, SoundCategory.AMBIENT);
            }
            else {
                this.field_70703_bu = false;
                if ((this.field_70181_x < 0.0 || this.open) && this.getLidRotation() < 0.5f) {
                    this.setLidRotation(this.getLidRotation() + 0.015f);
                    sync = true;
                }
                if (this.getLidRotation() > 0.5f) {
                    this.setLidRotation(0.5f);
                    sync = true;
                }
                if (this.field_70122_E) {
                    this.field_191988_bg = 0.0f;
                    this.field_70702_br = 0.0f;
                    if (!this.open) {
                        if (this.getLidRotation() > 0.0f) {
                            this.setLidRotation(this.getLidRotation() - 0.1f);
                            sync = true;
                        }
                        if (this.getLidRotation() < 0.0f) {
                            this.setLidRotation(0.0f);
                            sync = true;
                        }
                    }
                }
            }
            if (this.open) {
                this.setLidRotation(this.getLidRotation() + 0.035f);
                sync = true;
            }
            if (this.getLidRotation() > 0.5f) {
                this.setLidRotation(0.5f);
                sync = true;
            }
        }
        if (sync && !this.field_70170_p.field_72995_K) {
            HCNet.INSTANCE.sendToAllAround((IPacket)new PacketSyncEntity((Entity)this), new NetworkRegistry.TargetPoint(this.field_70170_p.field_73011_w.getDimension(), this.field_70165_t, this.field_70163_u, this.field_70161_v, 32.0));
        }
    }
    
    private float updateRotation(final float f, final float f1, final float f2) {
        float f3;
        for (f3 = f1 - f; f3 < -180.0f; f3 += 360.0f) {}
        while (f3 >= 180.0f) {
            f3 -= 360.0f;
        }
        if (f3 > f2) {
            f3 = f2;
        }
        if (f3 < -f2) {
            f3 = -f2;
        }
        return f + f3;
    }
    
    static {
        LID_ROTATION = EntityDataManager.func_187226_a((Class)EntityChester.class, DataSerializers.field_187193_c);
    }
}

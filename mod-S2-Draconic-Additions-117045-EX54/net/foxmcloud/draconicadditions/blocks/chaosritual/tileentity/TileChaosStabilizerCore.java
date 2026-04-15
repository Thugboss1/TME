// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.chaosritual.tileentity;

import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.math.Vec3i;
import com.brandon3055.brandonscore.lib.Vec3I;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.foxmcloud.draconicadditions.items.IChaosItem;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.effect.EntityLightningBolt;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import net.minecraft.util.DamageSource;
import java.util.Random;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

public class TileChaosStabilizerCore extends TileInventoryBase implements ITickable, IActivatableTile
{
    public final ManagedDouble diameter;
    public final ManagedDouble intensity;
    private static final float chaosDamage = 10.0f;
    private static final double suckRadius = 6.0;
    private static final int delayInMultiblockCheck = 20;
    private double actualDiameter;
    private double actualIntensity;
    private final ManagedInt ritualTicks;
    public final ManagedBool isRitualOngoing;
    public final ManagedBool isMultiblock;
    private Random rand;
    private DamageSource chaosBurst;
    
    public TileChaosStabilizerCore() {
        this.diameter = (ManagedDouble)this.register("diameter", (IManagedData)new ManagedDouble(1.0)).syncViaTile().finish();
        this.intensity = (ManagedDouble)this.register("intensity", (IManagedData)new ManagedDouble(0.0)).syncViaTile().finish();
        this.actualDiameter = this.diameter.value;
        this.actualIntensity = this.intensity.value;
        this.ritualTicks = (ManagedInt)this.register("ritualTicks", (IManagedData)new ManagedInt(0)).syncViaTile().finish();
        this.isRitualOngoing = (ManagedBool)this.register("isRitualOngoing", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.isMultiblock = (ManagedBool)this.register("isMultiblock", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.rand = new Random();
        this.chaosBurst = new DamageSource("chaosBurst").func_76348_h();
        this.setInventorySize(1);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        if (DEEventHandler.serverTicks % 10 == 0 && !this.field_145850_b.field_72995_K) {
            this.checkMultiblock();
            this.updateBlock();
        }
        if (!this.isRitualOngoing.value) {
            if (this.isMultiblock.value) {
                this.intensity.value = 0.25;
                final List<Entity> suckEntities = this.field_145850_b.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(6.0));
                for (final Entity e : suckEntities) {
                    if (e instanceof EntityItem) {
                        final IChaosItem item = this.getChaosItem(((EntityItem)e).func_92059_d().func_77973_b());
                        if (item != null && item.isChaosStable(((EntityItem)e).func_92059_d())) {
                            continue;
                        }
                    }
                    final double dx = this.field_174879_c.func_177958_n() + 0.5 - e.field_70165_t;
                    final double dy = this.field_174879_c.func_177956_o() + 0.5 - e.field_70163_u;
                    final double dz = this.field_174879_c.func_177952_p() + 0.5 - e.field_70161_v;
                    final double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    if (distance < 1.1 && e instanceof EntityItem) {
                        final IChaosItem item2 = this.getChaosItem(((EntityItem)e).func_92059_d().func_77973_b());
                        if (item2 != null && this.func_70301_a(0).func_190926_b()) {
                            final ItemStack stack = ((EntityItem)e).func_92059_d();
                            this.func_70299_a(0, stack);
                            this.field_145850_b.func_72900_e(e);
                            this.startRitual();
                            return;
                        }
                        final Entity entity = e;
                        entity.field_70159_w -= e.field_70159_w * 6.0 / 1.5;
                        final Entity entity2 = e;
                        entity2.field_70181_x -= e.field_70181_x * 6.0 / 1.5;
                        final Entity entity3 = e;
                        entity3.field_70179_y -= e.field_70179_y * 6.0 / 1.5;
                        this.playSound(SoundEvents.field_193781_bp, 1.0f, 1.0f);
                    }
                    else {
                        double limit = 1.0 - distance / 6.0;
                        if (limit <= 0.0) {
                            continue;
                        }
                        limit *= limit;
                        final Entity entity4 = e;
                        entity4.field_70159_w += dx / distance * limit * 0.4;
                        final Entity entity5 = e;
                        entity5.field_70181_x += dy / distance * limit * 0.4;
                        final Entity entity6 = e;
                        entity6.field_70179_y += dz / distance * limit * 0.4;
                    }
                }
            }
            else {
                this.intensity.value = 0.0;
            }
        }
        else if (this.isMultiblock.value) {
            final ManagedInt ritualTicks = this.ritualTicks;
            ++ritualTicks.value;
            final List<Entity> suckEntities = this.field_145850_b.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(12.0));
            for (final Entity e : suckEntities) {
                final double dx = this.field_174879_c.func_177958_n() + 0.5 - e.field_70165_t;
                final double dy = this.field_174879_c.func_177956_o() + 0.5 - e.field_70163_u;
                final double dz = this.field_174879_c.func_177952_p() + 0.5 - e.field_70161_v;
                final double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (distance < 3.1) {
                    if (e instanceof EntityItem) {
                        final IChaosItem item2 = this.getChaosItem(((EntityItem)e).func_92059_d().func_77973_b());
                        if (item2 != null) {
                            this.field_145850_b.func_72900_e(e);
                            continue;
                        }
                        continue;
                    }
                    else if (e instanceof EntityPlayer) {
                        final EntityPlayer ePlayer = (EntityPlayer)e;
                        if (!(ePlayer instanceof FakePlayer)) {
                            ePlayer.func_70097_a(this.chaosBurst, 5.0f);
                        }
                    }
                    else if (e instanceof EntityLiving) {
                        ((EntityLiving)e).func_70097_a(this.chaosBurst, 20.0f);
                    }
                }
                double limit = 1.0 - distance / (6.0 * this.diameter.value);
                if (limit > 0.0) {
                    limit *= limit;
                    final Entity entity7 = e;
                    entity7.field_70159_w += dx / distance * limit * 0.8;
                    final Entity entity8 = e;
                    entity8.field_70181_x += dy / distance * limit * 0.8;
                    final Entity entity9 = e;
                    entity9.field_70179_y += dz / distance * limit * 0.8;
                }
            }
            if (this.ritualTicks.value < 260 && DEEventHandler.serverTicks % 10 == 0) {
                this.playSound(DESoundHandler.sunDialEffect, 1.0f, 0.5f);
            }
            if (this.ritualTicks.value >= 120 && this.ritualTicks.value < 260 && DEEventHandler.serverTicks % 4 == 0 && this.rand.nextBoolean()) {
                final int i = this.rand.nextInt(4);
                switch (i) {
                    case 0: {
                        this.field_145850_b.func_72838_d((Entity)new EntityLightningBolt(this.field_145850_b, (double)(this.field_174879_c.func_177958_n() + 2), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p(), false));
                        break;
                    }
                    case 1: {
                        this.field_145850_b.func_72838_d((Entity)new EntityLightningBolt(this.field_145850_b, (double)(this.field_174879_c.func_177958_n() - 2), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p(), false));
                        break;
                    }
                    case 2: {
                        this.field_145850_b.func_72838_d((Entity)new EntityLightningBolt(this.field_145850_b, (double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 2), false));
                        break;
                    }
                    case 3: {
                        this.field_145850_b.func_72838_d((Entity)new EntityLightningBolt(this.field_145850_b, (double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() - 2), false));
                        break;
                    }
                }
            }
            if (this.ritualTicks.value == 200) {
                this.diameter.value = 3.0;
                this.intensity.value = 0.8;
            }
            else if (this.ritualTicks.value == 260) {
                this.diameter.value = 5.1;
                this.intensity.value = 1.0;
            }
            if (this.ritualTicks.value >= 340) {
                this.endRitual(this.checkMultiblock());
            }
        }
        else {
            this.endRitual(false);
        }
    }
    
    private IChaosItem getChaosItem(final Item item) {
        IChaosItem cItem = null;
        if (item instanceof IChaosItem) {
            cItem = (IChaosItem)item;
        }
        else if (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d() instanceof IChaosItem) {
            cItem = (IChaosItem)((ItemBlock)item).func_179223_d();
        }
        return cItem;
    }
    
    private boolean checkMultiblock() {
        this.isMultiblock.value = true;
        final List<BlockPos> check = new ArrayList<BlockPos>();
        check.add(new BlockPos(this.field_174879_c.func_177958_n() + 2, this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()));
        check.add(new BlockPos(this.field_174879_c.func_177958_n() - 2, this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()));
        check.add(new BlockPos(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 2));
        check.add(new BlockPos(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() - 2));
        for (final BlockPos checkPos : check) {
            if (this.field_145850_b.func_180495_p(checkPos).func_177230_c().equals(Block.func_149684_b("draconicevolution:draconic_block"))) {
                continue;
            }
            return this.isMultiblock.value = false;
        }
        check.clear();
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -1, -1), this.field_174879_c.func_177982_a(1, 1, 1))));
        for (final BlockPos checkPos : check) {
            if (checkPos.equals((Object)this.field_174879_c)) {
                continue;
            }
            if (this.field_145850_b.func_175623_d(checkPos)) {
                continue;
            }
            return this.isMultiblock.value = false;
        }
        check.clear();
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-2, -2, -2), this.field_174879_c.func_177982_a(2, -2, 2))));
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(0, -2, -3), this.field_174879_c.func_177982_a(0, 0, -3))));
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(0, -2, 3), this.field_174879_c.func_177982_a(0, 0, 3))));
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-3, -2, 0), this.field_174879_c.func_177982_a(-3, 0, 0))));
        check.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(3, -2, 0), this.field_174879_c.func_177982_a(3, 0, 0))));
        for (final BlockPos checkPos : check) {
            if (this.field_145850_b.func_180495_p(checkPos).func_177230_c().equals(Block.func_149684_b("draconicevolution:infused_obsidian"))) {
                continue;
            }
            return this.isMultiblock.value = false;
        }
        return true;
    }
    
    private BlockPos getOffsetPos(final Vec3I vec) {
        return this.field_174879_c.func_177973_b((Vec3i)vec.getPos());
    }
    
    private Vec3I getOffsetVec(final BlockPos offsetPos) {
        return new Vec3I(this.field_174879_c.func_177973_b((Vec3i)offsetPos));
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    public double func_145833_n() {
        return 40960.0;
    }
    
    private void sendMessage(final EntityPlayer player, final String message) {
        if (!this.field_145850_b.field_72995_K) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation(message, new Object[0]), true);
        }
    }
    
    private void playSound(final SoundEvent sound, final float volume, final float pitch) {
        if (!this.field_145850_b.field_72995_K) {
            DESoundHandler.playSoundFromServer(this.field_145850_b, new Vec3D(this.field_174879_c), sound, SoundCategory.BLOCKS, volume, pitch, false, 128.0);
        }
    }
    
    public double getCoreDiameter() {
        if (this.diameter.value > this.actualDiameter) {
            this.actualDiameter += 0.0020000000949949026;
        }
        else if (this.diameter.value < this.actualDiameter) {
            this.actualDiameter -= 0.0020000000949949026;
        }
        return this.actualDiameter;
    }
    
    public double getCoreIntensity() {
        if (this.intensity.value > this.actualIntensity) {
            this.actualIntensity += 5.000000237487257E-4;
        }
        else if (this.intensity.value < this.actualIntensity) {
            this.actualIntensity -= 5.000000237487257E-4;
        }
        else if (this.isMultiblock.value && this.rand.nextInt(10) == 0) {
            final ManagedDouble intensity = this.intensity;
            intensity.value += this.rand.nextDouble() / 10.0;
        }
        return this.actualIntensity;
    }
    
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.field_145850_b.field_72995_K) {
            return true;
        }
        if (this.isMultiblock.value || player.func_184812_l_()) {
            final ItemStack stack = player.func_184586_b(hand);
            if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
                if (this.func_70301_a(0).func_190926_b()) {
                    final IChaosItem item = this.getChaosItem(stack.func_77973_b());
                    if (item != null) {
                        if (item.isChaosStable(stack)) {
                            this.sendMessage(player, "msg.da.chaosStabilizer.alreadyStabilized");
                        }
                        else if (player.func_184812_l_()) {
                            final ItemStack newStack = stack.func_77979_a(1);
                            this.playSound(SoundEvents.field_187525_aO, 1.0f, 0.2f);
                            item.setChaosStable(newStack, true);
                            final EntityItem chaosItem = new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o() + 1.01, (double)this.field_174879_c.func_177952_p(), newStack);
                            this.field_145850_b.func_72838_d((Entity)chaosItem);
                        }
                        else {
                            this.sendMessage(player, "msg.da.chaosStabilizer.canStabilize");
                        }
                    }
                    else {
                        this.sendMessage(player, "msg.da.chaosStabilizer.cannotStabilize");
                    }
                }
                else {
                    this.sendMessage(player, "msg.da.chaosStabilizer.full");
                }
            }
            else if (!this.field_145850_b.field_72995_K && !player.func_184812_l_()) {
                final CustomArmorHandler.ArmorSummery armor = new CustomArmorHandler.ArmorSummery().getSummery(player);
                if (armor.maxProtectionPoints > 10.0f) {
                    if (armor.protectionPoints >= armor.maxProtectionPoints / 2.0f) {
                        player.func_70097_a(new DamageSource("chaosBurst").func_76348_h(), armor.maxProtectionPoints / 2.0f);
                    }
                    else {
                        player.func_70097_a(this.chaosBurst, armor.protectionPoints + 2.5f);
                    }
                }
                else {
                    player.func_70097_a(this.chaosBurst, 10.0f);
                }
                this.sendMessage(player, "msg.da.chaosStabilizer.emptyHand");
            }
        }
        else {
            this.sendMessage(player, "msg.da.chaosStabilizer.notMultiblock");
        }
        return true;
    }
    
    private void startRitual() {
        if (!this.isRitualOngoing.value) {
            this.playSound(SoundEvents.field_187525_aO, 1.0f, 0.2f);
            this.isRitualOngoing.value = true;
            this.diameter.value = 2.5;
            this.intensity.value = 0.6;
            this.func_70296_d();
            this.updateBlock();
        }
    }
    
    private void endRitual(final boolean complete) {
        if (this.isRitualOngoing.value) {
            this.isRitualOngoing.value = false;
            this.ritualTicks.value = 0;
            this.diameter.value = 1.0;
            this.intensity.value = 0.25;
            final ItemStack invStack = this.func_70304_b(0);
            if (!this.field_145850_b.field_72995_K) {
                if (complete) {
                    this.isMultiblock.value = false;
                    final List<BlockPos> check = new ArrayList<BlockPos>();
                    check.add(new BlockPos(this.field_174879_c.func_177958_n() + 2, this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()));
                    check.add(new BlockPos(this.field_174879_c.func_177958_n() - 2, this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()));
                    check.add(new BlockPos(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 2));
                    check.add(new BlockPos(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() - 2));
                    for (final BlockPos checkPos : check) {
                        this.field_145850_b.func_175698_g(checkPos);
                        this.field_145850_b.func_72838_d((Entity)new EntityLightningBolt(this.field_145850_b, (double)checkPos.func_177958_n(), (double)(checkPos.func_177956_o() + 1), (double)checkPos.func_177952_p(), true));
                    }
                    this.getChaosItem(invStack.func_77973_b()).setChaosStable(invStack, true);
                }
                final EntityItem chaosItem = new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o() + 1.01, (double)this.field_174879_c.func_177952_p(), invStack);
                this.field_145850_b.func_72838_d((Entity)chaosItem);
                chaosItem.field_70159_w = 0.0;
                chaosItem.field_70181_x = 0.0;
                chaosItem.field_70179_y = 0.0;
            }
            this.func_70296_d();
            this.updateBlock();
        }
    }
}

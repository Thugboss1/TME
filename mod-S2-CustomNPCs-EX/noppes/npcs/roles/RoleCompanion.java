// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Items;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.google.common.collect.HashMultimap;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.item.ItemArmor;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;
import java.util.UUID;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.roles.companion.CompanionGuard;
import noppes.npcs.roles.companion.CompanionFarmer;
import noppes.npcs.roles.companion.CompanionTrader;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumParts;
import noppes.npcs.entity.EntityCustomNpc;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemFood;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;
import noppes.npcs.controllers.data.PlayerData;
import java.util.TreeMap;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.roles.companion.CompanionFoodStats;
import noppes.npcs.roles.companion.CompanionJobInterface;
import noppes.npcs.constants.EnumCompanionJobs;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.constants.EnumCompanionStage;
import noppes.npcs.constants.EnumCompanionTalent;
import java.util.Map;
import noppes.npcs.NpcMiscInventory;

public class RoleCompanion extends RoleInterface
{
    public NpcMiscInventory inventory;
    public String uuid;
    public String ownerName;
    public Map<EnumCompanionTalent, Integer> talents;
    public boolean canAge;
    public long ticksActive;
    public EnumCompanionStage stage;
    public EntityPlayer owner;
    public int companionID;
    public EnumCompanionJobs job;
    public CompanionJobInterface jobInterface;
    public boolean hasInv;
    public boolean defendOwner;
    public CompanionFoodStats foodstats;
    private int eatingTicks;
    private IItemStack eating;
    private int eatingDelay;
    public int currentExp;
    
    public RoleCompanion(final EntityNPCInterface npc) {
        super(npc);
        this.uuid = "";
        this.ownerName = "";
        this.talents = new TreeMap<EnumCompanionTalent, Integer>();
        this.canAge = true;
        this.ticksActive = 0L;
        this.stage = EnumCompanionStage.FULLGROWN;
        this.owner = null;
        this.job = EnumCompanionJobs.NONE;
        this.jobInterface = null;
        this.hasInv = true;
        this.defendOwner = true;
        this.foodstats = new CompanionFoodStats();
        this.eatingTicks = 20;
        this.eating = null;
        this.eatingDelay = 0;
        this.currentExp = 0;
        this.inventory = new NpcMiscInventory(12);
    }
    
    @Override
    public boolean aiShouldExecute() {
        final EntityPlayer prev = this.owner;
        this.owner = this.getOwner();
        if (this.jobInterface != null && this.jobInterface.isSelfSufficient()) {
            return true;
        }
        if (this.owner == null && !this.uuid.isEmpty()) {
            this.npc.field_70128_L = true;
        }
        else if (prev != this.owner && this.owner != null) {
            this.ownerName = this.owner.getDisplayNameString();
            final PlayerData data = PlayerData.get(this.owner);
            if (data.companionID != this.companionID) {
                this.npc.field_70128_L = true;
            }
        }
        return this.owner != null;
    }
    
    @Override
    public void aiUpdateTask() {
        if (this.owner != null && (this.jobInterface == null || !this.jobInterface.isSelfSufficient())) {
            this.foodstats.onUpdate(this.npc);
        }
        if (this.foodstats.getFoodLevel() >= 18) {
            this.npc.stats.healthRegen = 0;
            this.npc.stats.combatRegen = 0;
        }
        if (this.foodstats.needFood() && this.isSitting()) {
            if (this.eatingDelay > 0) {
                --this.eatingDelay;
                return;
            }
            final IItemStack prev = this.eating;
            this.eating = this.getFood();
            if (prev != null && this.eating == null) {
                this.npc.setRoleData("");
            }
            if (prev == null && this.eating != null) {
                this.npc.setRoleData("eating");
                this.eatingTicks = 20;
            }
            if (this.isEating()) {
                this.doEating();
            }
        }
        else if (this.eating != null && !this.isSitting()) {
            this.eating = null;
            this.eatingDelay = 20;
            this.npc.setRoleData("");
        }
        ++this.ticksActive;
        if (this.canAge && this.stage != EnumCompanionStage.FULLGROWN) {
            if (this.stage == EnumCompanionStage.BABY && this.ticksActive > EnumCompanionStage.CHILD.matureAge) {
                this.matureTo(EnumCompanionStage.CHILD);
            }
            else if (this.stage == EnumCompanionStage.CHILD && this.ticksActive > EnumCompanionStage.TEEN.matureAge) {
                this.matureTo(EnumCompanionStage.TEEN);
            }
            else if (this.stage == EnumCompanionStage.TEEN && this.ticksActive > EnumCompanionStage.ADULT.matureAge) {
                this.matureTo(EnumCompanionStage.ADULT);
            }
            else if (this.stage == EnumCompanionStage.ADULT && this.ticksActive > EnumCompanionStage.FULLGROWN.matureAge) {
                this.matureTo(EnumCompanionStage.FULLGROWN);
            }
        }
    }
    
    @Override
    public void clientUpdate() {
        if (this.npc.getRoleData().equals("eating")) {
            this.eating = this.getFood();
            if (this.isEating()) {
                this.doEating();
            }
        }
        else if (this.eating != null) {
            this.eating = null;
        }
    }
    
    private void doEating() {
        if (this.eating == null || this.eating.isEmpty()) {
            return;
        }
        ItemStack eating = this.eating.getMCItemStack();
        if (this.npc.field_70170_p.field_72995_K) {
            final Random rand = this.npc.func_70681_au();
            for (int j = 0; j < 2; ++j) {
                final Vec3d vec3 = new Vec3d((rand.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
                vec3.func_178785_b(-this.npc.field_70125_A * 3.1415927f / 180.0f);
                vec3.func_178789_a(-this.npc.field_70761_aq * 3.1415927f / 180.0f);
                Vec3d vec4 = new Vec3d((rand.nextFloat() - 0.5) * 0.3, -rand.nextFloat() * 0.6 - 0.3, this.npc.field_70130_N / 2.0f + 0.1);
                vec4.func_178785_b(-this.npc.field_70125_A * 3.1415927f / 180.0f);
                vec4.func_178789_a(-this.npc.field_70761_aq * 3.1415927f / 180.0f);
                vec4 = vec4.func_72441_c(this.npc.field_70165_t, this.npc.field_70163_u + this.npc.field_70131_O + 0.1, this.npc.field_70161_v);
                final String s = "iconcrack_" + Item.func_150891_b(eating.func_77973_b());
                if (eating.func_77981_g()) {
                    this.npc.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, vec4.field_72450_a, vec4.field_72448_b, vec4.field_72449_c, vec3.field_72450_a, vec3.field_72448_b + 0.05, vec3.field_72449_c, new int[] { Item.func_150891_b(eating.func_77973_b()), eating.func_77960_j() });
                }
                else {
                    this.npc.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, vec4.field_72450_a, vec4.field_72448_b, vec4.field_72449_c, vec3.field_72450_a, vec3.field_72448_b + 0.05, vec3.field_72449_c, new int[] { Item.func_150891_b(eating.func_77973_b()) });
                }
            }
        }
        else {
            --this.eatingTicks;
            if (this.eatingTicks <= 0) {
                if (this.inventory.decrStackSize(eating, 1)) {
                    final ItemFood food = (ItemFood)eating.func_77973_b();
                    this.foodstats.onFoodEaten(food, eating);
                    this.npc.func_184185_a(SoundEvents.field_187739_dZ, 0.5f, this.npc.func_70681_au().nextFloat() * 0.1f + 0.9f);
                }
                this.eatingDelay = 20;
                this.npc.setRoleData("");
                eating = null;
            }
            else if (this.eatingTicks > 3 && this.eatingTicks % 2 == 0) {
                final Random rand = this.npc.func_70681_au();
                this.npc.func_184185_a(SoundEvents.field_187537_bA, 0.5f + 0.5f * rand.nextInt(2), (rand.nextFloat() - rand.nextFloat()) * 0.2f + 1.0f);
            }
        }
    }
    
    public void matureTo(final EnumCompanionStage stage) {
        this.stage = stage;
        final EntityCustomNpc npc = (EntityCustomNpc)this.npc;
        npc.ais.animationType = stage.animation;
        if (stage == EnumCompanionStage.BABY) {
            npc.modelData.getPartConfig(EnumParts.ARM_LEFT).setScale(0.5f, 0.5f, 0.5f);
            npc.modelData.getPartConfig(EnumParts.LEG_LEFT).setScale(0.5f, 0.5f, 0.5f);
            npc.modelData.getPartConfig(EnumParts.BODY).setScale(0.5f, 0.5f, 0.5f);
            npc.modelData.getPartConfig(EnumParts.HEAD).setScale(0.7f, 0.7f, 0.7f);
            npc.ais.onAttack = 1;
            npc.ais.setWalkingSpeed(3);
            if (!this.talents.containsKey(EnumCompanionTalent.INVENTORY)) {
                this.talents.put(EnumCompanionTalent.INVENTORY, 0);
            }
        }
        if (stage == EnumCompanionStage.CHILD) {
            npc.modelData.getPartConfig(EnumParts.ARM_LEFT).setScale(0.6f, 0.6f, 0.6f);
            npc.modelData.getPartConfig(EnumParts.LEG_LEFT).setScale(0.6f, 0.6f, 0.6f);
            npc.modelData.getPartConfig(EnumParts.BODY).setScale(0.6f, 0.6f, 0.6f);
            npc.modelData.getPartConfig(EnumParts.HEAD).setScale(0.8f, 0.8f, 0.8f);
            npc.ais.onAttack = 0;
            npc.ais.setWalkingSpeed(4);
            if (!this.talents.containsKey(EnumCompanionTalent.SWORD)) {
                this.talents.put(EnumCompanionTalent.SWORD, 0);
            }
        }
        if (stage == EnumCompanionStage.TEEN) {
            npc.modelData.getPartConfig(EnumParts.ARM_LEFT).setScale(0.8f, 0.8f, 0.8f);
            npc.modelData.getPartConfig(EnumParts.LEG_LEFT).setScale(0.8f, 0.8f, 0.8f);
            npc.modelData.getPartConfig(EnumParts.BODY).setScale(0.8f, 0.8f, 0.8f);
            npc.modelData.getPartConfig(EnumParts.HEAD).setScale(0.9f, 0.9f, 0.9f);
            npc.ais.onAttack = 0;
            npc.ais.setWalkingSpeed(5);
            if (!this.talents.containsKey(EnumCompanionTalent.ARMOR)) {
                this.talents.put(EnumCompanionTalent.ARMOR, 0);
            }
        }
        if (stage == EnumCompanionStage.ADULT || stage == EnumCompanionStage.FULLGROWN) {
            npc.modelData.getPartConfig(EnumParts.ARM_LEFT).setScale(1.0f, 1.0f, 1.0f);
            npc.modelData.getPartConfig(EnumParts.LEG_LEFT).setScale(1.0f, 1.0f, 1.0f);
            npc.modelData.getPartConfig(EnumParts.BODY).setScale(1.0f, 1.0f, 1.0f);
            npc.modelData.getPartConfig(EnumParts.HEAD).setScale(1.0f, 1.0f, 1.0f);
            npc.ais.onAttack = 0;
            npc.ais.setWalkingSpeed(5);
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("CompanionInventory", (NBTBase)this.inventory.getToNBT());
        compound.func_74778_a("CompanionOwner", this.uuid);
        compound.func_74778_a("CompanionOwnerName", this.ownerName);
        compound.func_74768_a("CompanionID", this.companionID);
        compound.func_74768_a("CompanionStage", this.stage.ordinal());
        compound.func_74768_a("CompanionExp", this.currentExp);
        compound.func_74757_a("CompanionCanAge", this.canAge);
        compound.func_74772_a("CompanionAge", this.ticksActive);
        compound.func_74757_a("CompanionHasInv", this.hasInv);
        compound.func_74757_a("CompanionDefendOwner", this.defendOwner);
        this.foodstats.writeNBT(compound);
        compound.func_74768_a("CompanionJob", this.job.ordinal());
        if (this.jobInterface != null) {
            compound.func_74782_a("CompanionJobData", (NBTBase)this.jobInterface.getNBT());
        }
        final NBTTagList list = new NBTTagList();
        for (final EnumCompanionTalent talent : this.talents.keySet()) {
            final NBTTagCompound c = new NBTTagCompound();
            c.func_74768_a("Talent", talent.ordinal());
            c.func_74768_a("Exp", (int)this.talents.get(talent));
            list.func_74742_a((NBTBase)c);
        }
        compound.func_74782_a("CompanionTalents", (NBTBase)list);
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.inventory.setFromNBT(compound.func_74775_l("CompanionInventory"));
        this.uuid = compound.func_74779_i("CompanionOwner");
        this.ownerName = compound.func_74779_i("CompanionOwnerName");
        this.companionID = compound.func_74762_e("CompanionID");
        this.stage = EnumCompanionStage.values()[compound.func_74762_e("CompanionStage")];
        this.currentExp = compound.func_74762_e("CompanionExp");
        this.canAge = compound.func_74767_n("CompanionCanAge");
        this.ticksActive = compound.func_74763_f("CompanionAge");
        this.hasInv = compound.func_74767_n("CompanionHasInv");
        this.defendOwner = compound.func_74767_n("CompanionDefendOwner");
        this.foodstats.readNBT(compound);
        final NBTTagList list = compound.func_150295_c("CompanionTalents", 10);
        final Map<EnumCompanionTalent, Integer> talents = new TreeMap<EnumCompanionTalent, Integer>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound c = list.func_150305_b(i);
            final EnumCompanionTalent talent = EnumCompanionTalent.values()[c.func_74762_e("Talent")];
            talents.put(talent, c.func_74762_e("Exp"));
        }
        this.talents = talents;
        this.setJob(compound.func_74762_e("CompanionJob"));
        if (this.jobInterface != null) {
            this.jobInterface.setNBT(compound.func_74775_l("CompanionJobData"));
        }
        this.setStats();
    }
    
    private void setJob(final int i) {
        this.job = EnumCompanionJobs.values()[i];
        if (this.job == EnumCompanionJobs.SHOP) {
            this.jobInterface = new CompanionTrader();
        }
        else if (this.job == EnumCompanionJobs.FARMER) {
            this.jobInterface = new CompanionFarmer();
        }
        else if (this.job == EnumCompanionJobs.GUARD) {
            this.jobInterface = new CompanionGuard();
        }
        else {
            this.jobInterface = null;
        }
        if (this.jobInterface != null) {
            this.jobInterface.npc = this.npc;
        }
    }
    
    @Override
    public void interact(final EntityPlayer player) {
        this.interact(player, false);
    }
    
    public void interact(final EntityPlayer player, final boolean openGui) {
        if (player != null && this.job == EnumCompanionJobs.SHOP) {
            ((CompanionTrader)this.jobInterface).interact(player);
        }
        if (player != this.owner || !this.npc.func_70089_S() || this.npc.isAttacking()) {
            return;
        }
        if (player.func_70093_af() || openGui) {
            this.openGui(player);
        }
        else {
            this.setSitting(!this.isSitting());
        }
    }
    
    public int getTotalLevel() {
        int level = 0;
        for (final EnumCompanionTalent talent : this.talents.keySet()) {
            level += this.getTalentLevel(talent);
        }
        return level;
    }
    
    public int getMaxExp() {
        return 500 + this.getTotalLevel() * 200;
    }
    
    public void addExp(final int exp) {
        if (this.canAddExp(exp)) {
            this.currentExp += exp;
        }
    }
    
    public boolean canAddExp(final int exp) {
        final int newExp = this.currentExp + exp;
        return newExp >= 0 && newExp < this.getMaxExp();
    }
    
    public void gainExp(final int chance) {
        if (this.npc.func_70681_au().nextInt(chance) == 0) {
            this.addExp(1);
        }
    }
    
    private void openGui(final EntityPlayer player) {
        NoppesUtilServer.sendOpenGui(player, EnumGuiType.Companion, this.npc);
    }
    
    public EntityPlayer getOwner() {
        if (this.uuid == null || this.uuid.isEmpty()) {
            return null;
        }
        try {
            final UUID id = UUID.fromString(this.uuid);
            if (id != null) {
                return NoppesUtilServer.getPlayer(this.npc.func_184102_h(), id);
            }
        }
        catch (final IllegalArgumentException ex) {}
        return null;
    }
    
    public void setOwner(final EntityPlayer player) {
        this.uuid = player.func_110124_au().toString();
    }
    
    public boolean hasTalent(final EnumCompanionTalent talent) {
        return this.getTalentLevel(talent) > 0;
    }
    
    public int getTalentLevel(final EnumCompanionTalent talent) {
        if (!this.talents.containsKey(talent)) {
            return 0;
        }
        final int exp = this.talents.get(talent);
        if (exp >= 5000) {
            return 5;
        }
        if (exp >= 3000) {
            return 4;
        }
        if (exp >= 1700) {
            return 3;
        }
        if (exp >= 1000) {
            return 2;
        }
        if (exp >= 400) {
            return 1;
        }
        return 0;
    }
    
    public Integer getNextLevel(final EnumCompanionTalent talent) {
        if (!this.talents.containsKey(talent)) {
            return 0;
        }
        final int exp = this.talents.get(talent);
        if (exp < 400) {
            return 400;
        }
        if (exp < 1000) {
            return 700;
        }
        if (exp < 1700) {
            return 1700;
        }
        if (exp < 3000) {
            return 3000;
        }
        return 5000;
    }
    
    public void levelSword() {
        if (!this.talents.containsKey(EnumCompanionTalent.SWORD)) {
            return;
        }
    }
    
    public void levelTalent(final EnumCompanionTalent talent, final int exp) {
        if (!this.talents.containsKey(EnumCompanionTalent.SWORD)) {
            return;
        }
        this.talents.put(talent, exp + this.talents.get(talent));
    }
    
    public int getExp(final EnumCompanionTalent talent) {
        if (this.talents.containsKey(talent)) {
            return this.talents.get(talent);
        }
        return -1;
    }
    
    public void setExp(final EnumCompanionTalent talent, final int exp) {
        this.talents.put(talent, exp);
    }
    
    private boolean isWeapon(final ItemStack item) {
        return item != null && item.func_77973_b() != null && (item.func_77973_b() instanceof ItemSword || item.func_77973_b() instanceof ItemBow || item.func_77973_b() == Item.func_150898_a(Blocks.field_150347_e));
    }
    
    public boolean canWearWeapon(final IItemStack stack) {
        if (stack == null || stack.getMCItemStack().func_77973_b() == null) {
            return false;
        }
        final Item item = stack.getMCItemStack().func_77973_b();
        if (item instanceof ItemSword) {
            return this.canWearSword(stack);
        }
        if (item instanceof ItemBow) {
            return this.getTalentLevel(EnumCompanionTalent.RANGED) > 2;
        }
        return item == Item.func_150898_a(Blocks.field_150347_e) && this.getTalentLevel(EnumCompanionTalent.RANGED) > 1;
    }
    
    public boolean canWearArmor(final ItemStack item) {
        final int level = this.getTalentLevel(EnumCompanionTalent.ARMOR);
        if (item == null || !(item.func_77973_b() instanceof ItemArmor) || level <= 0) {
            return false;
        }
        if (level >= 5) {
            return true;
        }
        final ItemArmor armor = (ItemArmor)item.func_77973_b();
        final int reduction = (int)ObfuscationReflectionHelper.getPrivateValue((Class)ItemArmor.ArmorMaterial.class, (Object)armor.func_82812_d(), 6);
        return (reduction <= 5 && level >= 1) || (reduction <= 7 && level >= 2) || (reduction <= 15 && level >= 3) || (reduction <= 33 && level >= 4);
    }
    
    public boolean canWearSword(final IItemStack item) {
        final int level = this.getTalentLevel(EnumCompanionTalent.SWORD);
        return item != null && item.getMCItemStack().func_77973_b() instanceof ItemSword && level > 0 && (level >= 5 || this.getSwordDamage(item) - level < 4.0);
    }
    
    private double getSwordDamage(final IItemStack item) {
        if (item == null || !(item.getMCItemStack().func_77973_b() instanceof ItemSword)) {
            return 0.0;
        }
        final HashMultimap map = (HashMultimap)item.getMCItemStack().func_111283_C(EntityEquipmentSlot.MAINHAND);
        for (final Map.Entry entry : map.entries()) {
            if (entry.getKey().equals(SharedMonsterAttributes.field_111264_e.func_111108_a())) {
                final AttributeModifier mod = entry.getValue();
                return mod.func_111164_d();
            }
        }
        return 0.0;
    }
    
    public void setStats() {
        final IItemStack weapon = this.npc.inventory.getRightHand();
        this.npc.stats.melee.setStrength((int)(1.0 + this.getSwordDamage(weapon)));
        this.npc.stats.healthRegen = 0;
        this.npc.stats.combatRegen = 0;
        final int ranged = this.getTalentLevel(EnumCompanionTalent.RANGED);
        if (ranged > 0 && weapon != null) {
            final Item item = weapon.getMCItemStack().func_77973_b();
            if (ranged > 0 && item == Item.func_150898_a(Blocks.field_150347_e)) {
                this.npc.inventory.setProjectile(weapon);
            }
            if (ranged > 0 && item instanceof ItemBow) {
                this.npc.inventory.setProjectile(NpcAPI.Instance().getIItemStack(new ItemStack(Items.field_151032_g)));
            }
        }
        this.inventory.setSize(2 + this.getTalentLevel(EnumCompanionTalent.INVENTORY) * 2);
    }
    
    public void setSelfsuficient(final boolean bo) {
        if (this.owner == null || (this.jobInterface != null && bo == this.jobInterface.isSelfSufficient())) {
            return;
        }
        final PlayerData data = PlayerData.get(this.owner);
        if (!bo && data.hasCompanion()) {
            return;
        }
        data.setCompanion(bo ? null : this.npc);
        if (this.job == EnumCompanionJobs.GUARD) {
            ((CompanionGuard)this.jobInterface).isStanding = bo;
        }
        else if (this.job == EnumCompanionJobs.FARMER) {
            ((CompanionFarmer)this.jobInterface).isStanding = bo;
        }
    }
    
    public void setSitting(final boolean sit) {
        if (sit) {
            this.npc.ais.animationType = 1;
            this.npc.ais.onAttack = 3;
            this.npc.ais.setStartPos(new BlockPos((Entity)this.npc));
            this.npc.func_70661_as().func_75499_g();
            this.npc.func_70634_a((double)this.npc.getStartXPos(), this.npc.field_70163_u, (double)this.npc.getStartZPos());
        }
        else {
            this.npc.ais.animationType = this.stage.animation;
            this.npc.ais.onAttack = 0;
        }
        this.npc.updateAI = true;
    }
    
    public boolean isSitting() {
        return this.npc.ais.animationType == 1;
    }
    
    public float applyArmorCalculations(final DamageSource source, float damage) {
        if (!this.hasInv || this.getTalentLevel(EnumCompanionTalent.ARMOR) <= 0) {
            return damage;
        }
        if (!source.func_76363_c()) {
            this.damageArmor(damage);
            final int i = 25 - this.getTotalArmorValue();
            final float f1 = damage * i;
            damage = f1 / 25.0f;
        }
        return damage;
    }
    
    private void damageArmor(float damage) {
        damage /= 4.0f;
        if (damage < 1.0f) {
            damage = 1.0f;
        }
        boolean hasArmor = false;
        final Iterator<Map.Entry<Integer, IItemStack>> ita = this.npc.inventory.armor.entrySet().iterator();
        while (ita.hasNext()) {
            final Map.Entry<Integer, IItemStack> entry = ita.next();
            final IItemStack item = entry.getValue();
            if (item != null) {
                if (!(item.getMCItemStack().func_77973_b() instanceof ItemArmor)) {
                    continue;
                }
                hasArmor = true;
                item.getMCItemStack().func_77972_a((int)damage, (EntityLivingBase)this.npc);
                if (item.getStackSize() > 0) {
                    continue;
                }
                ita.remove();
            }
        }
        this.gainExp(hasArmor ? 4 : 8);
    }
    
    public int getTotalArmorValue() {
        int armorValue = 0;
        for (final IItemStack armor : this.npc.inventory.armor.values()) {
            if (armor != null && armor.getMCItemStack().func_77973_b() instanceof ItemArmor) {
                armorValue += ((ItemArmor)armor.getMCItemStack().func_77973_b()).field_77879_b;
            }
        }
        return armorValue;
    }
    
    @Override
    public boolean isFollowing() {
        return (this.jobInterface == null || !this.jobInterface.isSelfSufficient()) && this.owner != null && !this.isSitting();
    }
    
    @Override
    public boolean defendOwner() {
        return this.defendOwner && this.owner != null && this.stage != EnumCompanionStage.BABY && (this.jobInterface == null || !this.jobInterface.isSelfSufficient());
    }
    
    public boolean hasOwner() {
        return !this.uuid.isEmpty();
    }
    
    public void addMovementStat(final double x, final double y, final double z) {
        final int i = Math.round(MathHelper.func_76133_a(x * x + y * y + z * z) * 100.0f);
        if (this.npc.isAttacking()) {
            this.foodstats.addExhaustion(0.04f * i * 0.01f);
        }
        else {
            this.foodstats.addExhaustion(0.02f * i * 0.01f);
        }
    }
    
    private IItemStack getFood() {
        final List<ItemStack> food = new ArrayList<ItemStack>((Collection<? extends ItemStack>)this.inventory.items);
        final Iterator<ItemStack> ite = food.iterator();
        int i = -1;
        while (ite.hasNext()) {
            final ItemStack is = ite.next();
            if (is.func_190926_b() || !(is.func_77973_b() instanceof ItemFood)) {
                ite.remove();
            }
            else {
                final int amount = ((ItemFood)is.func_77973_b()).getDamage(is);
                if (i != -1 && amount >= i) {
                    continue;
                }
                i = amount;
            }
        }
        for (final ItemStack is2 : food) {
            if (((ItemFood)is2.func_77973_b()).getDamage(is2) == i) {
                return NpcAPI.Instance().getIItemStack(is2);
            }
        }
        return null;
    }
    
    public IItemStack getHeldItem() {
        if (this.eating != null && !this.eating.isEmpty()) {
            return this.eating;
        }
        return this.npc.inventory.getRightHand();
    }
    
    public boolean isEating() {
        return this.eating != null && !this.eating.isEmpty();
    }
    
    public boolean hasInv() {
        return this.hasInv && (this.hasTalent(EnumCompanionTalent.INVENTORY) || this.hasTalent(EnumCompanionTalent.ARMOR) || this.hasTalent(EnumCompanionTalent.SWORD));
    }
    
    public void attackedEntity(final Entity entity) {
        final IItemStack weapon = this.npc.inventory.getRightHand();
        this.gainExp((weapon == null) ? 8 : 4);
        if (weapon == null) {
            return;
        }
        weapon.getMCItemStack().func_77972_a(1, (EntityLivingBase)this.npc);
        if (weapon.getMCItemStack().func_190916_E() <= 0) {
            this.npc.inventory.setRightHand(null);
        }
    }
    
    public void addTalentExp(final EnumCompanionTalent talent, int exp) {
        if (this.talents.containsKey(talent)) {
            exp += this.talents.get(talent);
        }
        this.talents.put(talent, exp);
    }
}

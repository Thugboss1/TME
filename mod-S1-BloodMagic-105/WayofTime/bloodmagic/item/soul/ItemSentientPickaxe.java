// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soul;

import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import java.util.UUID;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.IMob;
import net.minecraft.world.EnumDifficulty;
import java.util.ArrayList;
import java.util.function.Consumer;
import WayofTime.bloodmagic.client.mesh.CustomMeshDefinitionMultiWill;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Locale;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.iface.ISentientSwordEffectProvider;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.iface.ISentientTool;
import WayofTime.bloodmagic.iface.IMultiWillTool;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.soul.IDemonWillWeapon;
import net.minecraft.item.ItemPickaxe;

public class ItemSentientPickaxe extends ItemPickaxe implements IDemonWillWeapon, IMeshProvider, IMultiWillTool, ISentientTool
{
    public static int[] soulBracket;
    public static double[] defaultDamageAdded;
    public static double[] destructiveDamageAdded;
    public static double[] vengefulDamageAdded;
    public static double[] steadfastDamageAdded;
    public static double[] defaultDigSpeedAdded;
    public static double[] soulDrainPerSwing;
    public static double[] soulDrop;
    public static double[] staticDrop;
    public static double[] healthBonus;
    public static double[] vengefulAttackSpeed;
    public static double[] destructiveAttackSpeed;
    public static int[] absorptionTime;
    public static double maxAbsorptionHearts;
    public static int[] poisonTime;
    public static int[] poisonLevel;
    public static double[] movementSpeed;
    public final double baseAttackDamage = 3.0;
    public final double baseAttackSpeed = -2.8;
    
    public ItemSentientPickaxe() {
        super(RegistrarBloodMagicItems.SOUL_TOOL_MATERIAL);
        this.func_77656_e(this.func_77612_l() * 2);
        this.func_77655_b("bloodmagic.sentientPickaxe");
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final float value = super.func_150893_a(stack, state);
        if (value > 1.0f) {
            return (float)(value + this.getDigSpeedOfSword(stack));
        }
        return value;
    }
    
    public void recalculatePowers(final ItemStack stack, final World world, final EntityPlayer player) {
        final EnumDemonWillType type = PlayerDemonWillHandler.getLargestWillType(player);
        final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
        this.setCurrentType(stack, (soulsRemaining > 0.0) ? type : EnumDemonWillType.DEFAULT);
        final int level = this.getLevel(stack, soulsRemaining);
        final double drain = (level >= 0) ? ItemSentientPickaxe.soulDrainPerSwing[level] : 0.0;
        final double extraDamage = this.getExtraDamage(type, level);
        this.setDrainOfActivatedSword(stack, drain);
        this.setDamageOfActivatedSword(stack, 3.0 + extraDamage);
        this.setStaticDropOfActivatedSword(stack, (level >= 0) ? ItemSentientPickaxe.staticDrop[level] : 1.0);
        this.setDropOfActivatedSword(stack, (level >= 0) ? ItemSentientPickaxe.soulDrop[level] : 0.0);
        this.setAttackSpeedOfSword(stack, (level >= 0) ? this.getAttackSpeed(type, level) : -2.8);
        this.setHealthBonusOfSword(stack, (level >= 0) ? this.getHealthBonus(type, level) : 0.0);
        this.setSpeedOfSword(stack, (level >= 0) ? this.getMovementSpeed(type, level) : 0.0);
        this.setDigSpeedOfSword(stack, (level >= 0) ? this.getDigSpeed(type, level) : 0.0);
    }
    
    public double getExtraDamage(final EnumDemonWillType type, final int willBracket) {
        if (willBracket < 0) {
            return 0.0;
        }
        switch (type) {
            case CORROSIVE:
            case DEFAULT: {
                return ItemSentientPickaxe.defaultDamageAdded[willBracket];
            }
            case DESTRUCTIVE: {
                return ItemSentientPickaxe.destructiveDamageAdded[willBracket];
            }
            case VENGEFUL: {
                return ItemSentientPickaxe.vengefulDamageAdded[willBracket];
            }
            case STEADFAST: {
                return ItemSentientPickaxe.steadfastDamageAdded[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getAttackSpeed(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case VENGEFUL: {
                return ItemSentientPickaxe.vengefulAttackSpeed[willBracket];
            }
            case DESTRUCTIVE: {
                return ItemSentientPickaxe.destructiveAttackSpeed[willBracket];
            }
            default: {
                return -2.9;
            }
        }
    }
    
    public double getHealthBonus(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case STEADFAST: {
                return ItemSentientPickaxe.healthBonus[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getMovementSpeed(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case VENGEFUL: {
                return ItemSentientPickaxe.movementSpeed[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getDigSpeed(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            default: {
                return ItemSentientPickaxe.defaultDigSpeedAdded[willBracket];
            }
        }
    }
    
    public void applyEffectToEntity(final EnumDemonWillType type, final int willBracket, final EntityLivingBase target, final EntityPlayer attacker) {
        switch (type) {
            case CORROSIVE: {
                target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, ItemSentientPickaxe.poisonTime[willBracket], ItemSentientPickaxe.poisonLevel[willBracket]));
            }
            case DEFAULT: {}
            case STEADFAST: {
                if (!target.func_70089_S()) {
                    final float absorption = attacker.func_110139_bj();
                    attacker.func_70690_d(new PotionEffect(MobEffects.field_76444_x, ItemSentientPickaxe.absorptionTime[willBracket], 127));
                    attacker.func_110149_m((float)Math.min(absorption + target.func_110138_aP() * 0.05f, ItemSentientPickaxe.maxAbsorptionHearts));
                    break;
                }
                break;
            }
        }
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (super.func_77644_a(stack, target, attacker)) {
            if (attacker instanceof EntityPlayer) {
                final EntityPlayer attackerPlayer = (EntityPlayer)attacker;
                this.recalculatePowers(stack, attackerPlayer.func_130014_f_(), attackerPlayer);
                final EnumDemonWillType type = this.getCurrentType(stack);
                final double will = PlayerDemonWillHandler.getTotalDemonWill(type, attackerPlayer);
                final int willBracket = this.getLevel(stack, will);
                this.applyEffectToEntity(type, willBracket, target, attackerPlayer);
                final ItemStack offStack = attackerPlayer.func_184582_a(EntityEquipmentSlot.OFFHAND);
                if (offStack.func_77973_b() instanceof ISentientSwordEffectProvider) {
                    final ISentientSwordEffectProvider provider = (ISentientSwordEffectProvider)offStack.func_77973_b();
                    if (provider.providesEffectForWill(type)) {
                        provider.applyOnHitEffect(type, stack, offStack, attacker, target);
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    public EnumDemonWillType getCurrentType(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        if (!tag.func_74764_b("demonWillType")) {
            return EnumDemonWillType.DEFAULT;
        }
        return EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH));
    }
    
    public void setCurrentType(final ItemStack stack, final EnumDemonWillType type) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74778_a("demonWillType", type.toString());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        this.recalculatePowers(player.func_184586_b(hand), world, player);
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b();
    }
    
    private int getLevel(final ItemStack stack, final double soulsRemaining) {
        int lvl = -1;
        for (int i = 0; i < ItemSentientPickaxe.soulBracket.length; ++i) {
            if (soulsRemaining >= ItemSentientPickaxe.soulBracket[i]) {
                lvl = i;
            }
        }
        return lvl;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.sentientPickaxe.desc", new Object[0]))));
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentType." + this.getCurrentType(stack).func_176610_l().toLowerCase(), new Object[0]));
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        this.recalculatePowers(stack, player.func_130014_f_(), player);
        final double drain = this.getDrainOfActivatedSword(stack);
        if (drain > 0.0) {
            final EnumDemonWillType type = this.getCurrentType(stack);
            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
            if (drain > soulsRemaining) {
                return false;
            }
            PlayerDemonWillHandler.consumeDemonWill(type, player, drain);
        }
        return super.onLeftClickEntity(stack, player, entity);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionMultiWill("sentient_pickaxe");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            variants.accept("type=" + type.func_176610_l().toLowerCase());
        }
    }
    
    public List<ItemStack> getRandomDemonWillDrop(final EntityLivingBase killedEntity, final EntityLivingBase attackingEntity, final ItemStack stack, final int looting) {
        final List<ItemStack> soulList = new ArrayList<ItemStack>();
        if (killedEntity.func_130014_f_().func_175659_aa() != EnumDifficulty.PEACEFUL && !(killedEntity instanceof IMob)) {
            return soulList;
        }
        final double willModifier = (killedEntity instanceof EntitySlime) ? 0.67 : 1.0;
        final IDemonWill soul = (IDemonWill)RegistrarBloodMagicItems.MONSTER_SOUL;
        final EnumDemonWillType type = this.getCurrentType(stack);
        for (int i = 0; i <= looting; ++i) {
            if (i == 0 || attackingEntity.func_130014_f_().field_73012_v.nextDouble() < 0.4) {
                final ItemStack soulStack = soul.createWill(type.ordinal(), willModifier * (this.getDropOfActivatedSword(stack) * attackingEntity.func_130014_f_().field_73012_v.nextDouble() + this.getStaticDropOfActivatedSword(stack)) * killedEntity.func_110138_aP() / 20.0);
                soulList.add(soulStack);
            }
        }
        return soulList;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemSentientPickaxe.field_111210_e, "Weapon modifier", this.getDamageOfActivatedSword(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSentientPickaxe.field_185050_h, "Weapon modifier", this.getAttackSpeedOfSword(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 31818145L), "Weapon modifier", this.getHealthBonusOfSword(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(new UUID(0L, 4218052L), "Weapon modifier", this.getSpeedOfSword(stack), 2));
        }
        return multimap;
    }
    
    public double getDamageOfActivatedSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordDamage");
    }
    
    public void setDamageOfActivatedSword(final ItemStack stack, final double damage) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordDamage", damage);
    }
    
    public double getDrainOfActivatedSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordActiveDrain");
    }
    
    public void setDrainOfActivatedSword(final ItemStack stack, final double drain) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordActiveDrain", drain);
    }
    
    public double getStaticDropOfActivatedSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordStaticDrop");
    }
    
    public void setStaticDropOfActivatedSword(final ItemStack stack, final double drop) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordStaticDrop", drop);
    }
    
    public double getDropOfActivatedSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordDrop");
    }
    
    public void setDropOfActivatedSword(final ItemStack stack, final double drop) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordDrop", drop);
    }
    
    public double getHealthBonusOfSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordHealth");
    }
    
    public void setHealthBonusOfSword(final ItemStack stack, final double hp) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordHealth", hp);
    }
    
    public double getAttackSpeedOfSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordAttackSpeed");
    }
    
    public void setAttackSpeedOfSword(final ItemStack stack, final double speed) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordAttackSpeed", speed);
    }
    
    public double getSpeedOfSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordSpeed");
    }
    
    public void setSpeedOfSword(final ItemStack stack, final double speed) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordSpeed", speed);
    }
    
    public double getDigSpeedOfSword(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordDigSpeed");
    }
    
    public void setDigSpeedOfSword(final ItemStack stack, final double speed) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordDigSpeed", speed);
    }
    
    public boolean spawnSentientEntityOnDrop(final ItemStack droppedStack, final EntityPlayer player) {
        final World world = player.func_130014_f_();
        if (world.field_72995_K) {
            return false;
        }
        this.recalculatePowers(droppedStack, world, player);
        final EnumDemonWillType type = this.getCurrentType(droppedStack);
        final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
        if (soulsRemaining < 1024.0) {
            return false;
        }
        PlayerDemonWillHandler.consumeDemonWill(type, player, 100.0);
        final EntitySentientSpecter specterEntity = new EntitySentientSpecter(world);
        specterEntity.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
        world.func_72838_d((Entity)specterEntity);
        specterEntity.func_184201_a(EntityEquipmentSlot.MAINHAND, droppedStack.func_77946_l());
        specterEntity.setType(this.getCurrentType(droppedStack));
        specterEntity.setOwner(player);
        specterEntity.setTamed(true);
        return true;
    }
    
    static {
        ItemSentientPickaxe.soulBracket = new int[] { 16, 60, 200, 400, 1000 };
        ItemSentientPickaxe.defaultDamageAdded = new double[] { 1.0, 2.0, 3.0, 3.5, 4.0 };
        ItemSentientPickaxe.destructiveDamageAdded = new double[] { 2.0, 3.0, 4.0, 5.0, 6.0 };
        ItemSentientPickaxe.vengefulDamageAdded = new double[] { 0.0, 0.5, 1.0, 1.5, 2.0 };
        ItemSentientPickaxe.steadfastDamageAdded = new double[] { 0.0, 0.5, 1.0, 1.5, 2.0 };
        ItemSentientPickaxe.defaultDigSpeedAdded = new double[] { 1.0, 1.5, 2.0, 3.0, 4.0 };
        ItemSentientPickaxe.soulDrainPerSwing = new double[] { 0.05, 0.1, 0.2, 0.4, 0.75 };
        ItemSentientPickaxe.soulDrop = new double[] { 2.0, 4.0, 7.0, 10.0, 13.0 };
        ItemSentientPickaxe.staticDrop = new double[] { 1.0, 1.0, 2.0, 3.0, 3.0 };
        ItemSentientPickaxe.healthBonus = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0 };
        ItemSentientPickaxe.vengefulAttackSpeed = new double[] { -3.0, -2.8, -2.7, -2.6, -2.5 };
        ItemSentientPickaxe.destructiveAttackSpeed = new double[] { -3.1, -3.1, -3.2, -3.3, -3.3 };
        ItemSentientPickaxe.absorptionTime = new int[] { 200, 300, 400, 500, 600 };
        ItemSentientPickaxe.maxAbsorptionHearts = 10.0;
        ItemSentientPickaxe.poisonTime = new int[] { 25, 50, 60, 80, 100 };
        ItemSentientPickaxe.poisonLevel = new int[] { 0, 0, 0, 1, 1 };
        ItemSentientPickaxe.movementSpeed = new double[] { 0.05, 0.1, 0.15, 0.2, 0.25 };
    }
}

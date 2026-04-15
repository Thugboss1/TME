// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.tconstruct;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import java.util.Locale;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.IMob;
import net.minecraft.world.EnumDifficulty;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraftforge.event.entity.player.PlayerEvent;
import WayofTime.bloodmagic.iface.ISentientSwordEffectProvider;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;

public class ModifierSentience extends ModifierTrait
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
    public static int[] absorptionTime;
    public static double maxAbsorptionHearts;
    public static int[] poisonTime;
    public static int[] poisonLevel;
    
    public ModifierSentience() {
        super("sentience", 7075582, 2, 1);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    private int getLevel(final ItemStack tool) {
        return ModifierNBT.readInteger(TinkerUtil.getModifierTag(tool, this.getModifierIdentifier())).level;
    }
    
    public void onUpdate(final ItemStack tool, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final EnumDemonWillType type = PlayerDemonWillHandler.getLargestWillType(player);
            final double will = PlayerDemonWillHandler.getTotalDemonWill(type, player);
            this.setCurrentType(tool, (will > 0.0) ? type : EnumDemonWillType.DEFAULT);
            final int willBracket = this.getWillLevel(will);
            final double drain = (willBracket >= 0) ? ModifierSentience.soulDrainPerSwing[willBracket] : 0.0;
            if (this.getLevel(tool) > 1) {
                final ToolNBT toolData = TagUtil.getOriginalToolStats(tool.func_77978_p());
                float attack = toolData.attack;
                final NBTTagCompound tag = TagUtil.getToolTag(tool.func_77978_p());
                attack += (float)this.getExtraDamage(type, willBracket);
                tag.func_74776_a("Attack", attack);
            }
            this.setDrainOfActivatedSword(tool, drain);
            this.setStaticDropOfActivatedSword(tool, (willBracket >= 0) ? ModifierSentience.staticDrop[willBracket] : 1.0);
            this.setDropOfActivatedSword(tool, (willBracket >= 0) ? ModifierSentience.soulDrop[willBracket] : 0.0);
        }
    }
    
    public void onHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, final boolean isCritical) {
        if (this.getLevel(tool) > 1 && player instanceof EntityPlayer) {
            final EntityPlayer attackerPlayer = (EntityPlayer)player;
            final EnumDemonWillType type = this.getCurrentType(tool);
            final double will = PlayerDemonWillHandler.getTotalDemonWill(type, attackerPlayer);
            final int willBracket = this.getWillLevel(will);
            this.applyEffectToEntity(type, willBracket, target, (EntityLivingBase)attackerPlayer);
            final ItemStack offStack = attackerPlayer.func_184582_a(EntityEquipmentSlot.OFFHAND);
            if (offStack.func_77973_b() instanceof ISentientSwordEffectProvider) {
                final ISentientSwordEffectProvider provider = (ISentientSwordEffectProvider)offStack.func_77973_b();
                if (provider.providesEffectForWill(type)) {
                    provider.applyOnHitEffect(type, tool, offStack, target, target);
                }
            }
        }
    }
    
    public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
        if (this.getLevel(tool) > 1 && player instanceof EntityPlayer) {
            final EntityPlayer actualPlayer = (EntityPlayer)player;
            final double drain = this.getDrainOfActivatedSword(tool);
            if (drain > 0.0) {
                final EnumDemonWillType type = this.getCurrentType(tool);
                final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, actualPlayer);
                if (drain <= soulsRemaining) {
                    PlayerDemonWillHandler.consumeDemonWill(type, actualPlayer, drain);
                }
            }
        }
    }
    
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        if (this.getLevel(tool) > 1) {
            float speed = ToolHelper.getActualMiningSpeed(tool);
            final EnumDemonWillType type = this.getCurrentType(tool);
            final double will = PlayerDemonWillHandler.getTotalDemonWill(type, event.getEntityPlayer());
            final int willBracket = this.getWillLevel(will);
            speed += (float)ModifierSentience.defaultDigSpeedAdded[willBracket];
            event.setNewSpeed(speed);
        }
    }
    
    private int getWillLevel(final double soulsRemaining) {
        int lvl = 0;
        for (int i = 0; i < ModifierSentience.soulBracket.length; ++i) {
            if (soulsRemaining >= ModifierSentience.soulBracket[i]) {
                lvl = i;
            }
        }
        return lvl;
    }
    
    public double getExtraDamage(final EnumDemonWillType type, final int willBracket) {
        if (willBracket < 0) {
            return 0.0;
        }
        switch (type) {
            case CORROSIVE:
            case DEFAULT: {
                return ModifierSentience.defaultDamageAdded[willBracket];
            }
            case DESTRUCTIVE: {
                return ModifierSentience.destructiveDamageAdded[willBracket];
            }
            case VENGEFUL: {
                return ModifierSentience.vengefulDamageAdded[willBracket];
            }
            case STEADFAST: {
                return ModifierSentience.steadfastDamageAdded[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public void applyEffectToEntity(final EnumDemonWillType type, final int willBracket, final EntityLivingBase target, final EntityLivingBase attacker) {
        switch (type) {
            case CORROSIVE: {
                target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, ModifierSentience.poisonTime[willBracket], ModifierSentience.poisonLevel[willBracket]));
            }
            case DEFAULT: {}
            case STEADFAST: {
                if (!target.func_70089_S()) {
                    final float absorption = attacker.func_110139_bj();
                    attacker.func_70690_d(new PotionEffect(MobEffects.field_76444_x, ModifierSentience.absorptionTime[willBracket], 127));
                    attacker.func_110149_m((float)Math.min(absorption + target.func_110138_aP() * 0.05f, ModifierSentience.maxAbsorptionHearts));
                    break;
                }
                break;
            }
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
    
    @SubscribeEvent
    public void onLivingDrops(final LivingDropsEvent event) {
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        final DamageSource source = event.getSource();
        final Entity entity = source.func_76346_g();
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final ItemStack heldStack = player.func_184614_ca();
            if (TinkerUtil.getModifiers(heldStack).contains((Object)TConstructPlugin.MODIFIER_SENTIENCE) && !player.func_130014_f_().field_72995_K) {
                final List<ItemStack> droppedSouls = this.getRandomDemonWillDrop(attackedEntity, (EntityLivingBase)player, heldStack, event.getLootingLevel());
                if (!droppedSouls.isEmpty()) {
                    for (final ItemStack willStack : droppedSouls) {
                        final ItemStack remainder = PlayerDemonWillHandler.addDemonWill(player, willStack);
                        if (!remainder.func_190926_b()) {
                            final EnumDemonWillType pickupType = ((IDemonWill)remainder.func_77973_b()).getType(remainder);
                            if (((IDemonWill)remainder.func_77973_b()).getWill(pickupType, remainder) < 1.0E-4) {
                                continue;
                            }
                            event.getDrops().add(new EntityItem(attackedEntity.func_130014_f_(), attackedEntity.field_70165_t, attackedEntity.field_70163_u, attackedEntity.field_70161_v, remainder));
                        }
                    }
                    player.field_71069_bz.func_75142_b();
                }
            }
        }
    }
    
    static {
        ModifierSentience.soulBracket = new int[] { 16, 60, 200, 400, 1000, 2000, 4000 };
        ModifierSentience.defaultDamageAdded = new double[] { 1.0, 1.5, 2.0, 2.5, 3.0, 3.5, 4.0 };
        ModifierSentience.destructiveDamageAdded = new double[] { 1.5, 2.25, 3.0, 3.75, 4.5, 5.25, 6.0 };
        ModifierSentience.vengefulDamageAdded = new double[] { 0.0, 0.5, 1.0, 1.5, 2.0, 2.5, 3.0 };
        ModifierSentience.steadfastDamageAdded = new double[] { 0.0, 0.5, 1.0, 1.5, 2.0, 2.5, 3.0 };
        ModifierSentience.defaultDigSpeedAdded = new double[] { 1.0, 1.5, 2.0, 2.5, 3.0, 3.5, 4.0 };
        ModifierSentience.soulDrainPerSwing = new double[] { 0.05, 0.1, 0.2, 0.4, 0.75, 1.0, 1.25 };
        ModifierSentience.soulDrop = new double[] { 2.0, 4.0, 7.0, 10.0, 13.0, 15.0, 18.0 };
        ModifierSentience.staticDrop = new double[] { 1.0, 1.0, 2.0, 3.0, 3.0, 4.0, 4.0 };
        ModifierSentience.absorptionTime = new int[] { 200, 300, 400, 500, 600, 700, 800 };
        ModifierSentience.maxAbsorptionHearts = 10.0;
        ModifierSentience.poisonTime = new int[] { 25, 50, 60, 80, 100, 120, 150 };
        ModifierSentience.poisonLevel = new int[] { 0, 0, 0, 1, 1, 1, 1 };
    }
}

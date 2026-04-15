// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.expand;

import crafttweaker.api.potions.IPotion;
import stanhebben.zenscript.annotations.ZenSetter;
import net.minecraft.util.EnumHand;
import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.IEntityLivingBase")
@ZenRegister
public class ExpandEntityLivingBase
{
    @ZenMethod
    @ZenGetter
    public static boolean isElytraFlying(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184613_cA();
    }
    
    @ZenMethod
    @ZenGetter("activeItemStack")
    public static IItemStack getActiveItemStack(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getIItemStack(CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184607_cu());
    }
    
    @ZenMethod
    @ZenGetter
    public static boolean isActiveItemStackBlocking(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184585_cz();
    }
    
    @ZenMethod
    @ZenGetter("activeHand")
    public static IEntityEquipmentSlot getActiveHand(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getIEntityEquipmentSlot(CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184600_cs());
    }
    
    @ZenSetter("activeHand")
    @ZenMethod
    public static void setActiveHand(final IEntityLivingBase entityLivingBase, final IEntityEquipmentSlot hand) {
        final EnumHand enumHand = CraftTweakerMC.getHand(hand);
        if (enumHand != null) {
            CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184598_c(enumHand);
        }
    }
    
    @ZenMethod
    @ZenGetter("isHandActive")
    public static boolean isHandActive(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184587_cr();
    }
    
    @ZenMethod
    public static void resetActiveHand(final IEntityLivingBase entityLivingBase) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184602_cy();
    }
    
    @ZenMethod
    public static void stopActiveHand(final IEntityLivingBase entityLivingBase) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184597_cx();
    }
    
    @ZenMethod
    @ZenGetter
    public static boolean isSwingInProgress(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_82175_bq;
    }
    
    @ZenMethod
    @ZenGetter("swingProgress")
    public static int getSwingProgress(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_110158_av;
    }
    
    @ZenMethod
    @ZenSetter("swingProgress")
    public static void setSwingProgress(final IEntityLivingBase entityLivingBase, final int swingProgress) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_110158_av = swingProgress;
    }
    
    @ZenMethod
    public static boolean attemptTeleport(final IEntityLivingBase entityLivingBase, final double x, final double y, final double z) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184595_k(x, y, z);
    }
    
    @ZenGetter("creatureAttribute")
    @ZenMethod
    public static String getCreatureAttribute(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_70668_bt().name();
    }
    
    @ZenMethod
    public static void removePotionEffect(final IEntityLivingBase entityLivingBase, final IPotion potion) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).func_184589_d(CraftTweakerMC.getPotion(potion));
    }
    
    @ZenGetter("moveForward")
    @ZenMethod
    public static float getMoveForward(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_191988_bg;
    }
    
    @ZenSetter("moveForward")
    @ZenMethod
    public static void setMoveForward(final IEntityLivingBase entityLivingBase, final float moveForward) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_191988_bg = moveForward;
    }
    
    @ZenGetter("moveStrafing")
    @ZenMethod
    public static float getMoveStrafing(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_70702_br;
    }
    
    @ZenSetter("moveStrafing")
    @ZenMethod
    public static void setMoveStrafing(final IEntityLivingBase entityLivingBase, final float moveStrafing) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_70702_br = moveStrafing;
    }
    
    @ZenGetter("moveVertical")
    @ZenMethod
    public static float getMoveVertical(final IEntityLivingBase entityLivingBase) {
        return CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_70701_bs;
    }
    
    @ZenSetter("moveVertical")
    @ZenMethod
    public static void setMoveVertical(final IEntityLivingBase entityLivingBase, final float moveVertical) {
        CraftTweakerMC.getEntityLivingBase(entityLivingBase).field_70701_bs = moveVertical;
    }
}

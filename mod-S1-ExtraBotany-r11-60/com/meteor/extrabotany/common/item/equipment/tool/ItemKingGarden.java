// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumAction;
import java.util.Random;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.math.MathHelper;
import com.meteor.extrabotany.common.entity.EntityFlowerWeapon;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaUsingItem;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemKingGarden extends ItemMod implements IManaUsingItem
{
    private static final String TAG_WEAPONS_SPAWNED = "weaponsSpawned";
    private static final String TAG_CHARGING = "charging";
    private static final String TAG_TYPE = "type";
    public static final int WEAPON_TYPES = 17;
    public static String[] typename;
    
    public ItemKingGarden() {
        super("kinggarden");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String i = I18n.func_135052_a("extrabotany.kinggarden", new Object[0]);
        final String ci = i + getType(par1ItemStack).length;
        stacks.add(ci);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        final ItemStack stack = player.func_184586_b(hand);
        setCharging(stack, true);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase living, final int time) {
        final int spawned = getWeaponsSpawned(stack);
        if (spawned == getType(stack).length) {
            setCharging(stack, false);
            setWeaponsSpawned(stack, 0);
        }
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        final int spawned = getWeaponsSpawned(stack);
        if (count != this.func_77626_a(stack) && spawned < getType(stack).length && !living.field_70170_p.field_72995_K && (!(living instanceof EntityPlayer) || ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)living, 100, true))) {
            Vector3 look = new Vector3(living.func_70040_Z()).multiply(1.0, 0.0, 1.0);
            final double playerRot = Math.toRadians(living.field_70177_z + 90.0f);
            if (look.x == 0.0 && look.z == 0.0) {
                look = new Vector3(Math.cos(playerRot), 0.0, Math.sin(playerRot));
            }
            look = look.normalize().multiply(-2.0);
            final int div = spawned / 5;
            final int mod = spawned % 5;
            final Vector3 pl = look.add(Vector3.fromEntityCenter((Entity)living)).add(0.0, 1.6, div * 0.1);
            final Random rand = living.field_70170_p.field_73012_v;
            final Vector3 axis = look.normalize().crossProduct(new Vector3(-1.0, 0.0, -1.0)).normalize();
            final double rot = mod * 3.141592653589793 / 4.0 - 1.5707963267948966;
            Vector3 axis2 = axis.multiply(div * 3.5 + 5.0).rotate(rot, look);
            if (axis2.y < 0.0) {
                axis2 = axis2.multiply(1.0, -1.0, 1.0);
            }
            final Vector3 end = pl.add(axis2);
            final EntityFlowerWeapon weapon = new EntityFlowerWeapon(living.field_70170_p, living);
            weapon.field_70165_t = end.x;
            weapon.field_70163_u = end.y;
            weapon.field_70161_v = end.z;
            weapon.field_70177_z = living.field_70177_z;
            weapon.setVariety(getType(stack)[spawned]);
            weapon.setDelay(spawned);
            weapon.setRotation(MathHelper.func_76142_g(-living.field_70177_z + 180.0f));
            living.field_70170_p.func_72838_d((Entity)weapon);
            weapon.func_184185_a(ModSounds.babylonSpawn, 1.0f, 1.0f + living.field_70170_p.field_73012_v.nextFloat() * 3.0f);
            if (weapon.getVariety() == 12) {
                weapon.func_184185_a(com.meteor.extrabotany.common.core.handler.ModSounds.annoyingflower, 1.0f, 1.0f);
                if (living instanceof EntityPlayer) {
                    ExtraBotanyAPI.unlockAdvancement((EntityPlayer)living, "annoyingdogSummon");
                }
            }
            setWeaponsSpawned(stack, spawned + 1);
        }
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    public static boolean isCharging(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "charging", false);
    }
    
    public static int getWeaponsSpawned(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "weaponsSpawned", 0);
    }
    
    public static int[] getType(final ItemStack stack) {
        return ItemNBTHelper.getIntArray(stack, "type");
    }
    
    public static void setCharging(final ItemStack stack, final boolean charging) {
        ItemNBTHelper.setBoolean(stack, "charging", charging);
    }
    
    public static void setWeaponsSpawned(final ItemStack stack, final int count) {
        ItemNBTHelper.setInt(stack, "weaponsSpawned", count);
    }
    
    public static void setType(final ItemStack stack, final int[] type) {
        ItemNBTHelper.setIntArray(stack, "type", type);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    static {
        ItemKingGarden.typename = new String[] { "bloodyenchantress", "sunbless", "moonbless", "stardustlotus", "stonesia", "entropinnyum", "dreadthorn", "medumone", "thermalily", "tigerseye", "bellethorn", "heiseiDream", "annoyingflower", "manalinkium", "omniviolet", "bellflower", "tinkle" };
    }
}

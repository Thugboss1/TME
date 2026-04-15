// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import java.util.List;

public final class MorphicArmorHelper
{
    private static final List<ItemStack> EMPTY_ARMOR;
    public static final String MORPHIC_ARMOR_KEY = "ta_morphic_armor";
    
    private MorphicArmorHelper() {
    }
    
    public static List<ItemStack> getArmorInventory(final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            return (List<ItemStack>)((EntityPlayer)entity).field_71071_by.field_70460_b;
        }
        if (entity instanceof EntityLiving) {
            return (List<ItemStack>)((EntityLiving)entity).field_184657_bw;
        }
        return MorphicArmorHelper.EMPTY_ARMOR;
    }
    
    public static boolean hasMorphicArmor(final ItemStack stack) {
        return stack.func_179543_a("ta_morphic_armor") != null;
    }
    
    public static ItemStack getMorphicArmor(final ItemStack stack) {
        final NBTTagCompound item = stack.func_179543_a("ta_morphic_armor");
        return (item != null) ? new ItemStack(item) : ItemStack.field_190927_a;
    }
    
    public static void setMorphicArmor(final ItemStack stack, final ItemStack display) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (display.func_190926_b()) {
            stack.func_77978_p().func_82580_o("ta_morphic_armor");
        }
        else {
            stack.func_77978_p().func_74782_a("ta_morphic_armor", (NBTBase)display.serializeNBT());
        }
    }
    
    static {
        EMPTY_ARMOR = (List)ImmutableList.of((Object)ItemStack.field_190927_a, (Object)ItemStack.field_190927_a, (Object)ItemStack.field_190927_a, (Object)ItemStack.field_190927_a);
    }
}

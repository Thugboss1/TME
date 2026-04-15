// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class InfusedPotatoArmor extends ItemArmor
{
    private static ItemArmor.ArmorMaterial potatoMaterial;
    
    public InfusedPotatoArmor(final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(InfusedPotatoArmor.potatoMaterial, renderIndexIn, equipmentSlotIn);
        this.func_77656_e(-1);
    }
    
    public InfusedPotatoArmor(final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
        this.func_77656_e(-1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (ArmorStats.INFUSED_POTATO_RIGHT_CLICK) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)this.transformItem(player, hand, false));
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)player.func_184586_b(hand));
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (ArmorStats.INFUSED_POTATO_RIGHT_CLICK) {
            this.transformItem(player, hand, true);
            return EnumActionResult.FAIL;
        }
        return EnumActionResult.PASS;
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        if (ArmorStats.INFUSED_POTATO_SMACK) {
            this.transformItem(player, stack, true);
        }
        return false;
    }
    
    public boolean onDroppedByPlayer(final ItemStack stack, final EntityPlayer player) {
        if (ArmorStats.INFUSED_POTATO_DROP) {
            this.transformItem(player, stack, true);
            return false;
        }
        return true;
    }
    
    private ItemStack transformItem(final EntityPlayer player, final EnumHand hand, final boolean replace) {
        final ItemStack itemStack = player.func_184586_b(hand);
        return this.transformItem(player, itemStack, replace);
    }
    
    private ItemStack transformItem(final EntityPlayer player, final ItemStack stack, final boolean replace) {
        final ItemArmor item = (ItemArmor)stack.func_77973_b();
        final EntityEquipmentSlot slot = item.field_77881_a;
        PotatoArmor armor;
        if (slot.equals((Object)EntityEquipmentSlot.HEAD)) {
            armor = DAFeatures.potatoHelm;
        }
        else if (slot.equals((Object)EntityEquipmentSlot.CHEST)) {
            armor = DAFeatures.potatoChest;
        }
        else if (slot.equals((Object)EntityEquipmentSlot.LEGS)) {
            armor = DAFeatures.potatoLegs;
        }
        else {
            if (!slot.equals((Object)EntityEquipmentSlot.FEET)) {
                throw new Error("Something's wrong with the G-Diffuser!  This doesn't look like a valid Potato Armor...");
            }
            armor = DAFeatures.potatoBoots;
        }
        final ItemStack armorItem = new ItemStack((Item)armor);
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74776_a("Energy", (float)ArmorStats.POTATO_BASE_CAPACITY);
        armorItem.func_77982_d(nbt);
        player.field_71071_by.func_184437_d(stack);
        if (replace) {
            player.func_191521_c(armorItem);
            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.infusedTransformation.smack", new Object[0]), true);
        }
        else {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.infusedTransformation.normal", new Object[0]), true);
        }
        return armorItem;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("item.draconicadditions:infused_potato.lore", new Object[0]));
        tooltip.add(I18n.func_135052_a("item.draconicadditions:infused_potato.lore2", new Object[0]));
    }
    
    static {
        InfusedPotatoArmor.potatoMaterial = EnumHelper.addArmorMaterial("infusedPotatoArmor", "draconicadditions:infused_potato_armor", -1, new int[] { 1, 1, 2, 1 }, 0, SoundEvents.field_187728_s, 0.0f);
    }
}

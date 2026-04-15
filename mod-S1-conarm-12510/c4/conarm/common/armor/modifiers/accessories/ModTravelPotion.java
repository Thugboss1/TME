// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.nbt.NBTTagCompound;
import c4.conarm.ConstructsArmory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.models.accessories.ModelBelt;
import c4.conarm.lib.modifiers.IAccessoryRender;
import c4.conarm.lib.modifiers.AccessoryModifier;

public class ModTravelPotion extends AccessoryModifier implements IAccessoryRender
{
    private static final String TAG_POTION = "potions";
    @SideOnly(Side.CLIENT)
    private static ModelBelt model;
    private static ResourceLocation texture;
    
    public ModTravelPotion() {
        super("potion_belt");
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        player.openGui((Object)ConstructsArmory.instance, 1, player.field_70170_p, 0, 0, 0);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final NBTTagCompound oldBelt = modifierTag.func_74775_l("potions");
        if (oldBelt.func_82582_d()) {
            modifierTag.func_74782_a("potions", (NBTBase)new ItemStackHandler(7).serializeNBT());
        }
        else {
            modifierTag.func_74782_a("potions", (NBTBase)oldBelt);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onAccessoryRender(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (ModTravelPotion.model == null) {
            ModTravelPotion.model = new ModelBelt();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ModTravelPotion.texture);
        ModTravelPotion.model.func_78088_a((Entity)entityLivingBaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.LEGS && super.canApplyCustom(stack);
    }
    
    static {
        ModTravelPotion.texture = ConstructUtils.getResource("textures/models/accessories/travel_belt.png");
    }
    
    public static class PotionsData extends ModifierNBT
    {
        public ItemStackHandler potions;
        
        public PotionsData() {
            this.potions = new ItemStackHandler(7);
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.potions.deserializeNBT(tag.func_74775_l("potions"));
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74782_a("potions", (NBTBase)this.potions.serializeNBT());
        }
    }
}

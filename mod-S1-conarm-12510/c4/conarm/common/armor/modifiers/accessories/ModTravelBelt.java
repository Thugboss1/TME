// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.models.accessories.ModelBelt;
import c4.conarm.lib.modifiers.IAccessoryRender;
import c4.conarm.lib.modifiers.AccessoryModifier;

public class ModTravelBelt extends AccessoryModifier implements IAccessoryRender
{
    private static final String TAG_HOTBAR = "hotbar";
    @SideOnly(Side.CLIENT)
    private static ModelBelt model;
    private static ResourceLocation texture;
    
    public ModTravelBelt() {
        super("travel_belt");
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        this.swapHotbars(armor, player);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final NBTTagCompound oldBelt = modifierTag.func_74775_l("hotbar");
        if (oldBelt.func_82582_d()) {
            modifierTag.func_74782_a("hotbar", (NBTBase)new ItemStackHandler(9).serializeNBT());
        }
        else {
            modifierTag.func_74782_a("hotbar", (NBTBase)oldBelt);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onAccessoryRender(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (ModTravelBelt.model == null) {
            ModTravelBelt.model = new ModelBelt();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ModTravelBelt.texture);
        ModTravelBelt.model.func_78088_a((Entity)entityLivingBaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    private void swapHotbars(final ItemStack stack, final EntityPlayer player) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        final HotbarData data = (HotbarData)modtag.getTagData((Class)HotbarData.class);
        final ItemStackHandler belt = data.hotbar;
        for (int i = 0; i < belt.getSlots(); ++i) {
            final ItemStack heldStack = player.field_71071_by.func_70301_a(i).func_77946_l();
            final ItemStack beltStack = belt.getStackInSlot(i).func_77946_l();
            player.field_71071_by.func_70299_a(i, beltStack);
            belt.setStackInSlot(i, heldStack);
        }
        modtag.save();
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.LEGS && super.canApplyCustom(stack);
    }
    
    static {
        ModTravelBelt.texture = ConstructUtils.getResource("textures/models/accessories/travel_belt.png");
    }
    
    public static class HotbarData extends ModifierNBT
    {
        ItemStackHandler hotbar;
        
        public HotbarData() {
            this.hotbar = new ItemStackHandler(9);
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.hotbar.deserializeNBT((NBTTagCompound)tag.func_74781_a("hotbar"));
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74782_a("hotbar", (NBTBase)this.hotbar.serializeNBT());
        }
    }
}

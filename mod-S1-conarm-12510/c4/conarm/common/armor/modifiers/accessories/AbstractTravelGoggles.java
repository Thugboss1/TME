// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.models.accessories.ModelGoggles;
import c4.conarm.lib.modifiers.IToggleable;
import c4.conarm.lib.modifiers.IAccessoryRender;
import c4.conarm.lib.modifiers.AccessoryModifier;

public abstract class AbstractTravelGoggles extends AccessoryModifier implements IAccessoryRender, IToggleable
{
    private static final String TAG_GOGGLES = "goggles";
    @SideOnly(Side.CLIENT)
    private static ModelGoggles model;
    private static ResourceLocation texture;
    public VisionType visionType;
    
    public AbstractTravelGoggles(final VisionType vision) {
        super(vision.identifier);
        this.visionType = vision;
    }
    
    public VisionType getVisionType() {
        return this.visionType;
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        this.toggleGoggles(armor);
    }
    
    private void toggleGoggles(final ItemStack stack) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        final GogglesData data = (GogglesData)modtag.getTagData((Class)GogglesData.class);
        data.goggles = !data.goggles;
        modtag.save();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onAccessoryRender(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (AbstractTravelGoggles.model == null) {
            AbstractTravelGoggles.model = new ModelGoggles();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(AbstractTravelGoggles.texture);
        AbstractTravelGoggles.model.func_78088_a((Entity)entityLivingBaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    @Override
    public boolean getToggleStatus(final ItemStack stack) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        final GogglesData data = (GogglesData)modtag.getTagData((Class)GogglesData.class);
        return data.goggles;
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.HEAD && super.canApplyCustom(stack);
    }
    
    static {
        AbstractTravelGoggles.texture = ConstructUtils.getResource("textures/models/accessories/travel_goggles.png");
    }
    
    public static class GogglesData extends ModifierNBT
    {
        public boolean goggles;
        
        public GogglesData() {
            this.goggles = false;
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.goggles = tag.func_74767_n("goggles");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74757_a("goggles", this.goggles);
        }
    }
    
    enum VisionType
    {
        ZOOM("travel_goggles"), 
        NIGHT_VISION("night_vision"), 
        SOUL("soul_sight");
        
        String identifier;
        
        private VisionType(final String identifier) {
            this.identifier = identifier;
        }
    }
}

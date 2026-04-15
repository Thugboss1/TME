// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.models.accessories.ModelCloak;
import c4.conarm.lib.modifiers.IAccessoryRender;

public class ModTravelSlowFall extends AbstractToggleAccessoryModifier implements IAccessoryRender
{
    @SideOnly(Side.CLIENT)
    private static ModelCloak model;
    private static ResourceLocation texture;
    
    public ModTravelSlowFall() {
        super("travel_slowfall", true);
    }
    
    @Override
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (this.getToggleData(armor).toggle && player.field_70181_x < 0.0) {
            player.field_70181_x /= 1.5;
            player.field_70143_R = 0.0f;
        }
        super.onArmorTick(armor, world, player);
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.CHEST && super.canApplyCustom(stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onAccessoryRender(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (ModTravelSlowFall.model == null) {
            ModTravelSlowFall.model = new ModelCloak();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ModTravelSlowFall.texture);
        ModTravelSlowFall.model.func_78088_a((Entity)entityLivingBaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    static {
        ModTravelSlowFall.texture = ConstructUtils.getResource("textures/models/accessories/travel_cloak.png");
    }
}

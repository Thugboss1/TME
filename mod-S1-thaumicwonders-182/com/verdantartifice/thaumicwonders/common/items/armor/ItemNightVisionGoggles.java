// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.armor;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.lib.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.inventory.EntityEquipmentSlot;
import thaumcraft.api.ThaumcraftMaterials;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.items.IRechargable;
import baubles.api.render.IRenderBauble;
import baubles.api.IBauble;
import net.minecraft.item.ItemArmor;

public class ItemNightVisionGoggles extends ItemArmor implements IBauble, IRenderBauble, IRechargable
{
    protected static final ResourceLocation BAUBLE_TEXTURE;
    protected static final int VIS_CAPACITY = 100;
    protected static final int ENERGY_PER_VIS = 360;
    
    public ItemNightVisionGoggles() {
        super(ThaumcraftMaterials.ARMORMAT_SPECIAL, 4, EntityEquipmentSlot.HEAD);
        this.setRegistryName("thaumicwonders", "night_vision_goggles");
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
        this.func_77656_e(350);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "thaumicwonders:textures/entities/armor/night_vision_goggles.png";
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return repair.func_77969_a(new ItemStack(ItemsTC.ingots, 1, 2)) || super.func_82789_a(toRepair, repair);
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        if (type == IRenderBauble.RenderType.HEAD) {
            final boolean wearingHelm = player.func_184582_a(EntityEquipmentSlot.HEAD) != null;
            Minecraft.func_71410_x().field_71446_o.func_110577_a(ItemNightVisionGoggles.BAUBLE_TEXTURE);
            IRenderBauble.Helper.translateToHeadLevel(player);
            IRenderBauble.Helper.translateToFace();
            IRenderBauble.Helper.defaultTransforms();
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-0.5, -0.5, wearingHelm ? 0.12 : 0.0);
            UtilsFX.renderTextureIn3D(0.0f, 0.0f, 1.0f, 1.0f, 16, 26, 0.1f);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.HEAD;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        this.doTick(stack, player);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        this.doTick(itemStack, (EntityLivingBase)player);
    }
    
    protected void doTick(final ItemStack stack, final EntityLivingBase player) {
        this.consumeEnergy(stack, player);
        if (this.hasEnergy(stack)) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 300, 0, true, false));
        }
    }
    
    protected void consumeEnergy(final ItemStack stack, final EntityLivingBase player) {
        int energy = this.getEnergy(stack);
        if (energy > 0) {
            --energy;
        }
        else if (RechargeHelper.consumeCharge(stack, player, 1)) {
            energy = 360;
        }
        this.setEnergy(stack, energy);
    }
    
    protected int getEnergy(final ItemStack stack) {
        if (stack.func_77942_o()) {
            return stack.func_77978_p().func_74762_e("energy");
        }
        return 0;
    }
    
    protected void setEnergy(final ItemStack stack, final int energy) {
        stack.func_77983_a("energy", (NBTBase)new NBTTagInt(energy));
    }
    
    protected boolean hasEnergy(final ItemStack stack) {
        return this.getEnergy(stack) > 0 || RechargeHelper.getCharge(stack) > 0;
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase player) {
        return 100;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase player) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    static {
        BAUBLE_TEXTURE = new ResourceLocation("thaumicwonders", "textures/items/night_vision_goggles_bauble.png");
    }
}

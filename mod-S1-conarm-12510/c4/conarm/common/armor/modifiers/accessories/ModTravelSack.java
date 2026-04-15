// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import c4.conarm.ConstructsArmory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.models.accessories.ModelKnapsack;
import c4.conarm.lib.modifiers.IAccessoryRender;
import c4.conarm.lib.modifiers.AccessoryModifier;

public class ModTravelSack extends AccessoryModifier implements IAccessoryRender
{
    public static final int SACK_SIZE = 27;
    @SideOnly(Side.CLIENT)
    private static ModelKnapsack model;
    private static ResourceLocation texture;
    private static final String TAG_KNAPSACK = "knapsack";
    
    public ModTravelSack() {
        super("travel_sack");
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final NBTTagCompound oldSack = modifierTag.func_74775_l("knapsack");
        if (oldSack.func_82582_d()) {
            modifierTag.func_74782_a("knapsack", (NBTBase)new ItemStackHandler(27).serializeNBT());
        }
        else {
            modifierTag.func_74782_a("knapsack", (NBTBase)oldSack);
        }
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.CHEST && super.canApplyCustom(stack);
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        this.openKnapsack(player);
    }
    
    private void openKnapsack(final EntityPlayer player) {
        player.openGui((Object)ConstructsArmory.instance, 0, player.field_70170_p, 0, 0, 0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onAccessoryRender(final EntityLivingBase entityLivingBaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (ModTravelSack.model == null) {
            ModTravelSack.model = new ModelKnapsack();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ModTravelSack.texture);
        ModTravelSack.model.func_78088_a((Entity)entityLivingBaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    static {
        ModTravelSack.texture = ConstructUtils.getResource("textures/models/accessories/travel_sack.png");
    }
    
    public static class KnapsackData extends ModifierNBT
    {
        public ItemStackHandler knapsack;
        
        public KnapsackData() {
            this.knapsack = new ItemStackHandler(27);
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.knapsack.deserializeNBT((NBTTagCompound)tag.func_74781_a("knapsack"));
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74782_a("knapsack", (NBTBase)this.knapsack.serializeNBT());
        }
    }
}

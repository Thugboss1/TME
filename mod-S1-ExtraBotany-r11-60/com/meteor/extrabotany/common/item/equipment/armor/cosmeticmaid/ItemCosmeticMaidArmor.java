// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.cosmeticmaid;

import com.meteor.extrabotany.client.model.ModelArmorCosmeticMaid;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.util.EnumMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Map;
import vazkii.botania.api.mana.IManaDiscountArmor;
import vazkii.botania.api.item.IPhantomInkable;
import com.meteor.extrabotany.client.render.IModelReg;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemCosmeticMaidArmor extends ItemArmor implements ISpecialArmor, IManaUsingItem, IModelReg, IPhantomInkable, IManaDiscountArmor
{
    private static final int MANA_PER_DAMAGE = 70;
    private static final String TAG_PHANTOM_INK = "phantomInk";
    protected Map<EntityEquipmentSlot, ModelBiped> models;
    public final EntityEquipmentSlot type;
    private static ItemStack[] armorset;
    
    public ItemCosmeticMaidArmor(final EntityEquipmentSlot type, final String name) {
        this(type, name, BotaniaAPI.manasteelArmorMaterial);
    }
    
    public ItemCosmeticMaidArmor(final EntityEquipmentSlot type, final String name, final ItemArmor.ArmorMaterial mat) {
        super(mat, 0, type);
        this.models = null;
        this.type = type;
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, @Nonnull final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (source.func_76363_c()) {
            return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
        }
        return new ISpecialArmor.ArmorProperties(0, this.field_77879_b / 25.0, armor.func_77958_k() + 1 - armor.func_77952_i());
    }
    
    public int getArmorDisplay(final EntityPlayer player, @Nonnull final ItemStack armor, final int slot) {
        return this.field_77879_b;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        attrib.removeAll((Object)SharedMonsterAttributes.field_188791_g.func_111108_a());
        attrib.removeAll((Object)SharedMonsterAttributes.field_189429_h.func_111108_a());
        return attrib;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (player instanceof EntityPlayer) {
            this.onArmorTick(world, (EntityPlayer)player, stack);
        }
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!world.field_72995_K && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExact(stack, player, 140, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public void damageArmor(final EntityLivingBase entity, @Nonnull final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        ToolCommons.damageItem(stack, damage, entity, 70);
    }
    
    @Nonnull
    public final String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return this.hasPhantomInk(stack) ? "botania:textures/model/armor_invisible.png" : this.getArmorTextureAfterInk(stack, slot);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped original) {
        ModelBiped model = this.getArmorModelForSlot(entityLiving, itemStack, armorSlot);
        if (model == null) {
            model = this.provideArmorModelForSlot(itemStack, armorSlot);
        }
        if (model != null) {
            model.func_178686_a((ModelBase)original);
        }
        return model;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModelForSlot(final EntityLivingBase entity, final ItemStack stack, final EntityEquipmentSlot slot) {
        if (this.models == null) {
            this.models = new EnumMap<EntityEquipmentSlot, ModelBiped>(EntityEquipmentSlot.class);
        }
        return this.models.get(slot);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        if (GuiScreen.func_146272_n()) {
            this.addInformationAfterShift(stack, world, list, flags);
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), list);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformationAfterShift(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        this.addStringToTooltip(this.getArmorSetTitle(player), list);
        this.addArmorSetDescription(stack, list);
        final ItemStack[] stacks = this.getArmorSetStacks();
        for (int i = 0; i < stacks.length; ++i) {
            this.addStringToTooltip((this.hasArmorSetItem(player, i) ? TextFormatting.GREEN : "") + " - " + stacks[i].func_82833_r(), list);
        }
    }
    
    public void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public boolean hasArmorSet(final EntityPlayer player) {
        return this.hasArmorSetItem(player, 0) && this.hasArmorSetItem(player, 1) && this.hasArmorSetItem(player, 2) && this.hasArmorSetItem(player, 3);
    }
    
    private int getSetPiecesEquipped(final EntityPlayer player) {
        int pieces = 0;
        for (int i = 0; i < 4; ++i) {
            if (this.hasArmorSetItem(player, i)) {
                ++pieces;
            }
        }
        return pieces;
    }
    
    @SideOnly(Side.CLIENT)
    private String getArmorSetTitle(final EntityPlayer player) {
        return I18n.func_135052_a("botaniamisc.armorset", new Object[0]) + " " + this.getArmorSetName() + " (" + this.getSetPiecesEquipped(player) + "/" + this.getArmorSetStacks().length + ")";
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 0) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public boolean hasPhantomInk(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "phantomInk", false);
    }
    
    public void setPhantomInk(final ItemStack stack, final boolean ink) {
        ItemNBTHelper.setBoolean(stack, "phantomInk", ink);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, (ModelBiped)new ModelArmorCosmeticMaid(slot));
        return this.models.get(slot);
    }
    
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return "extrabotany:textures/model/armor_cosmeticmaid.png";
    }
    
    public ItemStack[] getArmorSetStacks() {
        if (ItemCosmeticMaidArmor.armorset == null) {
            ItemCosmeticMaidArmor.armorset = new ItemStack[] { new ItemStack(com.meteor.extrabotany.common.item.ModItems.cosmhelm), new ItemStack(com.meteor.extrabotany.common.item.ModItems.cosmchest), new ItemStack(com.meteor.extrabotany.common.item.ModItems.cosmleg), new ItemStack(com.meteor.extrabotany.common.item.ModItems.cosmboot) };
        }
        return ItemCosmeticMaidArmor.armorset;
    }
    
    public boolean hasArmorSetItem(final EntityPlayer player, final int i) {
        if (player == null || player.field_71071_by == null || player.field_71071_by.field_70460_b == null) {
            return false;
        }
        final ItemStack stack = (ItemStack)player.field_71071_by.field_70460_b.get(3 - i);
        if (stack.func_190926_b()) {
            return false;
        }
        switch (i) {
            case 0: {
                return stack.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.cosmhelm || stack.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.coshelmrevealing;
            }
            case 1: {
                return stack.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.cosmchest;
            }
            case 2: {
                return stack.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.cosmleg;
            }
            case 3: {
                return stack.func_77973_b() == com.meteor.extrabotany.common.item.ModItems.cosmboot;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("extrabotany.armorset.cosmeticmaid.desc0", new Object[0]), list);
    }
    
    @SideOnly(Side.CLIENT)
    public String getArmorSetName() {
        return I18n.func_135052_a("extrabotany.armorset.cosmeticmaid.name", new Object[0]);
    }
}

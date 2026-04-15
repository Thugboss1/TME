// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.manasteel;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.client.model.armor.ModelArmorManasteel;
import java.util.EnumMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Map;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.item.IPhantomInkable;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemManasteelArmor extends ItemArmor implements ISpecialArmor, IManaUsingItem, IPhantomInkable, IModelRegister
{
    private static final int MANA_PER_DAMAGE = 70;
    private static final String TAG_PHANTOM_INK = "phantomInk";
    protected Map<EntityEquipmentSlot, ModelBiped> models;
    public final EntityEquipmentSlot type;
    static ItemStack[] armorset;
    
    public ItemManasteelArmor(final EntityEquipmentSlot type, final String name) {
        this(type, name, BotaniaAPI.manasteelArmorMaterial);
    }
    
    public ItemManasteelArmor(final EntityEquipmentSlot type, final String name, final ItemArmor.ArmorMaterial mat) {
        super(mat, 0, type);
        this.models = null;
        this.type = type;
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, @Nonnull final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (source.func_76363_c()) {
            return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
        }
        return new ISpecialArmor.ArmorProperties(0, this.field_77879_b / 25.0, armor.func_77958_k() + 1 - armor.func_77952_i());
    }
    
    public int getArmorDisplay(final EntityPlayer player, @Nonnull final ItemStack armor, final int slot) {
        return 0;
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
    
    public String getArmorTextureAfterInk(final ItemStack stack, final EntityEquipmentSlot slot) {
        return ConfigHandler.enableArmorModels ? "botania:textures/model/armor_manasteel.png" : ((slot == EntityEquipmentSlot.LEGS) ? "botania:textures/model/manasteel_1.png" : "botania:textures/model/manasteel_0.png");
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped original) {
        if (ConfigHandler.enableArmorModels) {
            ModelBiped model = this.getArmorModelForSlot(entityLiving, itemStack, armorSlot);
            if (model == null) {
                model = this.provideArmorModelForSlot(itemStack, armorSlot);
            }
            if (model != null) {
                model.func_178686_a((ModelBase)original);
                return model;
            }
        }
        return super.getArmorModel(entityLiving, itemStack, armorSlot, original);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModelForSlot(final EntityLivingBase entity, final ItemStack stack, final EntityEquipmentSlot slot) {
        if (this.models == null) {
            this.models = new EnumMap<EntityEquipmentSlot, ModelBiped>(EntityEquipmentSlot.class);
        }
        return this.models.get(slot);
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped provideArmorModelForSlot(final ItemStack stack, final EntityEquipmentSlot slot) {
        this.models.put(slot, new ModelArmorManasteel(slot));
        return this.models.get(slot);
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 0) || super.func_82789_a(par1ItemStack, par2ItemStack);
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
        if (this.hasPhantomInk(stack)) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasPhantomInk", new Object[0]), list);
        }
    }
    
    public void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public ItemStack[] getArmorSetStacks() {
        if (ItemManasteelArmor.armorset == null) {
            ItemManasteelArmor.armorset = new ItemStack[] { new ItemStack(ModItems.manasteelHelm), new ItemStack(ModItems.manasteelChest), new ItemStack(ModItems.manasteelLegs), new ItemStack(ModItems.manasteelBoots) };
        }
        return ItemManasteelArmor.armorset;
    }
    
    public boolean hasArmorSet(final EntityPlayer player) {
        return this.hasArmorSetItem(player, 0) && this.hasArmorSetItem(player, 1) && this.hasArmorSetItem(player, 2) && this.hasArmorSetItem(player, 3);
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
                return stack.func_77973_b() == ModItems.manasteelHelm || stack.func_77973_b() == ModItems.manasteelHelmRevealing;
            }
            case 1: {
                return stack.func_77973_b() == ModItems.manasteelChest;
            }
            case 2: {
                return stack.func_77973_b() == ModItems.manasteelLegs;
            }
            case 3: {
                return stack.func_77973_b() == ModItems.manasteelBoots;
            }
            default: {
                return false;
            }
        }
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
    public String getArmorSetName() {
        return I18n.func_135052_a("botania.armorset.manasteel.name", new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    private String getArmorSetTitle(final EntityPlayer player) {
        return I18n.func_135052_a("botaniamisc.armorset", new Object[0]) + " " + this.getArmorSetName() + " (" + this.getSetPiecesEquipped(player) + "/" + this.getArmorSetStacks().length + ")";
    }
    
    @SideOnly(Side.CLIENT)
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        this.addStringToTooltip(I18n.func_135052_a("botania.armorset.manasteel.desc", new Object[0]), list);
    }
    
    public boolean hasPhantomInk(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "phantomInk", false);
    }
    
    public void setPhantomInk(final ItemStack stack, final boolean ink) {
        ItemNBTHelper.setBoolean(stack, "phantomInk", ink);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}

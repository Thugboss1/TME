// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import com.google.common.collect.Sets;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.client.models.ModelEarmuffs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.LinkedHashSet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import blusunrize.immersiveengineering.api.tool.ITool;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.item.ItemArmor;

public class ItemEarmuffs extends ItemArmor implements ISpecialArmor, IConfigurableTool, ITool, IEItemInterfaces.IColouredItem
{
    @SideOnly(Side.CLIENT)
    ModelBiped armorModel;
    public static LinkedHashSet<String> affectedSoundCategories;
    
    public ItemEarmuffs() {
        super(ItemArmor.ArmorMaterial.LEATHER, 0, EntityEquipmentSlot.HEAD);
        final String name = "earmuffs";
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (type == "overlay") {
            return "immersiveengineering:textures/models/earmuffs_overlay.png";
        }
        return "immersiveengineering:textures/models/earmuffs.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        final ModelEarmuffs model = ModelEarmuffs.getModel();
        return model;
    }
    
    public boolean hasCustomItemColours() {
        return true;
    }
    
    public int getColourForIEItem(final ItemStack stack, final int renderPass) {
        if (renderPass == 1) {
            return 16777215;
        }
        if (!ItemNBTHelper.hasKey(stack, "IE:EarmuffColour")) {
            return 4746388;
        }
        return ItemNBTHelper.getInt(stack, "IE:EarmuffColour");
    }
    
    public boolean func_82816_b_(final ItemStack stack) {
        return true;
    }
    
    public int func_82814_b(final ItemStack stack) {
        if (!ItemNBTHelper.hasKey(stack, "IE:EarmuffColour")) {
            return 4746388;
        }
        return ItemNBTHelper.getInt(stack, "IE:EarmuffColour");
    }
    
    public void func_82815_c(final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "IE:EarmuffColour")) {
            ItemNBTHelper.remove(stack, "IE:EarmuffColour");
        }
    }
    
    public void func_82813_b(final ItemStack stack, final int color) {
        ItemNBTHelper.setInt(stack, "IE:EarmuffColour", color);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final String hexCol = Integer.toHexString(this.getColourForIEItem(stack, 0));
        list.add(I18n.func_135052_a("desc.immersiveengineering.info.colour", new Object[] { "<hexcol=" + hexCol + ":#" + hexCol + ">" }));
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return ClientProxy.itemFont;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
    }
    
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
    }
    
    public static float getVolumeMod(final ItemStack stack) {
        if (!ItemNBTHelper.hasKey(stack, "IE:Earmuffs:Volume")) {
            return 0.1f;
        }
        return ItemNBTHelper.getFloat(stack, "IE:Earmuffs:Volume");
    }
    
    public boolean canConfigure(final ItemStack stack) {
        return true;
    }
    
    public ToolConfig.ToolConfigBoolean[] getBooleanOptions(final ItemStack stack) {
        final ToolConfig.ToolConfigBoolean[] array = new ToolConfig.ToolConfigBoolean[ItemEarmuffs.affectedSoundCategories.size()];
        int i = -1;
        for (final String cat : ItemEarmuffs.affectedSoundCategories) {
            array[++i] = new ToolConfig.ToolConfigBoolean(cat, 60 + i / 4 * 55, 32 + 10 * (i % 4), !ItemNBTHelper.getBoolean(stack, "IE:Earmuffs:Cat_" + cat));
        }
        return array;
    }
    
    public ToolConfig.ToolConfigFloat[] getFloatOptions(final ItemStack stack) {
        return new ToolConfig.ToolConfigFloat[] { new ToolConfig.ToolConfigFloat("reductionValue", 60, 20, 1.0f - getVolumeMod(stack)) };
    }
    
    public String fomatConfigName(final ItemStack stack, final ToolConfig config) {
        if (config instanceof ToolConfig.ToolConfigFloat) {
            return I18n.func_135052_a("gui.immersiveengineering.config.earmuffs.noisegate", new Object[0]);
        }
        return I18n.func_135052_a("gui.immersiveengineering.config.earmuffs.soundcategory." + config.name, new Object[0]);
    }
    
    public String fomatConfigDescription(final ItemStack stack, final ToolConfig config) {
        return null;
    }
    
    public void applyConfigOption(final ItemStack stack, final String key, final Object value) {
        if (value instanceof Boolean) {
            ItemNBTHelper.setBoolean(stack, "IE:Earmuffs:Cat_" + key, !(boolean)value);
        }
        else if (value instanceof Float) {
            ItemNBTHelper.setFloat(stack, "IE:Earmuffs:Volume", 1.0f - (float)value);
        }
    }
    
    public boolean isTool(final ItemStack item) {
        return true;
    }
    
    static {
        (ItemEarmuffs.affectedSoundCategories = Sets.newLinkedHashSet()).add("ambient");
        ItemEarmuffs.affectedSoundCategories.add("weather");
        ItemEarmuffs.affectedSoundCategories.add("record");
        ItemEarmuffs.affectedSoundCategories.add("block");
        ItemEarmuffs.affectedSoundCategories.add("neutral");
        ItemEarmuffs.affectedSoundCategories.add("hostile");
        ItemEarmuffs.affectedSoundCategories.add("player");
    }
}

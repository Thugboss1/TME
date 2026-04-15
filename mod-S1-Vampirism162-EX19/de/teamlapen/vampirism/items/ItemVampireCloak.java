// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.IStringSerializable;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.client.model.ModelCloak;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemVampireCloak extends ItemArmor
{
    private final String registeredName = "vampire_cloak";
    
    public ItemVampireCloak() {
        super(ItemArmor.ArmorMaterial.LEATHER, 0, EntityEquipmentSlot.CHEST);
        this.field_77787_bX = true;
        this.func_77656_e(0);
        this.func_77637_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", "vampire_cloak");
        this.func_77655_b("vampirism.vampire_cloak");
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return new ModelCloak();
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return String.format("vampirism:textures/models/armor/%s/%s_%s", "vampire_cloak", "vampire_cloak", EnumCloakColor.byMetadata(stack.func_77960_j()).getDyeColorName() + ".png");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this, 1, 0));
        }
        if (tab.equals(CreativeTabs.field_78027_g)) {
            for (final EnumCloakColor s : EnumCloakColor.values()) {
                if (s.getMetadata() != 0) {
                    subItems.add((Object)new ItemStack((Item)this, 1, s.getMetadata()));
                }
            }
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        final int i = stack.func_77960_j();
        return super.func_77658_a() + "." + EnumCloakColor.byMetadata(i).getUnlocalizedName();
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        super.onArmorTick(world, player, itemStack);
        if (player.field_70173_aa % 16 == 8 && Helper.isHunter((Entity)player)) {
            player.func_70690_d(new PotionEffect(ModPotions.poison, 20, 1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (Helper.isHunter((Entity)Minecraft.func_71410_x().field_71439_g)) {
            tooltip.add(TextFormatting.RED + UtilLib.translate("text.vampirism.poisonous_to_hunters"));
        }
    }
    
    public enum EnumCloakColor implements IStringSerializable
    {
        REDBLACK(0, "red_black"), 
        BLACKRED(1, "black_red"), 
        BLACKWHITE(2, "black_white"), 
        WHITEBLACK(3, "white_black"), 
        BLACKBLUE(4, "black_blue");
        
        private static final EnumCloakColor[] META_LOOKUP;
        private final int meta;
        private final String name;
        
        public static EnumCloakColor byMetadata(int meta) {
            if (meta < 0 || meta >= EnumCloakColor.META_LOOKUP.length) {
                meta = 0;
            }
            return EnumCloakColor.META_LOOKUP[meta];
        }
        
        private EnumCloakColor(final int metaIn, final String nameIn) {
            this.meta = metaIn;
            this.name = nameIn;
        }
        
        public String getDyeColorName() {
            return this.name;
        }
        
        public int getMetadata() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public String getUnlocalizedName() {
            return this.name;
        }
        
        static {
            META_LOOKUP = new EnumCloakColor[values().length];
            for (final EnumCloakColor enumdyecolor : values()) {
                EnumCloakColor.META_LOOKUP[enumdyecolor.getMetadata()] = enumdyecolor;
            }
        }
    }
}

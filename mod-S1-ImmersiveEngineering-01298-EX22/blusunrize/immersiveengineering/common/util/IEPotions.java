// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class IEPotions
{
    public static Potion flammable;
    public static Potion slippery;
    public static Potion conductive;
    public static Potion sticky;
    public static Potion stunned;
    public static Potion concreteFeet;
    public static Potion flashed;
    
    public static void init() {
        IEPotions.flammable = new IEPotion(new ResourceLocation("immersiveengineering", "flammable"), true, 9387807, 0, false, 0, true, true).func_76390_b("immersiveengineering.potion.flammable");
        IEPotions.slippery = new IEPotion(new ResourceLocation("immersiveengineering", "slippery"), true, 1511427, 0, false, 1, true, true).func_76390_b("immersiveengineering.potion.slippery");
        IEPotions.conductive = new IEPotion(new ResourceLocation("immersiveengineering", "conductive"), true, 6881280, 0, false, 2, true, true).func_76390_b("immersiveengineering.potion.conductive");
        IEPotions.sticky = new IEPotion(new ResourceLocation("immersiveengineering", "sticky"), true, 10250240, 0, false, 3, true, true).func_76390_b("immersiveengineering.potion.sticky").func_111184_a(SharedMonsterAttributes.field_111263_d, Utils.generateNewUUID().toString(), -0.5000000029802323, 2);
        IEPotions.stunned = new IEPotion(new ResourceLocation("immersiveengineering", "stunned"), true, 6441624, 0, false, 4, true, true).func_76390_b("immersiveengineering.potion.stunned");
        IEPotions.concreteFeet = new IEPotion(new ResourceLocation("immersiveengineering", "concreteFeet"), true, 6441624, 0, false, 5, true, true).func_76390_b("immersiveengineering.potion.concreteFeet").func_111184_a(SharedMonsterAttributes.field_111263_d, Utils.generateNewUUID().toString(), -2.0, 2);
        IEPotions.flashed = new IEPotion(new ResourceLocation("immersiveengineering", "flashed"), true, 6441624, 0, false, 6, true, true).func_76390_b("immersiveengineering.potion.flashed").func_111184_a(SharedMonsterAttributes.field_111263_d, Utils.generateNewUUID().toString(), -0.15000000596046448, 2);
        IEApi.potions = new Potion[] { IEPotions.flammable, IEPotions.slippery, IEPotions.conductive, IEPotions.sticky, IEPotions.stunned, IEPotions.concreteFeet, IEPotions.flashed };
    }
    
    public static class IEPotion extends Potion
    {
        static ResourceLocation tex;
        final int tickrate;
        final boolean halfTickRateWIthAmplifier;
        boolean showInInventory;
        boolean showInHud;
        
        public IEPotion(final ResourceLocation resource, final boolean isBad, final int colour, final int tick, final boolean halveTick, final int icon, final boolean showInInventory, final boolean showInHud) {
            super(isBad, colour);
            this.showInInventory = true;
            this.showInHud = true;
            this.func_76390_b("potion." + resource.func_110623_a());
            this.showInInventory = showInInventory;
            this.showInHud = showInHud;
            this.tickrate = tick;
            this.halfTickRateWIthAmplifier = halveTick;
            this.func_76399_b(icon % 8, icon / 8);
            ForgeRegistries.POTIONS.register(this.setRegistryName(resource));
        }
        
        public boolean shouldRender(final PotionEffect effect) {
            return this.showInInventory;
        }
        
        public boolean shouldRenderInvText(final PotionEffect effect) {
            return this.showInInventory;
        }
        
        public boolean shouldRenderHUD(final PotionEffect effect) {
            return this.showInHud;
        }
        
        public int func_76392_e() {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(IEPotion.tex);
            return super.func_76392_e();
        }
        
        public boolean func_76397_a(final int duration, final int amplifier) {
            if (this.tickrate < 0) {
                return false;
            }
            final int k = this.tickrate >> amplifier;
            return k <= 0 || duration % k == 0;
        }
        
        public void func_76394_a(final EntityLivingBase living, final int amplifier) {
            if (this == IEPotions.slippery) {
                if (living.field_70122_E) {
                    living.func_191958_b(0.0f, 0.0f, 1.0f, 0.005f);
                }
                final EntityEquipmentSlot hand = living.func_70681_au().nextBoolean() ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND;
                if (!living.field_70170_p.field_72995_K && living.func_70681_au().nextInt(300) == 0 && !living.func_184582_a(hand).func_190926_b()) {
                    final EntityItem dropped = living.func_70099_a(living.func_184582_a(hand).func_77946_l(), 1.0f);
                    dropped.func_174867_a(20);
                    living.func_184201_a(hand, ItemStack.field_190927_a);
                }
            }
            else if (this == IEPotions.concreteFeet && !living.field_70170_p.field_72995_K) {
                final IBlockState state = living.field_70170_p.func_180495_p(living.func_180425_c());
                if (state.func_177230_c() != IEContent.blockStoneDecoration && state.func_177230_c() != IEContent.blockStoneDecorationSlabs && state.func_177230_c() != IEContent.blockStoneDevice) {
                    final PotionEffect effect = living.func_70660_b((Potion)this);
                    if (effect != null) {
                        effect.field_76460_b = 0;
                    }
                }
            }
        }
        
        static {
            IEPotion.tex = new ResourceLocation("immersiveengineering", "textures/gui/potioneffects.png");
        }
    }
}
